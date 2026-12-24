package cmp453.group12.classroom.dsl.generator

import cmp453.group12.classroom.Action
import cmp453.group12.classroom.ActionType
import cmp453.group12.classroom.AndCondition
import cmp453.group12.classroom.AutomationRule
import cmp453.group12.classroom.Classroom
import cmp453.group12.classroom.ComparisonCondition
import cmp453.group12.classroom.Condition
import cmp453.group12.classroom.Course
import cmp453.group12.classroom.Equipment
import cmp453.group12.classroom.HVAC
import cmp453.group12.classroom.Light
import cmp453.group12.classroom.Projector
import cmp453.group12.classroom.Schedule
import cmp453.group12.classroom.Sensor
import cmp453.group12.classroom.Simulation
import cmp453.group12.classroom.SmartClassroomSystem
import cmp453.group12.classroom.TemporalCondition
import org.eclipse.emf.ecore.resource.Resource
import org.eclipse.xtext.generator.AbstractGenerator
import org.eclipse.xtext.generator.IFileSystemAccess2
import org.eclipse.xtext.generator.IGeneratorContext

class ClassroomDslGenerator extends AbstractGenerator {

	override void doGenerate(Resource resource, IFileSystemAccess2 fsa, IGeneratorContext context) {
		if (!resource.errors.empty) {
			return
		}
		val root = resource.contents.head
		if (!(root instanceof SmartClassroomSystem)) {
			return
		}
		val system = root as SmartClassroomSystem
		val baseName = resource.URI.trimFileExtension.lastSegment
		val safeName = baseName.replaceAll("[^a-zA-Z0-9_]", "_")
		val jsonFileName = baseName + "_model.json"
		val runnerClassName = "Run_" + safeName

		fsa.generateFile(jsonFileName, generateJson(system))
		fsa.generateFile(runnerClassName + ".java", generateRunner(runnerClassName, jsonFileName, baseName))
	}

	def private CharSequence generateRunner(String runnerClassName, String jsonFileName, String baseName) '''
		public class «runnerClassName» {
			public static void main(String[] args) throws Exception {
				String modelPath = "src-gen/«jsonFileName»";
				String eventsPath = args.length > 0 ? args[0] : "events/«baseName»_events.json";
				SmartClassroomSimulator.run(modelPath, eventsPath);
			}
		}
	'''

	def private CharSequence generateJson(SmartClassroomSystem sys) '''
		{
		  "systemName": "«escape(sys.name)»",
		  "notificationService": «IF sys.notificationService !== null»"«escape(sys.notificationService.name)»"«ELSE»null«ENDIF»,
		  "courses": [
		    «FOR c : sys.courses SEPARATOR ','»
		    «generateCourse(c)»
		    «ENDFOR»
		  ],
		  "classrooms": [
		    «FOR room : sys.classrooms SEPARATOR ','»
		    «generateClassroom(room)»
		    «ENDFOR»
		  ],
		  "automationRules": [
		    «FOR r : sys.automationrules SEPARATOR ','»
		    «generateRule(r)»
		    «ENDFOR»
		  ],
		  "simulation": «IF sys.simulation !== null»«generateSimulation(sys.simulation)»«ELSE»null«ENDIF»
		}
	'''

	def private CharSequence generateCourse(Course c) '''
		{
		  "code": "«escape(c.code)»",
		  "name": "«escape(c.name)»",
		  "registeredStudents": «c.registeredStudents»
		}
	'''

	def private CharSequence generateClassroom(Classroom room) '''
		{
		  "id": "«escape(room.id)»",
		  "name": "«escape(room.name)»",
		  "capacity": «room.capacity»,
		  "floor": «room.floor»,
		  "equipments": [
		    «FOR eq : room.equipments SEPARATOR ','»
		    «generateEquipment(eq)»
		    «ENDFOR»
		  ],
		  "sensors": [
		    «FOR s : room.sensors SEPARATOR ','»
		    «generateSensor(s)»
		    «ENDFOR»
		  ],
		  "schedules": [
		    «FOR sc : room.schedules SEPARATOR ','»
		    «generateSchedule(sc)»
		    «ENDFOR»
		  ]
		}
	'''

	def private CharSequence generateEquipment(Equipment eq) '''
		{
		  "id": "«escape(eq.id)»",
		  "type": "«equipmentType(eq)»",
		  "state": "«eq.state?.name()»"«IF eq instanceof HVAC»,
		  "mode": "«eq.mode?.name()»"«ENDIF»
		}
	'''

	def private String equipmentType(Equipment eq) {
		switch eq {
			Projector: "PROJECTOR"
			Light: "LIGHT"
			HVAC: "HVAC"
			default: eq.eClass.name.toUpperCase
		}
	}

	def private CharSequence generateSensor(Sensor s) '''
		{
		  "id": "«escape(s.id)»",
		  "type": "«s.type?.name()»",
		  "measurementInterval": «s.measurementInterval»
		}
	'''

	def private CharSequence generateSchedule(Schedule sc) '''
		{
		  "courseCode": «IF sc.course !== null && !sc.course.eIsProxy»"«escape(sc.course.code)»"«ELSE»null«ENDIF»,
		  "day": "«sc.day?.name()»",
		  "startTime": «sc.startTime»,
		  "endTime": «sc.endTime»
		}
	'''

	def private CharSequence generateRule(AutomationRule r) '''
		{
		  "name": "«escape(r.name)»",
		  "classroomId": «IF r.classroom !== null && !r.classroom.eIsProxy»"«escape(r.classroom.id)»"«ELSE»null«ENDIF»,
		  "conditions": [
		    «FOR cond : r.conditions SEPARATOR ','»
		    «generateCondition(cond)»
		    «ENDFOR»
		  ],
		  "actions": [
		    «FOR act : r.actions SEPARATOR ','»
		    «generateAction(act)»
		    «ENDFOR»
		  ]
		}
	'''

	def private CharSequence generateCondition(Condition cond) {
		switch cond {
			ComparisonCondition: '''
				{
				  "kind": "COMPARISON",
				  "variable": "«cond.variable?.name()»",
				  "operator": "«cond.operator?.name()»",
				  "value": «cond.value»
				}
			'''
			AndCondition: '''
				{
				  "kind": "AND",
				  "left": «IF cond.left !== null»«generateCondition(cond.left)»«ELSE»null«ENDIF»,
				  "right": «IF cond.right !== null»«generateCondition(cond.right)»«ELSE»null«ENDIF»
				}
			'''
			TemporalCondition: '''
				{
				  "kind": "TEMPORAL",
				  "durationMinutes": «cond.durationMinutes»,
				  "condition": «IF cond.condition !== null»«generateCondition(cond.condition)»«ELSE»null«ENDIF»
				}
			'''
			default: "null"
		}
	}

	def private CharSequence generateAction(Action act) '''
		{
		  "type": "«act.type?.name()»",
		  "targetEquipmentId": «IF act.targetEquipment !== null && !act.targetEquipment.eIsProxy»"«escape(act.targetEquipment.id)»"«ELSE»null«ENDIF»,
		  "targetMode": «IF act.type == ActionType.SET_MODE && act.targetMode !== null»"«act.targetMode.name()»"«ELSE»null«ENDIF»,
		  "targetNotificationService": «IF act.targetNotificationService !== null && !act.targetNotificationService.eIsProxy»"«escape(act.targetNotificationService.name)»"«ELSE»null«ENDIF»,
		  "message": «IF act.message !== null»"«escape(act.message)»"«ELSE»null«ENDIF»
		}
	'''

	def private CharSequence generateSimulation(Simulation sim) '''
		{
		  "classroomId": «IF sim.classroom !== null && !sim.classroom.eIsProxy»"«escape(sim.classroom.id)»"«ELSE»null«ENDIF»,
		  "startTime": «sim.startTime»,
		  "duration": «sim.duration»,
		  "timeInterval": «sim.timeInterval»
		}
	'''

	def private String escape(String s) {
		if (s === null) return ""
		return s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "")
	}
}