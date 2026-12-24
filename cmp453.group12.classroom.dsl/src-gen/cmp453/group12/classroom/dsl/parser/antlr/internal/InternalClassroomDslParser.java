package cmp453.group12.classroom.dsl.parser.antlr.internal;

import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.common.util.Enumerator;
import org.eclipse.xtext.parser.antlr.AbstractInternalAntlrParser;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.parser.antlr.AntlrDatatypeRuleToken;
import cmp453.group12.classroom.dsl.services.ClassroomDslGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalClassroomDslParser extends AbstractInternalAntlrParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_ID", "RULE_INT", "RULE_STRING", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'system'", "'{'", "'}'", "'course'", "'students'", "'classroom'", "'capacity'", "'floor'", "'projector'", "'state'", "'light'", "'hvac'", "'mode'", "'sensor'", "'type'", "'interval'", "'schedule'", "'on'", "'from'", "'to'", "'notificationService'", "'rule'", "'for'", "'when'", "','", "'then'", "'AND'", "'minutes'", "'('", "')'", "'target'", "'service'", "'message'", "'simulation'", "'start'", "'duration'", "'-'", "'.'", "'MONDAY'", "'TUESDAY'", "'WEDNESDAY'", "'THURSDAY'", "'FRIDAY'", "'SATURDAY'", "'SUNDAY'", "'INACTIVE'", "'ACTIVE'", "'OFF'", "'HEATING'", "'COOLING'", "'AUTOMATIC'", "'OCCUPANCY'", "'TEMPERATURE'", "'ILLUMINANCE'", "'OCCUPANCY_PERCENTAGE'", "'=='", "'>'", "'<'", "'TURN_ON'", "'TURN_OFF'", "'SET_MODE'", "'NOTIFY'"
    };
    public static final int T__50=50;
    public static final int T__19=19;
    public static final int T__15=15;
    public static final int T__59=59;
    public static final int T__16=16;
    public static final int T__17=17;
    public static final int T__18=18;
    public static final int T__11=11;
    public static final int T__55=55;
    public static final int T__12=12;
    public static final int T__56=56;
    public static final int T__13=13;
    public static final int T__57=57;
    public static final int T__14=14;
    public static final int T__58=58;
    public static final int T__51=51;
    public static final int T__52=52;
    public static final int T__53=53;
    public static final int T__54=54;
    public static final int T__60=60;
    public static final int T__61=61;
    public static final int RULE_ID=4;
    public static final int T__26=26;
    public static final int T__27=27;
    public static final int T__28=28;
    public static final int RULE_INT=5;
    public static final int T__29=29;
    public static final int T__22=22;
    public static final int T__66=66;
    public static final int RULE_ML_COMMENT=7;
    public static final int T__23=23;
    public static final int T__67=67;
    public static final int T__24=24;
    public static final int T__68=68;
    public static final int T__25=25;
    public static final int T__69=69;
    public static final int T__62=62;
    public static final int T__63=63;
    public static final int T__20=20;
    public static final int T__64=64;
    public static final int T__21=21;
    public static final int T__65=65;
    public static final int T__70=70;
    public static final int T__71=71;
    public static final int T__72=72;
    public static final int RULE_STRING=6;
    public static final int RULE_SL_COMMENT=8;
    public static final int T__37=37;
    public static final int T__38=38;
    public static final int T__39=39;
    public static final int T__33=33;
    public static final int T__34=34;
    public static final int T__35=35;
    public static final int T__36=36;
    public static final int EOF=-1;
    public static final int T__30=30;
    public static final int T__31=31;
    public static final int T__32=32;
    public static final int RULE_WS=9;
    public static final int RULE_ANY_OTHER=10;
    public static final int T__48=48;
    public static final int T__49=49;
    public static final int T__44=44;
    public static final int T__45=45;
    public static final int T__46=46;
    public static final int T__47=47;
    public static final int T__40=40;
    public static final int T__41=41;
    public static final int T__42=42;
    public static final int T__43=43;

    // delegates
    // delegators


        public InternalClassroomDslParser(TokenStream input) {
            this(input, new RecognizerSharedState());
        }
        public InternalClassroomDslParser(TokenStream input, RecognizerSharedState state) {
            super(input, state);
             
        }
        

    public String[] getTokenNames() { return InternalClassroomDslParser.tokenNames; }
    public String getGrammarFileName() { return "InternalClassroomDsl.g"; }



     	private ClassroomDslGrammarAccess grammarAccess;

        public InternalClassroomDslParser(TokenStream input, ClassroomDslGrammarAccess grammarAccess) {
            this(input);
            this.grammarAccess = grammarAccess;
            registerRules(grammarAccess.getGrammar());
        }

        @Override
        protected String getFirstRuleName() {
        	return "SmartClassroomSystem";
       	}

       	@Override
       	protected ClassroomDslGrammarAccess getGrammarAccess() {
       		return grammarAccess;
       	}




    // $ANTLR start "entryRuleSmartClassroomSystem"
    // InternalClassroomDsl.g:65:1: entryRuleSmartClassroomSystem returns [EObject current=null] : iv_ruleSmartClassroomSystem= ruleSmartClassroomSystem EOF ;
    public final EObject entryRuleSmartClassroomSystem() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSmartClassroomSystem = null;


        try {
            // InternalClassroomDsl.g:65:61: (iv_ruleSmartClassroomSystem= ruleSmartClassroomSystem EOF )
            // InternalClassroomDsl.g:66:2: iv_ruleSmartClassroomSystem= ruleSmartClassroomSystem EOF
            {
             newCompositeNode(grammarAccess.getSmartClassroomSystemRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSmartClassroomSystem=ruleSmartClassroomSystem();

            state._fsp--;

             current =iv_ruleSmartClassroomSystem; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleSmartClassroomSystem"


    // $ANTLR start "ruleSmartClassroomSystem"
    // InternalClassroomDsl.g:72:1: ruleSmartClassroomSystem returns [EObject current=null] : ( () otherlv_1= 'system' ( (lv_name_2_0= ruleEString ) ) otherlv_3= '{' ( (lv_courses_4_0= ruleCourse ) )* ( (lv_classrooms_5_0= ruleClassroom ) )* ( (lv_notificationService_6_0= ruleNotificationService ) )? ( (lv_automationrules_7_0= ruleAutomationRule ) )* ( (lv_simulation_8_0= ruleSimulation ) )? otherlv_9= '}' ) ;
    public final EObject ruleSmartClassroomSystem() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        Token otherlv_3=null;
        Token otherlv_9=null;
        AntlrDatatypeRuleToken lv_name_2_0 = null;

        EObject lv_courses_4_0 = null;

        EObject lv_classrooms_5_0 = null;

        EObject lv_notificationService_6_0 = null;

        EObject lv_automationrules_7_0 = null;

        EObject lv_simulation_8_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:78:2: ( ( () otherlv_1= 'system' ( (lv_name_2_0= ruleEString ) ) otherlv_3= '{' ( (lv_courses_4_0= ruleCourse ) )* ( (lv_classrooms_5_0= ruleClassroom ) )* ( (lv_notificationService_6_0= ruleNotificationService ) )? ( (lv_automationrules_7_0= ruleAutomationRule ) )* ( (lv_simulation_8_0= ruleSimulation ) )? otherlv_9= '}' ) )
            // InternalClassroomDsl.g:79:2: ( () otherlv_1= 'system' ( (lv_name_2_0= ruleEString ) ) otherlv_3= '{' ( (lv_courses_4_0= ruleCourse ) )* ( (lv_classrooms_5_0= ruleClassroom ) )* ( (lv_notificationService_6_0= ruleNotificationService ) )? ( (lv_automationrules_7_0= ruleAutomationRule ) )* ( (lv_simulation_8_0= ruleSimulation ) )? otherlv_9= '}' )
            {
            // InternalClassroomDsl.g:79:2: ( () otherlv_1= 'system' ( (lv_name_2_0= ruleEString ) ) otherlv_3= '{' ( (lv_courses_4_0= ruleCourse ) )* ( (lv_classrooms_5_0= ruleClassroom ) )* ( (lv_notificationService_6_0= ruleNotificationService ) )? ( (lv_automationrules_7_0= ruleAutomationRule ) )* ( (lv_simulation_8_0= ruleSimulation ) )? otherlv_9= '}' )
            // InternalClassroomDsl.g:80:3: () otherlv_1= 'system' ( (lv_name_2_0= ruleEString ) ) otherlv_3= '{' ( (lv_courses_4_0= ruleCourse ) )* ( (lv_classrooms_5_0= ruleClassroom ) )* ( (lv_notificationService_6_0= ruleNotificationService ) )? ( (lv_automationrules_7_0= ruleAutomationRule ) )* ( (lv_simulation_8_0= ruleSimulation ) )? otherlv_9= '}'
            {
            // InternalClassroomDsl.g:80:3: ()
            // InternalClassroomDsl.g:81:4: 
            {

            				current = forceCreateModelElement(
            					grammarAccess.getSmartClassroomSystemAccess().getSmartClassroomSystemAction_0(),
            					current);
            			

            }

            otherlv_1=(Token)match(input,11,FOLLOW_3); 

            			newLeafNode(otherlv_1, grammarAccess.getSmartClassroomSystemAccess().getSystemKeyword_1());
            		
            // InternalClassroomDsl.g:91:3: ( (lv_name_2_0= ruleEString ) )
            // InternalClassroomDsl.g:92:4: (lv_name_2_0= ruleEString )
            {
            // InternalClassroomDsl.g:92:4: (lv_name_2_0= ruleEString )
            // InternalClassroomDsl.g:93:5: lv_name_2_0= ruleEString
            {

            					newCompositeNode(grammarAccess.getSmartClassroomSystemAccess().getNameEStringParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_4);
            lv_name_2_0=ruleEString();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getSmartClassroomSystemRule());
            					}
            					set(
            						current,
            						"name",
            						lv_name_2_0,
            						"cmp453.group12.classroom.dsl.ClassroomDsl.EString");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_3=(Token)match(input,12,FOLLOW_5); 

            			newLeafNode(otherlv_3, grammarAccess.getSmartClassroomSystemAccess().getLeftCurlyBracketKeyword_3());
            		
            // InternalClassroomDsl.g:114:3: ( (lv_courses_4_0= ruleCourse ) )*
            loop1:
            do {
                int alt1=2;
                int LA1_0 = input.LA(1);

                if ( (LA1_0==14) ) {
                    alt1=1;
                }


                switch (alt1) {
            	case 1 :
            	    // InternalClassroomDsl.g:115:4: (lv_courses_4_0= ruleCourse )
            	    {
            	    // InternalClassroomDsl.g:115:4: (lv_courses_4_0= ruleCourse )
            	    // InternalClassroomDsl.g:116:5: lv_courses_4_0= ruleCourse
            	    {

            	    					newCompositeNode(grammarAccess.getSmartClassroomSystemAccess().getCoursesCourseParserRuleCall_4_0());
            	    				
            	    pushFollow(FOLLOW_5);
            	    lv_courses_4_0=ruleCourse();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getSmartClassroomSystemRule());
            	    					}
            	    					add(
            	    						current,
            	    						"courses",
            	    						lv_courses_4_0,
            	    						"cmp453.group12.classroom.dsl.ClassroomDsl.Course");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop1;
                }
            } while (true);

            // InternalClassroomDsl.g:133:3: ( (lv_classrooms_5_0= ruleClassroom ) )*
            loop2:
            do {
                int alt2=2;
                int LA2_0 = input.LA(1);

                if ( (LA2_0==16) ) {
                    alt2=1;
                }


                switch (alt2) {
            	case 1 :
            	    // InternalClassroomDsl.g:134:4: (lv_classrooms_5_0= ruleClassroom )
            	    {
            	    // InternalClassroomDsl.g:134:4: (lv_classrooms_5_0= ruleClassroom )
            	    // InternalClassroomDsl.g:135:5: lv_classrooms_5_0= ruleClassroom
            	    {

            	    					newCompositeNode(grammarAccess.getSmartClassroomSystemAccess().getClassroomsClassroomParserRuleCall_5_0());
            	    				
            	    pushFollow(FOLLOW_6);
            	    lv_classrooms_5_0=ruleClassroom();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getSmartClassroomSystemRule());
            	    					}
            	    					add(
            	    						current,
            	    						"classrooms",
            	    						lv_classrooms_5_0,
            	    						"cmp453.group12.classroom.dsl.ClassroomDsl.Classroom");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop2;
                }
            } while (true);

            // InternalClassroomDsl.g:152:3: ( (lv_notificationService_6_0= ruleNotificationService ) )?
            int alt3=2;
            int LA3_0 = input.LA(1);

            if ( (LA3_0==31) ) {
                alt3=1;
            }
            switch (alt3) {
                case 1 :
                    // InternalClassroomDsl.g:153:4: (lv_notificationService_6_0= ruleNotificationService )
                    {
                    // InternalClassroomDsl.g:153:4: (lv_notificationService_6_0= ruleNotificationService )
                    // InternalClassroomDsl.g:154:5: lv_notificationService_6_0= ruleNotificationService
                    {

                    					newCompositeNode(grammarAccess.getSmartClassroomSystemAccess().getNotificationServiceNotificationServiceParserRuleCall_6_0());
                    				
                    pushFollow(FOLLOW_7);
                    lv_notificationService_6_0=ruleNotificationService();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getSmartClassroomSystemRule());
                    					}
                    					set(
                    						current,
                    						"notificationService",
                    						lv_notificationService_6_0,
                    						"cmp453.group12.classroom.dsl.ClassroomDsl.NotificationService");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }
                    break;

            }

            // InternalClassroomDsl.g:171:3: ( (lv_automationrules_7_0= ruleAutomationRule ) )*
            loop4:
            do {
                int alt4=2;
                int LA4_0 = input.LA(1);

                if ( (LA4_0==32) ) {
                    alt4=1;
                }


                switch (alt4) {
            	case 1 :
            	    // InternalClassroomDsl.g:172:4: (lv_automationrules_7_0= ruleAutomationRule )
            	    {
            	    // InternalClassroomDsl.g:172:4: (lv_automationrules_7_0= ruleAutomationRule )
            	    // InternalClassroomDsl.g:173:5: lv_automationrules_7_0= ruleAutomationRule
            	    {

            	    					newCompositeNode(grammarAccess.getSmartClassroomSystemAccess().getAutomationrulesAutomationRuleParserRuleCall_7_0());
            	    				
            	    pushFollow(FOLLOW_7);
            	    lv_automationrules_7_0=ruleAutomationRule();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getSmartClassroomSystemRule());
            	    					}
            	    					add(
            	    						current,
            	    						"automationrules",
            	    						lv_automationrules_7_0,
            	    						"cmp453.group12.classroom.dsl.ClassroomDsl.AutomationRule");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop4;
                }
            } while (true);

            // InternalClassroomDsl.g:190:3: ( (lv_simulation_8_0= ruleSimulation ) )?
            int alt5=2;
            int LA5_0 = input.LA(1);

            if ( (LA5_0==44) ) {
                alt5=1;
            }
            switch (alt5) {
                case 1 :
                    // InternalClassroomDsl.g:191:4: (lv_simulation_8_0= ruleSimulation )
                    {
                    // InternalClassroomDsl.g:191:4: (lv_simulation_8_0= ruleSimulation )
                    // InternalClassroomDsl.g:192:5: lv_simulation_8_0= ruleSimulation
                    {

                    					newCompositeNode(grammarAccess.getSmartClassroomSystemAccess().getSimulationSimulationParserRuleCall_8_0());
                    				
                    pushFollow(FOLLOW_8);
                    lv_simulation_8_0=ruleSimulation();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getSmartClassroomSystemRule());
                    					}
                    					set(
                    						current,
                    						"simulation",
                    						lv_simulation_8_0,
                    						"cmp453.group12.classroom.dsl.ClassroomDsl.Simulation");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }
                    break;

            }

            otherlv_9=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_9, grammarAccess.getSmartClassroomSystemAccess().getRightCurlyBracketKeyword_9());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSmartClassroomSystem"


    // $ANTLR start "entryRuleCourse"
    // InternalClassroomDsl.g:217:1: entryRuleCourse returns [EObject current=null] : iv_ruleCourse= ruleCourse EOF ;
    public final EObject entryRuleCourse() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCourse = null;


        try {
            // InternalClassroomDsl.g:217:47: (iv_ruleCourse= ruleCourse EOF )
            // InternalClassroomDsl.g:218:2: iv_ruleCourse= ruleCourse EOF
            {
             newCompositeNode(grammarAccess.getCourseRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCourse=ruleCourse();

            state._fsp--;

             current =iv_ruleCourse; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleCourse"


    // $ANTLR start "ruleCourse"
    // InternalClassroomDsl.g:224:1: ruleCourse returns [EObject current=null] : (otherlv_0= 'course' ( (lv_code_1_0= ruleEntityId ) ) ( (lv_name_2_0= ruleEString ) ) otherlv_3= 'students' ( (lv_registeredStudents_4_0= ruleEInt ) ) ) ;
    public final EObject ruleCourse() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_3=null;
        AntlrDatatypeRuleToken lv_code_1_0 = null;

        AntlrDatatypeRuleToken lv_name_2_0 = null;

        AntlrDatatypeRuleToken lv_registeredStudents_4_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:230:2: ( (otherlv_0= 'course' ( (lv_code_1_0= ruleEntityId ) ) ( (lv_name_2_0= ruleEString ) ) otherlv_3= 'students' ( (lv_registeredStudents_4_0= ruleEInt ) ) ) )
            // InternalClassroomDsl.g:231:2: (otherlv_0= 'course' ( (lv_code_1_0= ruleEntityId ) ) ( (lv_name_2_0= ruleEString ) ) otherlv_3= 'students' ( (lv_registeredStudents_4_0= ruleEInt ) ) )
            {
            // InternalClassroomDsl.g:231:2: (otherlv_0= 'course' ( (lv_code_1_0= ruleEntityId ) ) ( (lv_name_2_0= ruleEString ) ) otherlv_3= 'students' ( (lv_registeredStudents_4_0= ruleEInt ) ) )
            // InternalClassroomDsl.g:232:3: otherlv_0= 'course' ( (lv_code_1_0= ruleEntityId ) ) ( (lv_name_2_0= ruleEString ) ) otherlv_3= 'students' ( (lv_registeredStudents_4_0= ruleEInt ) )
            {
            otherlv_0=(Token)match(input,14,FOLLOW_9); 

            			newLeafNode(otherlv_0, grammarAccess.getCourseAccess().getCourseKeyword_0());
            		
            // InternalClassroomDsl.g:236:3: ( (lv_code_1_0= ruleEntityId ) )
            // InternalClassroomDsl.g:237:4: (lv_code_1_0= ruleEntityId )
            {
            // InternalClassroomDsl.g:237:4: (lv_code_1_0= ruleEntityId )
            // InternalClassroomDsl.g:238:5: lv_code_1_0= ruleEntityId
            {

            					newCompositeNode(grammarAccess.getCourseAccess().getCodeEntityIdParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_3);
            lv_code_1_0=ruleEntityId();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getCourseRule());
            					}
            					set(
            						current,
            						"code",
            						lv_code_1_0,
            						"cmp453.group12.classroom.dsl.ClassroomDsl.EntityId");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalClassroomDsl.g:255:3: ( (lv_name_2_0= ruleEString ) )
            // InternalClassroomDsl.g:256:4: (lv_name_2_0= ruleEString )
            {
            // InternalClassroomDsl.g:256:4: (lv_name_2_0= ruleEString )
            // InternalClassroomDsl.g:257:5: lv_name_2_0= ruleEString
            {

            					newCompositeNode(grammarAccess.getCourseAccess().getNameEStringParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_10);
            lv_name_2_0=ruleEString();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getCourseRule());
            					}
            					set(
            						current,
            						"name",
            						lv_name_2_0,
            						"cmp453.group12.classroom.dsl.ClassroomDsl.EString");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_3=(Token)match(input,15,FOLLOW_11); 

            			newLeafNode(otherlv_3, grammarAccess.getCourseAccess().getStudentsKeyword_3());
            		
            // InternalClassroomDsl.g:278:3: ( (lv_registeredStudents_4_0= ruleEInt ) )
            // InternalClassroomDsl.g:279:4: (lv_registeredStudents_4_0= ruleEInt )
            {
            // InternalClassroomDsl.g:279:4: (lv_registeredStudents_4_0= ruleEInt )
            // InternalClassroomDsl.g:280:5: lv_registeredStudents_4_0= ruleEInt
            {

            					newCompositeNode(grammarAccess.getCourseAccess().getRegisteredStudentsEIntParserRuleCall_4_0());
            				
            pushFollow(FOLLOW_2);
            lv_registeredStudents_4_0=ruleEInt();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getCourseRule());
            					}
            					set(
            						current,
            						"registeredStudents",
            						lv_registeredStudents_4_0,
            						"cmp453.group12.classroom.dsl.ClassroomDsl.EInt");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleCourse"


    // $ANTLR start "entryRuleClassroom"
    // InternalClassroomDsl.g:301:1: entryRuleClassroom returns [EObject current=null] : iv_ruleClassroom= ruleClassroom EOF ;
    public final EObject entryRuleClassroom() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleClassroom = null;


        try {
            // InternalClassroomDsl.g:301:50: (iv_ruleClassroom= ruleClassroom EOF )
            // InternalClassroomDsl.g:302:2: iv_ruleClassroom= ruleClassroom EOF
            {
             newCompositeNode(grammarAccess.getClassroomRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleClassroom=ruleClassroom();

            state._fsp--;

             current =iv_ruleClassroom; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleClassroom"


    // $ANTLR start "ruleClassroom"
    // InternalClassroomDsl.g:308:1: ruleClassroom returns [EObject current=null] : (otherlv_0= 'classroom' ( (lv_id_1_0= ruleEntityId ) ) ( (lv_name_2_0= ruleEString ) ) otherlv_3= '{' otherlv_4= 'capacity' ( (lv_capacity_5_0= ruleEInt ) ) otherlv_6= 'floor' ( (lv_floor_7_0= ruleEInt ) ) ( (lv_equipments_8_0= ruleEquipment ) )* ( (lv_sensors_9_0= ruleSensor ) )* ( (lv_schedules_10_0= ruleSchedule ) )* otherlv_11= '}' ) ;
    public final EObject ruleClassroom() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token otherlv_6=null;
        Token otherlv_11=null;
        AntlrDatatypeRuleToken lv_id_1_0 = null;

        AntlrDatatypeRuleToken lv_name_2_0 = null;

        AntlrDatatypeRuleToken lv_capacity_5_0 = null;

        AntlrDatatypeRuleToken lv_floor_7_0 = null;

        EObject lv_equipments_8_0 = null;

        EObject lv_sensors_9_0 = null;

        EObject lv_schedules_10_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:314:2: ( (otherlv_0= 'classroom' ( (lv_id_1_0= ruleEntityId ) ) ( (lv_name_2_0= ruleEString ) ) otherlv_3= '{' otherlv_4= 'capacity' ( (lv_capacity_5_0= ruleEInt ) ) otherlv_6= 'floor' ( (lv_floor_7_0= ruleEInt ) ) ( (lv_equipments_8_0= ruleEquipment ) )* ( (lv_sensors_9_0= ruleSensor ) )* ( (lv_schedules_10_0= ruleSchedule ) )* otherlv_11= '}' ) )
            // InternalClassroomDsl.g:315:2: (otherlv_0= 'classroom' ( (lv_id_1_0= ruleEntityId ) ) ( (lv_name_2_0= ruleEString ) ) otherlv_3= '{' otherlv_4= 'capacity' ( (lv_capacity_5_0= ruleEInt ) ) otherlv_6= 'floor' ( (lv_floor_7_0= ruleEInt ) ) ( (lv_equipments_8_0= ruleEquipment ) )* ( (lv_sensors_9_0= ruleSensor ) )* ( (lv_schedules_10_0= ruleSchedule ) )* otherlv_11= '}' )
            {
            // InternalClassroomDsl.g:315:2: (otherlv_0= 'classroom' ( (lv_id_1_0= ruleEntityId ) ) ( (lv_name_2_0= ruleEString ) ) otherlv_3= '{' otherlv_4= 'capacity' ( (lv_capacity_5_0= ruleEInt ) ) otherlv_6= 'floor' ( (lv_floor_7_0= ruleEInt ) ) ( (lv_equipments_8_0= ruleEquipment ) )* ( (lv_sensors_9_0= ruleSensor ) )* ( (lv_schedules_10_0= ruleSchedule ) )* otherlv_11= '}' )
            // InternalClassroomDsl.g:316:3: otherlv_0= 'classroom' ( (lv_id_1_0= ruleEntityId ) ) ( (lv_name_2_0= ruleEString ) ) otherlv_3= '{' otherlv_4= 'capacity' ( (lv_capacity_5_0= ruleEInt ) ) otherlv_6= 'floor' ( (lv_floor_7_0= ruleEInt ) ) ( (lv_equipments_8_0= ruleEquipment ) )* ( (lv_sensors_9_0= ruleSensor ) )* ( (lv_schedules_10_0= ruleSchedule ) )* otherlv_11= '}'
            {
            otherlv_0=(Token)match(input,16,FOLLOW_9); 

            			newLeafNode(otherlv_0, grammarAccess.getClassroomAccess().getClassroomKeyword_0());
            		
            // InternalClassroomDsl.g:320:3: ( (lv_id_1_0= ruleEntityId ) )
            // InternalClassroomDsl.g:321:4: (lv_id_1_0= ruleEntityId )
            {
            // InternalClassroomDsl.g:321:4: (lv_id_1_0= ruleEntityId )
            // InternalClassroomDsl.g:322:5: lv_id_1_0= ruleEntityId
            {

            					newCompositeNode(grammarAccess.getClassroomAccess().getIdEntityIdParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_3);
            lv_id_1_0=ruleEntityId();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getClassroomRule());
            					}
            					set(
            						current,
            						"id",
            						lv_id_1_0,
            						"cmp453.group12.classroom.dsl.ClassroomDsl.EntityId");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalClassroomDsl.g:339:3: ( (lv_name_2_0= ruleEString ) )
            // InternalClassroomDsl.g:340:4: (lv_name_2_0= ruleEString )
            {
            // InternalClassroomDsl.g:340:4: (lv_name_2_0= ruleEString )
            // InternalClassroomDsl.g:341:5: lv_name_2_0= ruleEString
            {

            					newCompositeNode(grammarAccess.getClassroomAccess().getNameEStringParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_4);
            lv_name_2_0=ruleEString();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getClassroomRule());
            					}
            					set(
            						current,
            						"name",
            						lv_name_2_0,
            						"cmp453.group12.classroom.dsl.ClassroomDsl.EString");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_3=(Token)match(input,12,FOLLOW_12); 

            			newLeafNode(otherlv_3, grammarAccess.getClassroomAccess().getLeftCurlyBracketKeyword_3());
            		
            otherlv_4=(Token)match(input,17,FOLLOW_11); 

            			newLeafNode(otherlv_4, grammarAccess.getClassroomAccess().getCapacityKeyword_4());
            		
            // InternalClassroomDsl.g:366:3: ( (lv_capacity_5_0= ruleEInt ) )
            // InternalClassroomDsl.g:367:4: (lv_capacity_5_0= ruleEInt )
            {
            // InternalClassroomDsl.g:367:4: (lv_capacity_5_0= ruleEInt )
            // InternalClassroomDsl.g:368:5: lv_capacity_5_0= ruleEInt
            {

            					newCompositeNode(grammarAccess.getClassroomAccess().getCapacityEIntParserRuleCall_5_0());
            				
            pushFollow(FOLLOW_13);
            lv_capacity_5_0=ruleEInt();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getClassroomRule());
            					}
            					set(
            						current,
            						"capacity",
            						lv_capacity_5_0,
            						"cmp453.group12.classroom.dsl.ClassroomDsl.EInt");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_6=(Token)match(input,18,FOLLOW_11); 

            			newLeafNode(otherlv_6, grammarAccess.getClassroomAccess().getFloorKeyword_6());
            		
            // InternalClassroomDsl.g:389:3: ( (lv_floor_7_0= ruleEInt ) )
            // InternalClassroomDsl.g:390:4: (lv_floor_7_0= ruleEInt )
            {
            // InternalClassroomDsl.g:390:4: (lv_floor_7_0= ruleEInt )
            // InternalClassroomDsl.g:391:5: lv_floor_7_0= ruleEInt
            {

            					newCompositeNode(grammarAccess.getClassroomAccess().getFloorEIntParserRuleCall_7_0());
            				
            pushFollow(FOLLOW_14);
            lv_floor_7_0=ruleEInt();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getClassroomRule());
            					}
            					set(
            						current,
            						"floor",
            						lv_floor_7_0,
            						"cmp453.group12.classroom.dsl.ClassroomDsl.EInt");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalClassroomDsl.g:408:3: ( (lv_equipments_8_0= ruleEquipment ) )*
            loop6:
            do {
                int alt6=2;
                int LA6_0 = input.LA(1);

                if ( (LA6_0==19||(LA6_0>=21 && LA6_0<=22)) ) {
                    alt6=1;
                }


                switch (alt6) {
            	case 1 :
            	    // InternalClassroomDsl.g:409:4: (lv_equipments_8_0= ruleEquipment )
            	    {
            	    // InternalClassroomDsl.g:409:4: (lv_equipments_8_0= ruleEquipment )
            	    // InternalClassroomDsl.g:410:5: lv_equipments_8_0= ruleEquipment
            	    {

            	    					newCompositeNode(grammarAccess.getClassroomAccess().getEquipmentsEquipmentParserRuleCall_8_0());
            	    				
            	    pushFollow(FOLLOW_14);
            	    lv_equipments_8_0=ruleEquipment();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getClassroomRule());
            	    					}
            	    					add(
            	    						current,
            	    						"equipments",
            	    						lv_equipments_8_0,
            	    						"cmp453.group12.classroom.dsl.ClassroomDsl.Equipment");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop6;
                }
            } while (true);

            // InternalClassroomDsl.g:427:3: ( (lv_sensors_9_0= ruleSensor ) )*
            loop7:
            do {
                int alt7=2;
                int LA7_0 = input.LA(1);

                if ( (LA7_0==24) ) {
                    alt7=1;
                }


                switch (alt7) {
            	case 1 :
            	    // InternalClassroomDsl.g:428:4: (lv_sensors_9_0= ruleSensor )
            	    {
            	    // InternalClassroomDsl.g:428:4: (lv_sensors_9_0= ruleSensor )
            	    // InternalClassroomDsl.g:429:5: lv_sensors_9_0= ruleSensor
            	    {

            	    					newCompositeNode(grammarAccess.getClassroomAccess().getSensorsSensorParserRuleCall_9_0());
            	    				
            	    pushFollow(FOLLOW_15);
            	    lv_sensors_9_0=ruleSensor();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getClassroomRule());
            	    					}
            	    					add(
            	    						current,
            	    						"sensors",
            	    						lv_sensors_9_0,
            	    						"cmp453.group12.classroom.dsl.ClassroomDsl.Sensor");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop7;
                }
            } while (true);

            // InternalClassroomDsl.g:446:3: ( (lv_schedules_10_0= ruleSchedule ) )*
            loop8:
            do {
                int alt8=2;
                int LA8_0 = input.LA(1);

                if ( (LA8_0==27) ) {
                    alt8=1;
                }


                switch (alt8) {
            	case 1 :
            	    // InternalClassroomDsl.g:447:4: (lv_schedules_10_0= ruleSchedule )
            	    {
            	    // InternalClassroomDsl.g:447:4: (lv_schedules_10_0= ruleSchedule )
            	    // InternalClassroomDsl.g:448:5: lv_schedules_10_0= ruleSchedule
            	    {

            	    					newCompositeNode(grammarAccess.getClassroomAccess().getSchedulesScheduleParserRuleCall_10_0());
            	    				
            	    pushFollow(FOLLOW_16);
            	    lv_schedules_10_0=ruleSchedule();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getClassroomRule());
            	    					}
            	    					add(
            	    						current,
            	    						"schedules",
            	    						lv_schedules_10_0,
            	    						"cmp453.group12.classroom.dsl.ClassroomDsl.Schedule");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop8;
                }
            } while (true);

            otherlv_11=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_11, grammarAccess.getClassroomAccess().getRightCurlyBracketKeyword_11());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleClassroom"


    // $ANTLR start "entryRuleEquipment"
    // InternalClassroomDsl.g:473:1: entryRuleEquipment returns [EObject current=null] : iv_ruleEquipment= ruleEquipment EOF ;
    public final EObject entryRuleEquipment() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleEquipment = null;


        try {
            // InternalClassroomDsl.g:473:50: (iv_ruleEquipment= ruleEquipment EOF )
            // InternalClassroomDsl.g:474:2: iv_ruleEquipment= ruleEquipment EOF
            {
             newCompositeNode(grammarAccess.getEquipmentRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEquipment=ruleEquipment();

            state._fsp--;

             current =iv_ruleEquipment; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEquipment"


    // $ANTLR start "ruleEquipment"
    // InternalClassroomDsl.g:480:1: ruleEquipment returns [EObject current=null] : (this_Projector_0= ruleProjector | this_Light_1= ruleLight | this_HVAC_2= ruleHVAC ) ;
    public final EObject ruleEquipment() throws RecognitionException {
        EObject current = null;

        EObject this_Projector_0 = null;

        EObject this_Light_1 = null;

        EObject this_HVAC_2 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:486:2: ( (this_Projector_0= ruleProjector | this_Light_1= ruleLight | this_HVAC_2= ruleHVAC ) )
            // InternalClassroomDsl.g:487:2: (this_Projector_0= ruleProjector | this_Light_1= ruleLight | this_HVAC_2= ruleHVAC )
            {
            // InternalClassroomDsl.g:487:2: (this_Projector_0= ruleProjector | this_Light_1= ruleLight | this_HVAC_2= ruleHVAC )
            int alt9=3;
            switch ( input.LA(1) ) {
            case 19:
                {
                alt9=1;
                }
                break;
            case 21:
                {
                alt9=2;
                }
                break;
            case 22:
                {
                alt9=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 9, 0, input);

                throw nvae;
            }

            switch (alt9) {
                case 1 :
                    // InternalClassroomDsl.g:488:3: this_Projector_0= ruleProjector
                    {

                    			newCompositeNode(grammarAccess.getEquipmentAccess().getProjectorParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_Projector_0=ruleProjector();

                    state._fsp--;


                    			current = this_Projector_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:497:3: this_Light_1= ruleLight
                    {

                    			newCompositeNode(grammarAccess.getEquipmentAccess().getLightParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_Light_1=ruleLight();

                    state._fsp--;


                    			current = this_Light_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 3 :
                    // InternalClassroomDsl.g:506:3: this_HVAC_2= ruleHVAC
                    {

                    			newCompositeNode(grammarAccess.getEquipmentAccess().getHVACParserRuleCall_2());
                    		
                    pushFollow(FOLLOW_2);
                    this_HVAC_2=ruleHVAC();

                    state._fsp--;


                    			current = this_HVAC_2;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEquipment"


    // $ANTLR start "entryRuleProjector"
    // InternalClassroomDsl.g:518:1: entryRuleProjector returns [EObject current=null] : iv_ruleProjector= ruleProjector EOF ;
    public final EObject entryRuleProjector() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleProjector = null;


        try {
            // InternalClassroomDsl.g:518:50: (iv_ruleProjector= ruleProjector EOF )
            // InternalClassroomDsl.g:519:2: iv_ruleProjector= ruleProjector EOF
            {
             newCompositeNode(grammarAccess.getProjectorRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleProjector=ruleProjector();

            state._fsp--;

             current =iv_ruleProjector; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleProjector"


    // $ANTLR start "ruleProjector"
    // InternalClassroomDsl.g:525:1: ruleProjector returns [EObject current=null] : (otherlv_0= 'projector' ( (lv_id_1_0= ruleEntityId ) ) otherlv_2= 'state' ( (lv_state_3_0= ruleOperationalState ) ) ) ;
    public final EObject ruleProjector() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        AntlrDatatypeRuleToken lv_id_1_0 = null;

        Enumerator lv_state_3_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:531:2: ( (otherlv_0= 'projector' ( (lv_id_1_0= ruleEntityId ) ) otherlv_2= 'state' ( (lv_state_3_0= ruleOperationalState ) ) ) )
            // InternalClassroomDsl.g:532:2: (otherlv_0= 'projector' ( (lv_id_1_0= ruleEntityId ) ) otherlv_2= 'state' ( (lv_state_3_0= ruleOperationalState ) ) )
            {
            // InternalClassroomDsl.g:532:2: (otherlv_0= 'projector' ( (lv_id_1_0= ruleEntityId ) ) otherlv_2= 'state' ( (lv_state_3_0= ruleOperationalState ) ) )
            // InternalClassroomDsl.g:533:3: otherlv_0= 'projector' ( (lv_id_1_0= ruleEntityId ) ) otherlv_2= 'state' ( (lv_state_3_0= ruleOperationalState ) )
            {
            otherlv_0=(Token)match(input,19,FOLLOW_9); 

            			newLeafNode(otherlv_0, grammarAccess.getProjectorAccess().getProjectorKeyword_0());
            		
            // InternalClassroomDsl.g:537:3: ( (lv_id_1_0= ruleEntityId ) )
            // InternalClassroomDsl.g:538:4: (lv_id_1_0= ruleEntityId )
            {
            // InternalClassroomDsl.g:538:4: (lv_id_1_0= ruleEntityId )
            // InternalClassroomDsl.g:539:5: lv_id_1_0= ruleEntityId
            {

            					newCompositeNode(grammarAccess.getProjectorAccess().getIdEntityIdParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_17);
            lv_id_1_0=ruleEntityId();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getProjectorRule());
            					}
            					set(
            						current,
            						"id",
            						lv_id_1_0,
            						"cmp453.group12.classroom.dsl.ClassroomDsl.EntityId");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_2=(Token)match(input,20,FOLLOW_18); 

            			newLeafNode(otherlv_2, grammarAccess.getProjectorAccess().getStateKeyword_2());
            		
            // InternalClassroomDsl.g:560:3: ( (lv_state_3_0= ruleOperationalState ) )
            // InternalClassroomDsl.g:561:4: (lv_state_3_0= ruleOperationalState )
            {
            // InternalClassroomDsl.g:561:4: (lv_state_3_0= ruleOperationalState )
            // InternalClassroomDsl.g:562:5: lv_state_3_0= ruleOperationalState
            {

            					newCompositeNode(grammarAccess.getProjectorAccess().getStateOperationalStateEnumRuleCall_3_0());
            				
            pushFollow(FOLLOW_2);
            lv_state_3_0=ruleOperationalState();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getProjectorRule());
            					}
            					set(
            						current,
            						"state",
            						lv_state_3_0,
            						"cmp453.group12.classroom.dsl.ClassroomDsl.OperationalState");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleProjector"


    // $ANTLR start "entryRuleLight"
    // InternalClassroomDsl.g:583:1: entryRuleLight returns [EObject current=null] : iv_ruleLight= ruleLight EOF ;
    public final EObject entryRuleLight() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleLight = null;


        try {
            // InternalClassroomDsl.g:583:46: (iv_ruleLight= ruleLight EOF )
            // InternalClassroomDsl.g:584:2: iv_ruleLight= ruleLight EOF
            {
             newCompositeNode(grammarAccess.getLightRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleLight=ruleLight();

            state._fsp--;

             current =iv_ruleLight; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleLight"


    // $ANTLR start "ruleLight"
    // InternalClassroomDsl.g:590:1: ruleLight returns [EObject current=null] : (otherlv_0= 'light' ( (lv_id_1_0= ruleEntityId ) ) otherlv_2= 'state' ( (lv_state_3_0= ruleOperationalState ) ) ) ;
    public final EObject ruleLight() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        AntlrDatatypeRuleToken lv_id_1_0 = null;

        Enumerator lv_state_3_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:596:2: ( (otherlv_0= 'light' ( (lv_id_1_0= ruleEntityId ) ) otherlv_2= 'state' ( (lv_state_3_0= ruleOperationalState ) ) ) )
            // InternalClassroomDsl.g:597:2: (otherlv_0= 'light' ( (lv_id_1_0= ruleEntityId ) ) otherlv_2= 'state' ( (lv_state_3_0= ruleOperationalState ) ) )
            {
            // InternalClassroomDsl.g:597:2: (otherlv_0= 'light' ( (lv_id_1_0= ruleEntityId ) ) otherlv_2= 'state' ( (lv_state_3_0= ruleOperationalState ) ) )
            // InternalClassroomDsl.g:598:3: otherlv_0= 'light' ( (lv_id_1_0= ruleEntityId ) ) otherlv_2= 'state' ( (lv_state_3_0= ruleOperationalState ) )
            {
            otherlv_0=(Token)match(input,21,FOLLOW_9); 

            			newLeafNode(otherlv_0, grammarAccess.getLightAccess().getLightKeyword_0());
            		
            // InternalClassroomDsl.g:602:3: ( (lv_id_1_0= ruleEntityId ) )
            // InternalClassroomDsl.g:603:4: (lv_id_1_0= ruleEntityId )
            {
            // InternalClassroomDsl.g:603:4: (lv_id_1_0= ruleEntityId )
            // InternalClassroomDsl.g:604:5: lv_id_1_0= ruleEntityId
            {

            					newCompositeNode(grammarAccess.getLightAccess().getIdEntityIdParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_17);
            lv_id_1_0=ruleEntityId();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getLightRule());
            					}
            					set(
            						current,
            						"id",
            						lv_id_1_0,
            						"cmp453.group12.classroom.dsl.ClassroomDsl.EntityId");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_2=(Token)match(input,20,FOLLOW_18); 

            			newLeafNode(otherlv_2, grammarAccess.getLightAccess().getStateKeyword_2());
            		
            // InternalClassroomDsl.g:625:3: ( (lv_state_3_0= ruleOperationalState ) )
            // InternalClassroomDsl.g:626:4: (lv_state_3_0= ruleOperationalState )
            {
            // InternalClassroomDsl.g:626:4: (lv_state_3_0= ruleOperationalState )
            // InternalClassroomDsl.g:627:5: lv_state_3_0= ruleOperationalState
            {

            					newCompositeNode(grammarAccess.getLightAccess().getStateOperationalStateEnumRuleCall_3_0());
            				
            pushFollow(FOLLOW_2);
            lv_state_3_0=ruleOperationalState();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getLightRule());
            					}
            					set(
            						current,
            						"state",
            						lv_state_3_0,
            						"cmp453.group12.classroom.dsl.ClassroomDsl.OperationalState");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleLight"


    // $ANTLR start "entryRuleHVAC"
    // InternalClassroomDsl.g:648:1: entryRuleHVAC returns [EObject current=null] : iv_ruleHVAC= ruleHVAC EOF ;
    public final EObject entryRuleHVAC() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleHVAC = null;


        try {
            // InternalClassroomDsl.g:648:45: (iv_ruleHVAC= ruleHVAC EOF )
            // InternalClassroomDsl.g:649:2: iv_ruleHVAC= ruleHVAC EOF
            {
             newCompositeNode(grammarAccess.getHVACRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleHVAC=ruleHVAC();

            state._fsp--;

             current =iv_ruleHVAC; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleHVAC"


    // $ANTLR start "ruleHVAC"
    // InternalClassroomDsl.g:655:1: ruleHVAC returns [EObject current=null] : (otherlv_0= 'hvac' ( (lv_id_1_0= ruleEntityId ) ) otherlv_2= 'state' ( (lv_state_3_0= ruleOperationalState ) ) otherlv_4= 'mode' ( (lv_mode_5_0= ruleHVACMode ) ) ) ;
    public final EObject ruleHVAC() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        AntlrDatatypeRuleToken lv_id_1_0 = null;

        Enumerator lv_state_3_0 = null;

        Enumerator lv_mode_5_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:661:2: ( (otherlv_0= 'hvac' ( (lv_id_1_0= ruleEntityId ) ) otherlv_2= 'state' ( (lv_state_3_0= ruleOperationalState ) ) otherlv_4= 'mode' ( (lv_mode_5_0= ruleHVACMode ) ) ) )
            // InternalClassroomDsl.g:662:2: (otherlv_0= 'hvac' ( (lv_id_1_0= ruleEntityId ) ) otherlv_2= 'state' ( (lv_state_3_0= ruleOperationalState ) ) otherlv_4= 'mode' ( (lv_mode_5_0= ruleHVACMode ) ) )
            {
            // InternalClassroomDsl.g:662:2: (otherlv_0= 'hvac' ( (lv_id_1_0= ruleEntityId ) ) otherlv_2= 'state' ( (lv_state_3_0= ruleOperationalState ) ) otherlv_4= 'mode' ( (lv_mode_5_0= ruleHVACMode ) ) )
            // InternalClassroomDsl.g:663:3: otherlv_0= 'hvac' ( (lv_id_1_0= ruleEntityId ) ) otherlv_2= 'state' ( (lv_state_3_0= ruleOperationalState ) ) otherlv_4= 'mode' ( (lv_mode_5_0= ruleHVACMode ) )
            {
            otherlv_0=(Token)match(input,22,FOLLOW_9); 

            			newLeafNode(otherlv_0, grammarAccess.getHVACAccess().getHvacKeyword_0());
            		
            // InternalClassroomDsl.g:667:3: ( (lv_id_1_0= ruleEntityId ) )
            // InternalClassroomDsl.g:668:4: (lv_id_1_0= ruleEntityId )
            {
            // InternalClassroomDsl.g:668:4: (lv_id_1_0= ruleEntityId )
            // InternalClassroomDsl.g:669:5: lv_id_1_0= ruleEntityId
            {

            					newCompositeNode(grammarAccess.getHVACAccess().getIdEntityIdParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_17);
            lv_id_1_0=ruleEntityId();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getHVACRule());
            					}
            					set(
            						current,
            						"id",
            						lv_id_1_0,
            						"cmp453.group12.classroom.dsl.ClassroomDsl.EntityId");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_2=(Token)match(input,20,FOLLOW_18); 

            			newLeafNode(otherlv_2, grammarAccess.getHVACAccess().getStateKeyword_2());
            		
            // InternalClassroomDsl.g:690:3: ( (lv_state_3_0= ruleOperationalState ) )
            // InternalClassroomDsl.g:691:4: (lv_state_3_0= ruleOperationalState )
            {
            // InternalClassroomDsl.g:691:4: (lv_state_3_0= ruleOperationalState )
            // InternalClassroomDsl.g:692:5: lv_state_3_0= ruleOperationalState
            {

            					newCompositeNode(grammarAccess.getHVACAccess().getStateOperationalStateEnumRuleCall_3_0());
            				
            pushFollow(FOLLOW_19);
            lv_state_3_0=ruleOperationalState();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getHVACRule());
            					}
            					set(
            						current,
            						"state",
            						lv_state_3_0,
            						"cmp453.group12.classroom.dsl.ClassroomDsl.OperationalState");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_4=(Token)match(input,23,FOLLOW_20); 

            			newLeafNode(otherlv_4, grammarAccess.getHVACAccess().getModeKeyword_4());
            		
            // InternalClassroomDsl.g:713:3: ( (lv_mode_5_0= ruleHVACMode ) )
            // InternalClassroomDsl.g:714:4: (lv_mode_5_0= ruleHVACMode )
            {
            // InternalClassroomDsl.g:714:4: (lv_mode_5_0= ruleHVACMode )
            // InternalClassroomDsl.g:715:5: lv_mode_5_0= ruleHVACMode
            {

            					newCompositeNode(grammarAccess.getHVACAccess().getModeHVACModeEnumRuleCall_5_0());
            				
            pushFollow(FOLLOW_2);
            lv_mode_5_0=ruleHVACMode();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getHVACRule());
            					}
            					set(
            						current,
            						"mode",
            						lv_mode_5_0,
            						"cmp453.group12.classroom.dsl.ClassroomDsl.HVACMode");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleHVAC"


    // $ANTLR start "entryRuleSensor"
    // InternalClassroomDsl.g:736:1: entryRuleSensor returns [EObject current=null] : iv_ruleSensor= ruleSensor EOF ;
    public final EObject entryRuleSensor() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSensor = null;


        try {
            // InternalClassroomDsl.g:736:47: (iv_ruleSensor= ruleSensor EOF )
            // InternalClassroomDsl.g:737:2: iv_ruleSensor= ruleSensor EOF
            {
             newCompositeNode(grammarAccess.getSensorRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSensor=ruleSensor();

            state._fsp--;

             current =iv_ruleSensor; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleSensor"


    // $ANTLR start "ruleSensor"
    // InternalClassroomDsl.g:743:1: ruleSensor returns [EObject current=null] : (otherlv_0= 'sensor' ( (lv_id_1_0= ruleEntityId ) ) otherlv_2= 'type' ( (lv_type_3_0= ruleSensorType ) ) otherlv_4= 'interval' ( (lv_measurementInterval_5_0= ruleEInt ) ) ) ;
    public final EObject ruleSensor() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        AntlrDatatypeRuleToken lv_id_1_0 = null;

        Enumerator lv_type_3_0 = null;

        AntlrDatatypeRuleToken lv_measurementInterval_5_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:749:2: ( (otherlv_0= 'sensor' ( (lv_id_1_0= ruleEntityId ) ) otherlv_2= 'type' ( (lv_type_3_0= ruleSensorType ) ) otherlv_4= 'interval' ( (lv_measurementInterval_5_0= ruleEInt ) ) ) )
            // InternalClassroomDsl.g:750:2: (otherlv_0= 'sensor' ( (lv_id_1_0= ruleEntityId ) ) otherlv_2= 'type' ( (lv_type_3_0= ruleSensorType ) ) otherlv_4= 'interval' ( (lv_measurementInterval_5_0= ruleEInt ) ) )
            {
            // InternalClassroomDsl.g:750:2: (otherlv_0= 'sensor' ( (lv_id_1_0= ruleEntityId ) ) otherlv_2= 'type' ( (lv_type_3_0= ruleSensorType ) ) otherlv_4= 'interval' ( (lv_measurementInterval_5_0= ruleEInt ) ) )
            // InternalClassroomDsl.g:751:3: otherlv_0= 'sensor' ( (lv_id_1_0= ruleEntityId ) ) otherlv_2= 'type' ( (lv_type_3_0= ruleSensorType ) ) otherlv_4= 'interval' ( (lv_measurementInterval_5_0= ruleEInt ) )
            {
            otherlv_0=(Token)match(input,24,FOLLOW_9); 

            			newLeafNode(otherlv_0, grammarAccess.getSensorAccess().getSensorKeyword_0());
            		
            // InternalClassroomDsl.g:755:3: ( (lv_id_1_0= ruleEntityId ) )
            // InternalClassroomDsl.g:756:4: (lv_id_1_0= ruleEntityId )
            {
            // InternalClassroomDsl.g:756:4: (lv_id_1_0= ruleEntityId )
            // InternalClassroomDsl.g:757:5: lv_id_1_0= ruleEntityId
            {

            					newCompositeNode(grammarAccess.getSensorAccess().getIdEntityIdParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_21);
            lv_id_1_0=ruleEntityId();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getSensorRule());
            					}
            					set(
            						current,
            						"id",
            						lv_id_1_0,
            						"cmp453.group12.classroom.dsl.ClassroomDsl.EntityId");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_2=(Token)match(input,25,FOLLOW_22); 

            			newLeafNode(otherlv_2, grammarAccess.getSensorAccess().getTypeKeyword_2());
            		
            // InternalClassroomDsl.g:778:3: ( (lv_type_3_0= ruleSensorType ) )
            // InternalClassroomDsl.g:779:4: (lv_type_3_0= ruleSensorType )
            {
            // InternalClassroomDsl.g:779:4: (lv_type_3_0= ruleSensorType )
            // InternalClassroomDsl.g:780:5: lv_type_3_0= ruleSensorType
            {

            					newCompositeNode(grammarAccess.getSensorAccess().getTypeSensorTypeEnumRuleCall_3_0());
            				
            pushFollow(FOLLOW_23);
            lv_type_3_0=ruleSensorType();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getSensorRule());
            					}
            					set(
            						current,
            						"type",
            						lv_type_3_0,
            						"cmp453.group12.classroom.dsl.ClassroomDsl.SensorType");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_4=(Token)match(input,26,FOLLOW_11); 

            			newLeafNode(otherlv_4, grammarAccess.getSensorAccess().getIntervalKeyword_4());
            		
            // InternalClassroomDsl.g:801:3: ( (lv_measurementInterval_5_0= ruleEInt ) )
            // InternalClassroomDsl.g:802:4: (lv_measurementInterval_5_0= ruleEInt )
            {
            // InternalClassroomDsl.g:802:4: (lv_measurementInterval_5_0= ruleEInt )
            // InternalClassroomDsl.g:803:5: lv_measurementInterval_5_0= ruleEInt
            {

            					newCompositeNode(grammarAccess.getSensorAccess().getMeasurementIntervalEIntParserRuleCall_5_0());
            				
            pushFollow(FOLLOW_2);
            lv_measurementInterval_5_0=ruleEInt();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getSensorRule());
            					}
            					set(
            						current,
            						"measurementInterval",
            						lv_measurementInterval_5_0,
            						"cmp453.group12.classroom.dsl.ClassroomDsl.EInt");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSensor"


    // $ANTLR start "entryRuleSchedule"
    // InternalClassroomDsl.g:824:1: entryRuleSchedule returns [EObject current=null] : iv_ruleSchedule= ruleSchedule EOF ;
    public final EObject entryRuleSchedule() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSchedule = null;


        try {
            // InternalClassroomDsl.g:824:49: (iv_ruleSchedule= ruleSchedule EOF )
            // InternalClassroomDsl.g:825:2: iv_ruleSchedule= ruleSchedule EOF
            {
             newCompositeNode(grammarAccess.getScheduleRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSchedule=ruleSchedule();

            state._fsp--;

             current =iv_ruleSchedule; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleSchedule"


    // $ANTLR start "ruleSchedule"
    // InternalClassroomDsl.g:831:1: ruleSchedule returns [EObject current=null] : (otherlv_0= 'schedule' ( ( ruleEntityId ) ) otherlv_2= 'on' ( (lv_day_3_0= ruleDayOfWeek ) ) otherlv_4= 'from' ( (lv_startTime_5_0= ruleEInt ) ) otherlv_6= 'to' ( (lv_endTime_7_0= ruleEInt ) ) ) ;
    public final EObject ruleSchedule() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token otherlv_6=null;
        Enumerator lv_day_3_0 = null;

        AntlrDatatypeRuleToken lv_startTime_5_0 = null;

        AntlrDatatypeRuleToken lv_endTime_7_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:837:2: ( (otherlv_0= 'schedule' ( ( ruleEntityId ) ) otherlv_2= 'on' ( (lv_day_3_0= ruleDayOfWeek ) ) otherlv_4= 'from' ( (lv_startTime_5_0= ruleEInt ) ) otherlv_6= 'to' ( (lv_endTime_7_0= ruleEInt ) ) ) )
            // InternalClassroomDsl.g:838:2: (otherlv_0= 'schedule' ( ( ruleEntityId ) ) otherlv_2= 'on' ( (lv_day_3_0= ruleDayOfWeek ) ) otherlv_4= 'from' ( (lv_startTime_5_0= ruleEInt ) ) otherlv_6= 'to' ( (lv_endTime_7_0= ruleEInt ) ) )
            {
            // InternalClassroomDsl.g:838:2: (otherlv_0= 'schedule' ( ( ruleEntityId ) ) otherlv_2= 'on' ( (lv_day_3_0= ruleDayOfWeek ) ) otherlv_4= 'from' ( (lv_startTime_5_0= ruleEInt ) ) otherlv_6= 'to' ( (lv_endTime_7_0= ruleEInt ) ) )
            // InternalClassroomDsl.g:839:3: otherlv_0= 'schedule' ( ( ruleEntityId ) ) otherlv_2= 'on' ( (lv_day_3_0= ruleDayOfWeek ) ) otherlv_4= 'from' ( (lv_startTime_5_0= ruleEInt ) ) otherlv_6= 'to' ( (lv_endTime_7_0= ruleEInt ) )
            {
            otherlv_0=(Token)match(input,27,FOLLOW_9); 

            			newLeafNode(otherlv_0, grammarAccess.getScheduleAccess().getScheduleKeyword_0());
            		
            // InternalClassroomDsl.g:843:3: ( ( ruleEntityId ) )
            // InternalClassroomDsl.g:844:4: ( ruleEntityId )
            {
            // InternalClassroomDsl.g:844:4: ( ruleEntityId )
            // InternalClassroomDsl.g:845:5: ruleEntityId
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getScheduleRule());
            					}
            				

            					newCompositeNode(grammarAccess.getScheduleAccess().getCourseCourseCrossReference_1_0());
            				
            pushFollow(FOLLOW_24);
            ruleEntityId();

            state._fsp--;


            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_2=(Token)match(input,28,FOLLOW_25); 

            			newLeafNode(otherlv_2, grammarAccess.getScheduleAccess().getOnKeyword_2());
            		
            // InternalClassroomDsl.g:863:3: ( (lv_day_3_0= ruleDayOfWeek ) )
            // InternalClassroomDsl.g:864:4: (lv_day_3_0= ruleDayOfWeek )
            {
            // InternalClassroomDsl.g:864:4: (lv_day_3_0= ruleDayOfWeek )
            // InternalClassroomDsl.g:865:5: lv_day_3_0= ruleDayOfWeek
            {

            					newCompositeNode(grammarAccess.getScheduleAccess().getDayDayOfWeekEnumRuleCall_3_0());
            				
            pushFollow(FOLLOW_26);
            lv_day_3_0=ruleDayOfWeek();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getScheduleRule());
            					}
            					set(
            						current,
            						"day",
            						lv_day_3_0,
            						"cmp453.group12.classroom.dsl.ClassroomDsl.DayOfWeek");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_4=(Token)match(input,29,FOLLOW_11); 

            			newLeafNode(otherlv_4, grammarAccess.getScheduleAccess().getFromKeyword_4());
            		
            // InternalClassroomDsl.g:886:3: ( (lv_startTime_5_0= ruleEInt ) )
            // InternalClassroomDsl.g:887:4: (lv_startTime_5_0= ruleEInt )
            {
            // InternalClassroomDsl.g:887:4: (lv_startTime_5_0= ruleEInt )
            // InternalClassroomDsl.g:888:5: lv_startTime_5_0= ruleEInt
            {

            					newCompositeNode(grammarAccess.getScheduleAccess().getStartTimeEIntParserRuleCall_5_0());
            				
            pushFollow(FOLLOW_27);
            lv_startTime_5_0=ruleEInt();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getScheduleRule());
            					}
            					set(
            						current,
            						"startTime",
            						lv_startTime_5_0,
            						"cmp453.group12.classroom.dsl.ClassroomDsl.EInt");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_6=(Token)match(input,30,FOLLOW_11); 

            			newLeafNode(otherlv_6, grammarAccess.getScheduleAccess().getToKeyword_6());
            		
            // InternalClassroomDsl.g:909:3: ( (lv_endTime_7_0= ruleEInt ) )
            // InternalClassroomDsl.g:910:4: (lv_endTime_7_0= ruleEInt )
            {
            // InternalClassroomDsl.g:910:4: (lv_endTime_7_0= ruleEInt )
            // InternalClassroomDsl.g:911:5: lv_endTime_7_0= ruleEInt
            {

            					newCompositeNode(grammarAccess.getScheduleAccess().getEndTimeEIntParserRuleCall_7_0());
            				
            pushFollow(FOLLOW_2);
            lv_endTime_7_0=ruleEInt();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getScheduleRule());
            					}
            					set(
            						current,
            						"endTime",
            						lv_endTime_7_0,
            						"cmp453.group12.classroom.dsl.ClassroomDsl.EInt");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSchedule"


    // $ANTLR start "entryRuleNotificationService"
    // InternalClassroomDsl.g:932:1: entryRuleNotificationService returns [EObject current=null] : iv_ruleNotificationService= ruleNotificationService EOF ;
    public final EObject entryRuleNotificationService() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleNotificationService = null;


        try {
            // InternalClassroomDsl.g:932:60: (iv_ruleNotificationService= ruleNotificationService EOF )
            // InternalClassroomDsl.g:933:2: iv_ruleNotificationService= ruleNotificationService EOF
            {
             newCompositeNode(grammarAccess.getNotificationServiceRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleNotificationService=ruleNotificationService();

            state._fsp--;

             current =iv_ruleNotificationService; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleNotificationService"


    // $ANTLR start "ruleNotificationService"
    // InternalClassroomDsl.g:939:1: ruleNotificationService returns [EObject current=null] : ( () otherlv_1= 'notificationService' ( (lv_name_2_0= ruleEntityId ) ) ) ;
    public final EObject ruleNotificationService() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        AntlrDatatypeRuleToken lv_name_2_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:945:2: ( ( () otherlv_1= 'notificationService' ( (lv_name_2_0= ruleEntityId ) ) ) )
            // InternalClassroomDsl.g:946:2: ( () otherlv_1= 'notificationService' ( (lv_name_2_0= ruleEntityId ) ) )
            {
            // InternalClassroomDsl.g:946:2: ( () otherlv_1= 'notificationService' ( (lv_name_2_0= ruleEntityId ) ) )
            // InternalClassroomDsl.g:947:3: () otherlv_1= 'notificationService' ( (lv_name_2_0= ruleEntityId ) )
            {
            // InternalClassroomDsl.g:947:3: ()
            // InternalClassroomDsl.g:948:4: 
            {

            				current = forceCreateModelElement(
            					grammarAccess.getNotificationServiceAccess().getNotificationServiceAction_0(),
            					current);
            			

            }

            otherlv_1=(Token)match(input,31,FOLLOW_9); 

            			newLeafNode(otherlv_1, grammarAccess.getNotificationServiceAccess().getNotificationServiceKeyword_1());
            		
            // InternalClassroomDsl.g:958:3: ( (lv_name_2_0= ruleEntityId ) )
            // InternalClassroomDsl.g:959:4: (lv_name_2_0= ruleEntityId )
            {
            // InternalClassroomDsl.g:959:4: (lv_name_2_0= ruleEntityId )
            // InternalClassroomDsl.g:960:5: lv_name_2_0= ruleEntityId
            {

            					newCompositeNode(grammarAccess.getNotificationServiceAccess().getNameEntityIdParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_2);
            lv_name_2_0=ruleEntityId();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getNotificationServiceRule());
            					}
            					set(
            						current,
            						"name",
            						lv_name_2_0,
            						"cmp453.group12.classroom.dsl.ClassroomDsl.EntityId");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleNotificationService"


    // $ANTLR start "entryRuleAutomationRule"
    // InternalClassroomDsl.g:981:1: entryRuleAutomationRule returns [EObject current=null] : iv_ruleAutomationRule= ruleAutomationRule EOF ;
    public final EObject entryRuleAutomationRule() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleAutomationRule = null;


        try {
            // InternalClassroomDsl.g:981:55: (iv_ruleAutomationRule= ruleAutomationRule EOF )
            // InternalClassroomDsl.g:982:2: iv_ruleAutomationRule= ruleAutomationRule EOF
            {
             newCompositeNode(grammarAccess.getAutomationRuleRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleAutomationRule=ruleAutomationRule();

            state._fsp--;

             current =iv_ruleAutomationRule; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleAutomationRule"


    // $ANTLR start "ruleAutomationRule"
    // InternalClassroomDsl.g:988:1: ruleAutomationRule returns [EObject current=null] : (otherlv_0= 'rule' ( (lv_name_1_0= ruleEntityId ) ) otherlv_2= 'for' ( ( ruleEntityId ) ) otherlv_4= '{' (otherlv_5= 'when' ( (lv_conditions_6_0= ruleCondition ) ) (otherlv_7= ',' ( (lv_conditions_8_0= ruleCondition ) ) )* )? (otherlv_9= 'then' ( (lv_actions_10_0= ruleAction ) )* )? otherlv_11= '}' ) ;
    public final EObject ruleAutomationRule() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Token otherlv_9=null;
        Token otherlv_11=null;
        AntlrDatatypeRuleToken lv_name_1_0 = null;

        EObject lv_conditions_6_0 = null;

        EObject lv_conditions_8_0 = null;

        EObject lv_actions_10_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:994:2: ( (otherlv_0= 'rule' ( (lv_name_1_0= ruleEntityId ) ) otherlv_2= 'for' ( ( ruleEntityId ) ) otherlv_4= '{' (otherlv_5= 'when' ( (lv_conditions_6_0= ruleCondition ) ) (otherlv_7= ',' ( (lv_conditions_8_0= ruleCondition ) ) )* )? (otherlv_9= 'then' ( (lv_actions_10_0= ruleAction ) )* )? otherlv_11= '}' ) )
            // InternalClassroomDsl.g:995:2: (otherlv_0= 'rule' ( (lv_name_1_0= ruleEntityId ) ) otherlv_2= 'for' ( ( ruleEntityId ) ) otherlv_4= '{' (otherlv_5= 'when' ( (lv_conditions_6_0= ruleCondition ) ) (otherlv_7= ',' ( (lv_conditions_8_0= ruleCondition ) ) )* )? (otherlv_9= 'then' ( (lv_actions_10_0= ruleAction ) )* )? otherlv_11= '}' )
            {
            // InternalClassroomDsl.g:995:2: (otherlv_0= 'rule' ( (lv_name_1_0= ruleEntityId ) ) otherlv_2= 'for' ( ( ruleEntityId ) ) otherlv_4= '{' (otherlv_5= 'when' ( (lv_conditions_6_0= ruleCondition ) ) (otherlv_7= ',' ( (lv_conditions_8_0= ruleCondition ) ) )* )? (otherlv_9= 'then' ( (lv_actions_10_0= ruleAction ) )* )? otherlv_11= '}' )
            // InternalClassroomDsl.g:996:3: otherlv_0= 'rule' ( (lv_name_1_0= ruleEntityId ) ) otherlv_2= 'for' ( ( ruleEntityId ) ) otherlv_4= '{' (otherlv_5= 'when' ( (lv_conditions_6_0= ruleCondition ) ) (otherlv_7= ',' ( (lv_conditions_8_0= ruleCondition ) ) )* )? (otherlv_9= 'then' ( (lv_actions_10_0= ruleAction ) )* )? otherlv_11= '}'
            {
            otherlv_0=(Token)match(input,32,FOLLOW_9); 

            			newLeafNode(otherlv_0, grammarAccess.getAutomationRuleAccess().getRuleKeyword_0());
            		
            // InternalClassroomDsl.g:1000:3: ( (lv_name_1_0= ruleEntityId ) )
            // InternalClassroomDsl.g:1001:4: (lv_name_1_0= ruleEntityId )
            {
            // InternalClassroomDsl.g:1001:4: (lv_name_1_0= ruleEntityId )
            // InternalClassroomDsl.g:1002:5: lv_name_1_0= ruleEntityId
            {

            					newCompositeNode(grammarAccess.getAutomationRuleAccess().getNameEntityIdParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_28);
            lv_name_1_0=ruleEntityId();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getAutomationRuleRule());
            					}
            					set(
            						current,
            						"name",
            						lv_name_1_0,
            						"cmp453.group12.classroom.dsl.ClassroomDsl.EntityId");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_2=(Token)match(input,33,FOLLOW_9); 

            			newLeafNode(otherlv_2, grammarAccess.getAutomationRuleAccess().getForKeyword_2());
            		
            // InternalClassroomDsl.g:1023:3: ( ( ruleEntityId ) )
            // InternalClassroomDsl.g:1024:4: ( ruleEntityId )
            {
            // InternalClassroomDsl.g:1024:4: ( ruleEntityId )
            // InternalClassroomDsl.g:1025:5: ruleEntityId
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getAutomationRuleRule());
            					}
            				

            					newCompositeNode(grammarAccess.getAutomationRuleAccess().getClassroomClassroomCrossReference_3_0());
            				
            pushFollow(FOLLOW_4);
            ruleEntityId();

            state._fsp--;


            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_4=(Token)match(input,12,FOLLOW_29); 

            			newLeafNode(otherlv_4, grammarAccess.getAutomationRuleAccess().getLeftCurlyBracketKeyword_4());
            		
            // InternalClassroomDsl.g:1043:3: (otherlv_5= 'when' ( (lv_conditions_6_0= ruleCondition ) ) (otherlv_7= ',' ( (lv_conditions_8_0= ruleCondition ) ) )* )?
            int alt11=2;
            int LA11_0 = input.LA(1);

            if ( (LA11_0==34) ) {
                alt11=1;
            }
            switch (alt11) {
                case 1 :
                    // InternalClassroomDsl.g:1044:4: otherlv_5= 'when' ( (lv_conditions_6_0= ruleCondition ) ) (otherlv_7= ',' ( (lv_conditions_8_0= ruleCondition ) ) )*
                    {
                    otherlv_5=(Token)match(input,34,FOLLOW_30); 

                    				newLeafNode(otherlv_5, grammarAccess.getAutomationRuleAccess().getWhenKeyword_5_0());
                    			
                    // InternalClassroomDsl.g:1048:4: ( (lv_conditions_6_0= ruleCondition ) )
                    // InternalClassroomDsl.g:1049:5: (lv_conditions_6_0= ruleCondition )
                    {
                    // InternalClassroomDsl.g:1049:5: (lv_conditions_6_0= ruleCondition )
                    // InternalClassroomDsl.g:1050:6: lv_conditions_6_0= ruleCondition
                    {

                    						newCompositeNode(grammarAccess.getAutomationRuleAccess().getConditionsConditionParserRuleCall_5_1_0());
                    					
                    pushFollow(FOLLOW_31);
                    lv_conditions_6_0=ruleCondition();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getAutomationRuleRule());
                    						}
                    						add(
                    							current,
                    							"conditions",
                    							lv_conditions_6_0,
                    							"cmp453.group12.classroom.dsl.ClassroomDsl.Condition");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }

                    // InternalClassroomDsl.g:1067:4: (otherlv_7= ',' ( (lv_conditions_8_0= ruleCondition ) ) )*
                    loop10:
                    do {
                        int alt10=2;
                        int LA10_0 = input.LA(1);

                        if ( (LA10_0==35) ) {
                            alt10=1;
                        }


                        switch (alt10) {
                    	case 1 :
                    	    // InternalClassroomDsl.g:1068:5: otherlv_7= ',' ( (lv_conditions_8_0= ruleCondition ) )
                    	    {
                    	    otherlv_7=(Token)match(input,35,FOLLOW_30); 

                    	    					newLeafNode(otherlv_7, grammarAccess.getAutomationRuleAccess().getCommaKeyword_5_2_0());
                    	    				
                    	    // InternalClassroomDsl.g:1072:5: ( (lv_conditions_8_0= ruleCondition ) )
                    	    // InternalClassroomDsl.g:1073:6: (lv_conditions_8_0= ruleCondition )
                    	    {
                    	    // InternalClassroomDsl.g:1073:6: (lv_conditions_8_0= ruleCondition )
                    	    // InternalClassroomDsl.g:1074:7: lv_conditions_8_0= ruleCondition
                    	    {

                    	    							newCompositeNode(grammarAccess.getAutomationRuleAccess().getConditionsConditionParserRuleCall_5_2_1_0());
                    	    						
                    	    pushFollow(FOLLOW_31);
                    	    lv_conditions_8_0=ruleCondition();

                    	    state._fsp--;


                    	    							if (current==null) {
                    	    								current = createModelElementForParent(grammarAccess.getAutomationRuleRule());
                    	    							}
                    	    							add(
                    	    								current,
                    	    								"conditions",
                    	    								lv_conditions_8_0,
                    	    								"cmp453.group12.classroom.dsl.ClassroomDsl.Condition");
                    	    							afterParserOrEnumRuleCall();
                    	    						

                    	    }


                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop10;
                        }
                    } while (true);


                    }
                    break;

            }

            // InternalClassroomDsl.g:1093:3: (otherlv_9= 'then' ( (lv_actions_10_0= ruleAction ) )* )?
            int alt13=2;
            int LA13_0 = input.LA(1);

            if ( (LA13_0==36) ) {
                alt13=1;
            }
            switch (alt13) {
                case 1 :
                    // InternalClassroomDsl.g:1094:4: otherlv_9= 'then' ( (lv_actions_10_0= ruleAction ) )*
                    {
                    otherlv_9=(Token)match(input,36,FOLLOW_32); 

                    				newLeafNode(otherlv_9, grammarAccess.getAutomationRuleAccess().getThenKeyword_6_0());
                    			
                    // InternalClassroomDsl.g:1098:4: ( (lv_actions_10_0= ruleAction ) )*
                    loop12:
                    do {
                        int alt12=2;
                        int LA12_0 = input.LA(1);

                        if ( ((LA12_0>=69 && LA12_0<=72)) ) {
                            alt12=1;
                        }


                        switch (alt12) {
                    	case 1 :
                    	    // InternalClassroomDsl.g:1099:5: (lv_actions_10_0= ruleAction )
                    	    {
                    	    // InternalClassroomDsl.g:1099:5: (lv_actions_10_0= ruleAction )
                    	    // InternalClassroomDsl.g:1100:6: lv_actions_10_0= ruleAction
                    	    {

                    	    						newCompositeNode(grammarAccess.getAutomationRuleAccess().getActionsActionParserRuleCall_6_1_0());
                    	    					
                    	    pushFollow(FOLLOW_32);
                    	    lv_actions_10_0=ruleAction();

                    	    state._fsp--;


                    	    						if (current==null) {
                    	    							current = createModelElementForParent(grammarAccess.getAutomationRuleRule());
                    	    						}
                    	    						add(
                    	    							current,
                    	    							"actions",
                    	    							lv_actions_10_0,
                    	    							"cmp453.group12.classroom.dsl.ClassroomDsl.Action");
                    	    						afterParserOrEnumRuleCall();
                    	    					

                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop12;
                        }
                    } while (true);


                    }
                    break;

            }

            otherlv_11=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_11, grammarAccess.getAutomationRuleAccess().getRightCurlyBracketKeyword_7());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleAutomationRule"


    // $ANTLR start "entryRuleCondition"
    // InternalClassroomDsl.g:1126:1: entryRuleCondition returns [EObject current=null] : iv_ruleCondition= ruleCondition EOF ;
    public final EObject entryRuleCondition() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCondition = null;


        try {
            // InternalClassroomDsl.g:1126:50: (iv_ruleCondition= ruleCondition EOF )
            // InternalClassroomDsl.g:1127:2: iv_ruleCondition= ruleCondition EOF
            {
             newCompositeNode(grammarAccess.getConditionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCondition=ruleCondition();

            state._fsp--;

             current =iv_ruleCondition; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleCondition"


    // $ANTLR start "ruleCondition"
    // InternalClassroomDsl.g:1133:1: ruleCondition returns [EObject current=null] : this_AndCondition_0= ruleAndCondition ;
    public final EObject ruleCondition() throws RecognitionException {
        EObject current = null;

        EObject this_AndCondition_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:1139:2: (this_AndCondition_0= ruleAndCondition )
            // InternalClassroomDsl.g:1140:2: this_AndCondition_0= ruleAndCondition
            {

            		newCompositeNode(grammarAccess.getConditionAccess().getAndConditionParserRuleCall());
            	
            pushFollow(FOLLOW_2);
            this_AndCondition_0=ruleAndCondition();

            state._fsp--;


            		current = this_AndCondition_0;
            		afterParserOrEnumRuleCall();
            	

            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleCondition"


    // $ANTLR start "entryRuleAndCondition"
    // InternalClassroomDsl.g:1151:1: entryRuleAndCondition returns [EObject current=null] : iv_ruleAndCondition= ruleAndCondition EOF ;
    public final EObject entryRuleAndCondition() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleAndCondition = null;


        try {
            // InternalClassroomDsl.g:1151:53: (iv_ruleAndCondition= ruleAndCondition EOF )
            // InternalClassroomDsl.g:1152:2: iv_ruleAndCondition= ruleAndCondition EOF
            {
             newCompositeNode(grammarAccess.getAndConditionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleAndCondition=ruleAndCondition();

            state._fsp--;

             current =iv_ruleAndCondition; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleAndCondition"


    // $ANTLR start "ruleAndCondition"
    // InternalClassroomDsl.g:1158:1: ruleAndCondition returns [EObject current=null] : (this_TemporalCondition_0= ruleTemporalCondition ( () otherlv_2= 'AND' ( (lv_right_3_0= ruleTemporalCondition ) ) )* ) ;
    public final EObject ruleAndCondition() throws RecognitionException {
        EObject current = null;

        Token otherlv_2=null;
        EObject this_TemporalCondition_0 = null;

        EObject lv_right_3_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:1164:2: ( (this_TemporalCondition_0= ruleTemporalCondition ( () otherlv_2= 'AND' ( (lv_right_3_0= ruleTemporalCondition ) ) )* ) )
            // InternalClassroomDsl.g:1165:2: (this_TemporalCondition_0= ruleTemporalCondition ( () otherlv_2= 'AND' ( (lv_right_3_0= ruleTemporalCondition ) ) )* )
            {
            // InternalClassroomDsl.g:1165:2: (this_TemporalCondition_0= ruleTemporalCondition ( () otherlv_2= 'AND' ( (lv_right_3_0= ruleTemporalCondition ) ) )* )
            // InternalClassroomDsl.g:1166:3: this_TemporalCondition_0= ruleTemporalCondition ( () otherlv_2= 'AND' ( (lv_right_3_0= ruleTemporalCondition ) ) )*
            {

            			newCompositeNode(grammarAccess.getAndConditionAccess().getTemporalConditionParserRuleCall_0());
            		
            pushFollow(FOLLOW_33);
            this_TemporalCondition_0=ruleTemporalCondition();

            state._fsp--;


            			current = this_TemporalCondition_0;
            			afterParserOrEnumRuleCall();
            		
            // InternalClassroomDsl.g:1174:3: ( () otherlv_2= 'AND' ( (lv_right_3_0= ruleTemporalCondition ) ) )*
            loop14:
            do {
                int alt14=2;
                int LA14_0 = input.LA(1);

                if ( (LA14_0==37) ) {
                    alt14=1;
                }


                switch (alt14) {
            	case 1 :
            	    // InternalClassroomDsl.g:1175:4: () otherlv_2= 'AND' ( (lv_right_3_0= ruleTemporalCondition ) )
            	    {
            	    // InternalClassroomDsl.g:1175:4: ()
            	    // InternalClassroomDsl.g:1176:5: 
            	    {

            	    					current = forceCreateModelElementAndSet(
            	    						grammarAccess.getAndConditionAccess().getAndConditionLeftAction_1_0(),
            	    						current);
            	    				

            	    }

            	    otherlv_2=(Token)match(input,37,FOLLOW_30); 

            	    				newLeafNode(otherlv_2, grammarAccess.getAndConditionAccess().getANDKeyword_1_1());
            	    			
            	    // InternalClassroomDsl.g:1186:4: ( (lv_right_3_0= ruleTemporalCondition ) )
            	    // InternalClassroomDsl.g:1187:5: (lv_right_3_0= ruleTemporalCondition )
            	    {
            	    // InternalClassroomDsl.g:1187:5: (lv_right_3_0= ruleTemporalCondition )
            	    // InternalClassroomDsl.g:1188:6: lv_right_3_0= ruleTemporalCondition
            	    {

            	    						newCompositeNode(grammarAccess.getAndConditionAccess().getRightTemporalConditionParserRuleCall_1_2_0());
            	    					
            	    pushFollow(FOLLOW_33);
            	    lv_right_3_0=ruleTemporalCondition();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getAndConditionRule());
            	    						}
            	    						set(
            	    							current,
            	    							"right",
            	    							lv_right_3_0,
            	    							"cmp453.group12.classroom.dsl.ClassroomDsl.TemporalCondition");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop14;
                }
            } while (true);


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleAndCondition"


    // $ANTLR start "entryRuleTemporalCondition"
    // InternalClassroomDsl.g:1210:1: entryRuleTemporalCondition returns [EObject current=null] : iv_ruleTemporalCondition= ruleTemporalCondition EOF ;
    public final EObject entryRuleTemporalCondition() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleTemporalCondition = null;


        try {
            // InternalClassroomDsl.g:1210:58: (iv_ruleTemporalCondition= ruleTemporalCondition EOF )
            // InternalClassroomDsl.g:1211:2: iv_ruleTemporalCondition= ruleTemporalCondition EOF
            {
             newCompositeNode(grammarAccess.getTemporalConditionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleTemporalCondition=ruleTemporalCondition();

            state._fsp--;

             current =iv_ruleTemporalCondition; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleTemporalCondition"


    // $ANTLR start "ruleTemporalCondition"
    // InternalClassroomDsl.g:1217:1: ruleTemporalCondition returns [EObject current=null] : (this_PrimaryCondition_0= rulePrimaryCondition ( () otherlv_2= 'for' ( (lv_durationMinutes_3_0= ruleEInt ) ) otherlv_4= 'minutes' )? ) ;
    public final EObject ruleTemporalCondition() throws RecognitionException {
        EObject current = null;

        Token otherlv_2=null;
        Token otherlv_4=null;
        EObject this_PrimaryCondition_0 = null;

        AntlrDatatypeRuleToken lv_durationMinutes_3_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:1223:2: ( (this_PrimaryCondition_0= rulePrimaryCondition ( () otherlv_2= 'for' ( (lv_durationMinutes_3_0= ruleEInt ) ) otherlv_4= 'minutes' )? ) )
            // InternalClassroomDsl.g:1224:2: (this_PrimaryCondition_0= rulePrimaryCondition ( () otherlv_2= 'for' ( (lv_durationMinutes_3_0= ruleEInt ) ) otherlv_4= 'minutes' )? )
            {
            // InternalClassroomDsl.g:1224:2: (this_PrimaryCondition_0= rulePrimaryCondition ( () otherlv_2= 'for' ( (lv_durationMinutes_3_0= ruleEInt ) ) otherlv_4= 'minutes' )? )
            // InternalClassroomDsl.g:1225:3: this_PrimaryCondition_0= rulePrimaryCondition ( () otherlv_2= 'for' ( (lv_durationMinutes_3_0= ruleEInt ) ) otherlv_4= 'minutes' )?
            {

            			newCompositeNode(grammarAccess.getTemporalConditionAccess().getPrimaryConditionParserRuleCall_0());
            		
            pushFollow(FOLLOW_34);
            this_PrimaryCondition_0=rulePrimaryCondition();

            state._fsp--;


            			current = this_PrimaryCondition_0;
            			afterParserOrEnumRuleCall();
            		
            // InternalClassroomDsl.g:1233:3: ( () otherlv_2= 'for' ( (lv_durationMinutes_3_0= ruleEInt ) ) otherlv_4= 'minutes' )?
            int alt15=2;
            int LA15_0 = input.LA(1);

            if ( (LA15_0==33) ) {
                alt15=1;
            }
            switch (alt15) {
                case 1 :
                    // InternalClassroomDsl.g:1234:4: () otherlv_2= 'for' ( (lv_durationMinutes_3_0= ruleEInt ) ) otherlv_4= 'minutes'
                    {
                    // InternalClassroomDsl.g:1234:4: ()
                    // InternalClassroomDsl.g:1235:5: 
                    {

                    					current = forceCreateModelElementAndSet(
                    						grammarAccess.getTemporalConditionAccess().getTemporalConditionConditionAction_1_0(),
                    						current);
                    				

                    }

                    otherlv_2=(Token)match(input,33,FOLLOW_11); 

                    				newLeafNode(otherlv_2, grammarAccess.getTemporalConditionAccess().getForKeyword_1_1());
                    			
                    // InternalClassroomDsl.g:1245:4: ( (lv_durationMinutes_3_0= ruleEInt ) )
                    // InternalClassroomDsl.g:1246:5: (lv_durationMinutes_3_0= ruleEInt )
                    {
                    // InternalClassroomDsl.g:1246:5: (lv_durationMinutes_3_0= ruleEInt )
                    // InternalClassroomDsl.g:1247:6: lv_durationMinutes_3_0= ruleEInt
                    {

                    						newCompositeNode(grammarAccess.getTemporalConditionAccess().getDurationMinutesEIntParserRuleCall_1_2_0());
                    					
                    pushFollow(FOLLOW_35);
                    lv_durationMinutes_3_0=ruleEInt();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getTemporalConditionRule());
                    						}
                    						set(
                    							current,
                    							"durationMinutes",
                    							lv_durationMinutes_3_0,
                    							"cmp453.group12.classroom.dsl.ClassroomDsl.EInt");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }

                    otherlv_4=(Token)match(input,38,FOLLOW_2); 

                    				newLeafNode(otherlv_4, grammarAccess.getTemporalConditionAccess().getMinutesKeyword_1_3());
                    			

                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleTemporalCondition"


    // $ANTLR start "entryRulePrimaryCondition"
    // InternalClassroomDsl.g:1273:1: entryRulePrimaryCondition returns [EObject current=null] : iv_rulePrimaryCondition= rulePrimaryCondition EOF ;
    public final EObject entryRulePrimaryCondition() throws RecognitionException {
        EObject current = null;

        EObject iv_rulePrimaryCondition = null;


        try {
            // InternalClassroomDsl.g:1273:57: (iv_rulePrimaryCondition= rulePrimaryCondition EOF )
            // InternalClassroomDsl.g:1274:2: iv_rulePrimaryCondition= rulePrimaryCondition EOF
            {
             newCompositeNode(grammarAccess.getPrimaryConditionRule()); 
            pushFollow(FOLLOW_1);
            iv_rulePrimaryCondition=rulePrimaryCondition();

            state._fsp--;

             current =iv_rulePrimaryCondition; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRulePrimaryCondition"


    // $ANTLR start "rulePrimaryCondition"
    // InternalClassroomDsl.g:1280:1: rulePrimaryCondition returns [EObject current=null] : (this_ComparisonCondition_0= ruleComparisonCondition | (otherlv_1= '(' this_Condition_2= ruleCondition otherlv_3= ')' ) ) ;
    public final EObject rulePrimaryCondition() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        Token otherlv_3=null;
        EObject this_ComparisonCondition_0 = null;

        EObject this_Condition_2 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:1286:2: ( (this_ComparisonCondition_0= ruleComparisonCondition | (otherlv_1= '(' this_Condition_2= ruleCondition otherlv_3= ')' ) ) )
            // InternalClassroomDsl.g:1287:2: (this_ComparisonCondition_0= ruleComparisonCondition | (otherlv_1= '(' this_Condition_2= ruleCondition otherlv_3= ')' ) )
            {
            // InternalClassroomDsl.g:1287:2: (this_ComparisonCondition_0= ruleComparisonCondition | (otherlv_1= '(' this_Condition_2= ruleCondition otherlv_3= ')' ) )
            int alt16=2;
            int LA16_0 = input.LA(1);

            if ( ((LA16_0>=62 && LA16_0<=65)) ) {
                alt16=1;
            }
            else if ( (LA16_0==39) ) {
                alt16=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 16, 0, input);

                throw nvae;
            }
            switch (alt16) {
                case 1 :
                    // InternalClassroomDsl.g:1288:3: this_ComparisonCondition_0= ruleComparisonCondition
                    {

                    			newCompositeNode(grammarAccess.getPrimaryConditionAccess().getComparisonConditionParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_ComparisonCondition_0=ruleComparisonCondition();

                    state._fsp--;


                    			current = this_ComparisonCondition_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:1297:3: (otherlv_1= '(' this_Condition_2= ruleCondition otherlv_3= ')' )
                    {
                    // InternalClassroomDsl.g:1297:3: (otherlv_1= '(' this_Condition_2= ruleCondition otherlv_3= ')' )
                    // InternalClassroomDsl.g:1298:4: otherlv_1= '(' this_Condition_2= ruleCondition otherlv_3= ')'
                    {
                    otherlv_1=(Token)match(input,39,FOLLOW_30); 

                    				newLeafNode(otherlv_1, grammarAccess.getPrimaryConditionAccess().getLeftParenthesisKeyword_1_0());
                    			

                    				newCompositeNode(grammarAccess.getPrimaryConditionAccess().getConditionParserRuleCall_1_1());
                    			
                    pushFollow(FOLLOW_36);
                    this_Condition_2=ruleCondition();

                    state._fsp--;


                    				current = this_Condition_2;
                    				afterParserOrEnumRuleCall();
                    			
                    otherlv_3=(Token)match(input,40,FOLLOW_2); 

                    				newLeafNode(otherlv_3, grammarAccess.getPrimaryConditionAccess().getRightParenthesisKeyword_1_2());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "rulePrimaryCondition"


    // $ANTLR start "entryRuleComparisonCondition"
    // InternalClassroomDsl.g:1319:1: entryRuleComparisonCondition returns [EObject current=null] : iv_ruleComparisonCondition= ruleComparisonCondition EOF ;
    public final EObject entryRuleComparisonCondition() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleComparisonCondition = null;


        try {
            // InternalClassroomDsl.g:1319:60: (iv_ruleComparisonCondition= ruleComparisonCondition EOF )
            // InternalClassroomDsl.g:1320:2: iv_ruleComparisonCondition= ruleComparisonCondition EOF
            {
             newCompositeNode(grammarAccess.getComparisonConditionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleComparisonCondition=ruleComparisonCondition();

            state._fsp--;

             current =iv_ruleComparisonCondition; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleComparisonCondition"


    // $ANTLR start "ruleComparisonCondition"
    // InternalClassroomDsl.g:1326:1: ruleComparisonCondition returns [EObject current=null] : ( ( (lv_variable_0_0= ruleStateVariable ) ) ( (lv_operator_1_0= ruleComparisonOperator ) ) ( (lv_value_2_0= ruleEDouble ) ) ) ;
    public final EObject ruleComparisonCondition() throws RecognitionException {
        EObject current = null;

        Enumerator lv_variable_0_0 = null;

        Enumerator lv_operator_1_0 = null;

        AntlrDatatypeRuleToken lv_value_2_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:1332:2: ( ( ( (lv_variable_0_0= ruleStateVariable ) ) ( (lv_operator_1_0= ruleComparisonOperator ) ) ( (lv_value_2_0= ruleEDouble ) ) ) )
            // InternalClassroomDsl.g:1333:2: ( ( (lv_variable_0_0= ruleStateVariable ) ) ( (lv_operator_1_0= ruleComparisonOperator ) ) ( (lv_value_2_0= ruleEDouble ) ) )
            {
            // InternalClassroomDsl.g:1333:2: ( ( (lv_variable_0_0= ruleStateVariable ) ) ( (lv_operator_1_0= ruleComparisonOperator ) ) ( (lv_value_2_0= ruleEDouble ) ) )
            // InternalClassroomDsl.g:1334:3: ( (lv_variable_0_0= ruleStateVariable ) ) ( (lv_operator_1_0= ruleComparisonOperator ) ) ( (lv_value_2_0= ruleEDouble ) )
            {
            // InternalClassroomDsl.g:1334:3: ( (lv_variable_0_0= ruleStateVariable ) )
            // InternalClassroomDsl.g:1335:4: (lv_variable_0_0= ruleStateVariable )
            {
            // InternalClassroomDsl.g:1335:4: (lv_variable_0_0= ruleStateVariable )
            // InternalClassroomDsl.g:1336:5: lv_variable_0_0= ruleStateVariable
            {

            					newCompositeNode(grammarAccess.getComparisonConditionAccess().getVariableStateVariableEnumRuleCall_0_0());
            				
            pushFollow(FOLLOW_37);
            lv_variable_0_0=ruleStateVariable();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getComparisonConditionRule());
            					}
            					set(
            						current,
            						"variable",
            						lv_variable_0_0,
            						"cmp453.group12.classroom.dsl.ClassroomDsl.StateVariable");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalClassroomDsl.g:1353:3: ( (lv_operator_1_0= ruleComparisonOperator ) )
            // InternalClassroomDsl.g:1354:4: (lv_operator_1_0= ruleComparisonOperator )
            {
            // InternalClassroomDsl.g:1354:4: (lv_operator_1_0= ruleComparisonOperator )
            // InternalClassroomDsl.g:1355:5: lv_operator_1_0= ruleComparisonOperator
            {

            					newCompositeNode(grammarAccess.getComparisonConditionAccess().getOperatorComparisonOperatorEnumRuleCall_1_0());
            				
            pushFollow(FOLLOW_11);
            lv_operator_1_0=ruleComparisonOperator();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getComparisonConditionRule());
            					}
            					set(
            						current,
            						"operator",
            						lv_operator_1_0,
            						"cmp453.group12.classroom.dsl.ClassroomDsl.ComparisonOperator");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalClassroomDsl.g:1372:3: ( (lv_value_2_0= ruleEDouble ) )
            // InternalClassroomDsl.g:1373:4: (lv_value_2_0= ruleEDouble )
            {
            // InternalClassroomDsl.g:1373:4: (lv_value_2_0= ruleEDouble )
            // InternalClassroomDsl.g:1374:5: lv_value_2_0= ruleEDouble
            {

            					newCompositeNode(grammarAccess.getComparisonConditionAccess().getValueEDoubleParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_2);
            lv_value_2_0=ruleEDouble();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getComparisonConditionRule());
            					}
            					set(
            						current,
            						"value",
            						lv_value_2_0,
            						"cmp453.group12.classroom.dsl.ClassroomDsl.EDouble");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleComparisonCondition"


    // $ANTLR start "entryRuleAction"
    // InternalClassroomDsl.g:1395:1: entryRuleAction returns [EObject current=null] : iv_ruleAction= ruleAction EOF ;
    public final EObject entryRuleAction() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleAction = null;


        try {
            // InternalClassroomDsl.g:1395:47: (iv_ruleAction= ruleAction EOF )
            // InternalClassroomDsl.g:1396:2: iv_ruleAction= ruleAction EOF
            {
             newCompositeNode(grammarAccess.getActionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleAction=ruleAction();

            state._fsp--;

             current =iv_ruleAction; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleAction"


    // $ANTLR start "ruleAction"
    // InternalClassroomDsl.g:1402:1: ruleAction returns [EObject current=null] : ( ( (lv_type_0_0= ruleActionType ) ) (otherlv_1= 'target' ( ( ruleQualifiedId ) ) )? (otherlv_3= 'mode' ( (lv_targetMode_4_0= ruleHVACMode ) ) )? (otherlv_5= 'service' ( ( ruleQualifiedId ) ) )? (otherlv_7= 'message' ( (lv_message_8_0= ruleEString ) ) )? ) ;
    public final EObject ruleAction() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Enumerator lv_type_0_0 = null;

        Enumerator lv_targetMode_4_0 = null;

        AntlrDatatypeRuleToken lv_message_8_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:1408:2: ( ( ( (lv_type_0_0= ruleActionType ) ) (otherlv_1= 'target' ( ( ruleQualifiedId ) ) )? (otherlv_3= 'mode' ( (lv_targetMode_4_0= ruleHVACMode ) ) )? (otherlv_5= 'service' ( ( ruleQualifiedId ) ) )? (otherlv_7= 'message' ( (lv_message_8_0= ruleEString ) ) )? ) )
            // InternalClassroomDsl.g:1409:2: ( ( (lv_type_0_0= ruleActionType ) ) (otherlv_1= 'target' ( ( ruleQualifiedId ) ) )? (otherlv_3= 'mode' ( (lv_targetMode_4_0= ruleHVACMode ) ) )? (otherlv_5= 'service' ( ( ruleQualifiedId ) ) )? (otherlv_7= 'message' ( (lv_message_8_0= ruleEString ) ) )? )
            {
            // InternalClassroomDsl.g:1409:2: ( ( (lv_type_0_0= ruleActionType ) ) (otherlv_1= 'target' ( ( ruleQualifiedId ) ) )? (otherlv_3= 'mode' ( (lv_targetMode_4_0= ruleHVACMode ) ) )? (otherlv_5= 'service' ( ( ruleQualifiedId ) ) )? (otherlv_7= 'message' ( (lv_message_8_0= ruleEString ) ) )? )
            // InternalClassroomDsl.g:1410:3: ( (lv_type_0_0= ruleActionType ) ) (otherlv_1= 'target' ( ( ruleQualifiedId ) ) )? (otherlv_3= 'mode' ( (lv_targetMode_4_0= ruleHVACMode ) ) )? (otherlv_5= 'service' ( ( ruleQualifiedId ) ) )? (otherlv_7= 'message' ( (lv_message_8_0= ruleEString ) ) )?
            {
            // InternalClassroomDsl.g:1410:3: ( (lv_type_0_0= ruleActionType ) )
            // InternalClassroomDsl.g:1411:4: (lv_type_0_0= ruleActionType )
            {
            // InternalClassroomDsl.g:1411:4: (lv_type_0_0= ruleActionType )
            // InternalClassroomDsl.g:1412:5: lv_type_0_0= ruleActionType
            {

            					newCompositeNode(grammarAccess.getActionAccess().getTypeActionTypeEnumRuleCall_0_0());
            				
            pushFollow(FOLLOW_38);
            lv_type_0_0=ruleActionType();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getActionRule());
            					}
            					set(
            						current,
            						"type",
            						lv_type_0_0,
            						"cmp453.group12.classroom.dsl.ClassroomDsl.ActionType");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalClassroomDsl.g:1429:3: (otherlv_1= 'target' ( ( ruleQualifiedId ) ) )?
            int alt17=2;
            int LA17_0 = input.LA(1);

            if ( (LA17_0==41) ) {
                alt17=1;
            }
            switch (alt17) {
                case 1 :
                    // InternalClassroomDsl.g:1430:4: otherlv_1= 'target' ( ( ruleQualifiedId ) )
                    {
                    otherlv_1=(Token)match(input,41,FOLLOW_9); 

                    				newLeafNode(otherlv_1, grammarAccess.getActionAccess().getTargetKeyword_1_0());
                    			
                    // InternalClassroomDsl.g:1434:4: ( ( ruleQualifiedId ) )
                    // InternalClassroomDsl.g:1435:5: ( ruleQualifiedId )
                    {
                    // InternalClassroomDsl.g:1435:5: ( ruleQualifiedId )
                    // InternalClassroomDsl.g:1436:6: ruleQualifiedId
                    {

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getActionRule());
                    						}
                    					

                    						newCompositeNode(grammarAccess.getActionAccess().getTargetEquipmentEquipmentCrossReference_1_1_0());
                    					
                    pushFollow(FOLLOW_39);
                    ruleQualifiedId();

                    state._fsp--;


                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalClassroomDsl.g:1451:3: (otherlv_3= 'mode' ( (lv_targetMode_4_0= ruleHVACMode ) ) )?
            int alt18=2;
            int LA18_0 = input.LA(1);

            if ( (LA18_0==23) ) {
                alt18=1;
            }
            switch (alt18) {
                case 1 :
                    // InternalClassroomDsl.g:1452:4: otherlv_3= 'mode' ( (lv_targetMode_4_0= ruleHVACMode ) )
                    {
                    otherlv_3=(Token)match(input,23,FOLLOW_20); 

                    				newLeafNode(otherlv_3, grammarAccess.getActionAccess().getModeKeyword_2_0());
                    			
                    // InternalClassroomDsl.g:1456:4: ( (lv_targetMode_4_0= ruleHVACMode ) )
                    // InternalClassroomDsl.g:1457:5: (lv_targetMode_4_0= ruleHVACMode )
                    {
                    // InternalClassroomDsl.g:1457:5: (lv_targetMode_4_0= ruleHVACMode )
                    // InternalClassroomDsl.g:1458:6: lv_targetMode_4_0= ruleHVACMode
                    {

                    						newCompositeNode(grammarAccess.getActionAccess().getTargetModeHVACModeEnumRuleCall_2_1_0());
                    					
                    pushFollow(FOLLOW_40);
                    lv_targetMode_4_0=ruleHVACMode();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getActionRule());
                    						}
                    						set(
                    							current,
                    							"targetMode",
                    							lv_targetMode_4_0,
                    							"cmp453.group12.classroom.dsl.ClassroomDsl.HVACMode");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalClassroomDsl.g:1476:3: (otherlv_5= 'service' ( ( ruleQualifiedId ) ) )?
            int alt19=2;
            int LA19_0 = input.LA(1);

            if ( (LA19_0==42) ) {
                alt19=1;
            }
            switch (alt19) {
                case 1 :
                    // InternalClassroomDsl.g:1477:4: otherlv_5= 'service' ( ( ruleQualifiedId ) )
                    {
                    otherlv_5=(Token)match(input,42,FOLLOW_9); 

                    				newLeafNode(otherlv_5, grammarAccess.getActionAccess().getServiceKeyword_3_0());
                    			
                    // InternalClassroomDsl.g:1481:4: ( ( ruleQualifiedId ) )
                    // InternalClassroomDsl.g:1482:5: ( ruleQualifiedId )
                    {
                    // InternalClassroomDsl.g:1482:5: ( ruleQualifiedId )
                    // InternalClassroomDsl.g:1483:6: ruleQualifiedId
                    {

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getActionRule());
                    						}
                    					

                    						newCompositeNode(grammarAccess.getActionAccess().getTargetNotificationServiceNotificationServiceCrossReference_3_1_0());
                    					
                    pushFollow(FOLLOW_41);
                    ruleQualifiedId();

                    state._fsp--;


                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalClassroomDsl.g:1498:3: (otherlv_7= 'message' ( (lv_message_8_0= ruleEString ) ) )?
            int alt20=2;
            int LA20_0 = input.LA(1);

            if ( (LA20_0==43) ) {
                alt20=1;
            }
            switch (alt20) {
                case 1 :
                    // InternalClassroomDsl.g:1499:4: otherlv_7= 'message' ( (lv_message_8_0= ruleEString ) )
                    {
                    otherlv_7=(Token)match(input,43,FOLLOW_3); 

                    				newLeafNode(otherlv_7, grammarAccess.getActionAccess().getMessageKeyword_4_0());
                    			
                    // InternalClassroomDsl.g:1503:4: ( (lv_message_8_0= ruleEString ) )
                    // InternalClassroomDsl.g:1504:5: (lv_message_8_0= ruleEString )
                    {
                    // InternalClassroomDsl.g:1504:5: (lv_message_8_0= ruleEString )
                    // InternalClassroomDsl.g:1505:6: lv_message_8_0= ruleEString
                    {

                    						newCompositeNode(grammarAccess.getActionAccess().getMessageEStringParserRuleCall_4_1_0());
                    					
                    pushFollow(FOLLOW_2);
                    lv_message_8_0=ruleEString();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getActionRule());
                    						}
                    						set(
                    							current,
                    							"message",
                    							lv_message_8_0,
                    							"cmp453.group12.classroom.dsl.ClassroomDsl.EString");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleAction"


    // $ANTLR start "entryRuleSimulation"
    // InternalClassroomDsl.g:1527:1: entryRuleSimulation returns [EObject current=null] : iv_ruleSimulation= ruleSimulation EOF ;
    public final EObject entryRuleSimulation() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSimulation = null;


        try {
            // InternalClassroomDsl.g:1527:51: (iv_ruleSimulation= ruleSimulation EOF )
            // InternalClassroomDsl.g:1528:2: iv_ruleSimulation= ruleSimulation EOF
            {
             newCompositeNode(grammarAccess.getSimulationRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSimulation=ruleSimulation();

            state._fsp--;

             current =iv_ruleSimulation; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleSimulation"


    // $ANTLR start "ruleSimulation"
    // InternalClassroomDsl.g:1534:1: ruleSimulation returns [EObject current=null] : (otherlv_0= 'simulation' otherlv_1= 'for' ( ( ruleEntityId ) ) otherlv_3= '{' otherlv_4= 'start' ( (lv_startTime_5_0= ruleEInt ) ) otherlv_6= 'duration' ( (lv_duration_7_0= ruleEInt ) ) otherlv_8= 'interval' ( (lv_timeInterval_9_0= ruleEInt ) ) otherlv_10= '}' ) ;
    public final EObject ruleSimulation() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token otherlv_6=null;
        Token otherlv_8=null;
        Token otherlv_10=null;
        AntlrDatatypeRuleToken lv_startTime_5_0 = null;

        AntlrDatatypeRuleToken lv_duration_7_0 = null;

        AntlrDatatypeRuleToken lv_timeInterval_9_0 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:1540:2: ( (otherlv_0= 'simulation' otherlv_1= 'for' ( ( ruleEntityId ) ) otherlv_3= '{' otherlv_4= 'start' ( (lv_startTime_5_0= ruleEInt ) ) otherlv_6= 'duration' ( (lv_duration_7_0= ruleEInt ) ) otherlv_8= 'interval' ( (lv_timeInterval_9_0= ruleEInt ) ) otherlv_10= '}' ) )
            // InternalClassroomDsl.g:1541:2: (otherlv_0= 'simulation' otherlv_1= 'for' ( ( ruleEntityId ) ) otherlv_3= '{' otherlv_4= 'start' ( (lv_startTime_5_0= ruleEInt ) ) otherlv_6= 'duration' ( (lv_duration_7_0= ruleEInt ) ) otherlv_8= 'interval' ( (lv_timeInterval_9_0= ruleEInt ) ) otherlv_10= '}' )
            {
            // InternalClassroomDsl.g:1541:2: (otherlv_0= 'simulation' otherlv_1= 'for' ( ( ruleEntityId ) ) otherlv_3= '{' otherlv_4= 'start' ( (lv_startTime_5_0= ruleEInt ) ) otherlv_6= 'duration' ( (lv_duration_7_0= ruleEInt ) ) otherlv_8= 'interval' ( (lv_timeInterval_9_0= ruleEInt ) ) otherlv_10= '}' )
            // InternalClassroomDsl.g:1542:3: otherlv_0= 'simulation' otherlv_1= 'for' ( ( ruleEntityId ) ) otherlv_3= '{' otherlv_4= 'start' ( (lv_startTime_5_0= ruleEInt ) ) otherlv_6= 'duration' ( (lv_duration_7_0= ruleEInt ) ) otherlv_8= 'interval' ( (lv_timeInterval_9_0= ruleEInt ) ) otherlv_10= '}'
            {
            otherlv_0=(Token)match(input,44,FOLLOW_28); 

            			newLeafNode(otherlv_0, grammarAccess.getSimulationAccess().getSimulationKeyword_0());
            		
            otherlv_1=(Token)match(input,33,FOLLOW_9); 

            			newLeafNode(otherlv_1, grammarAccess.getSimulationAccess().getForKeyword_1());
            		
            // InternalClassroomDsl.g:1550:3: ( ( ruleEntityId ) )
            // InternalClassroomDsl.g:1551:4: ( ruleEntityId )
            {
            // InternalClassroomDsl.g:1551:4: ( ruleEntityId )
            // InternalClassroomDsl.g:1552:5: ruleEntityId
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSimulationRule());
            					}
            				

            					newCompositeNode(grammarAccess.getSimulationAccess().getClassroomClassroomCrossReference_2_0());
            				
            pushFollow(FOLLOW_4);
            ruleEntityId();

            state._fsp--;


            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_3=(Token)match(input,12,FOLLOW_42); 

            			newLeafNode(otherlv_3, grammarAccess.getSimulationAccess().getLeftCurlyBracketKeyword_3());
            		
            otherlv_4=(Token)match(input,45,FOLLOW_11); 

            			newLeafNode(otherlv_4, grammarAccess.getSimulationAccess().getStartKeyword_4());
            		
            // InternalClassroomDsl.g:1574:3: ( (lv_startTime_5_0= ruleEInt ) )
            // InternalClassroomDsl.g:1575:4: (lv_startTime_5_0= ruleEInt )
            {
            // InternalClassroomDsl.g:1575:4: (lv_startTime_5_0= ruleEInt )
            // InternalClassroomDsl.g:1576:5: lv_startTime_5_0= ruleEInt
            {

            					newCompositeNode(grammarAccess.getSimulationAccess().getStartTimeEIntParserRuleCall_5_0());
            				
            pushFollow(FOLLOW_43);
            lv_startTime_5_0=ruleEInt();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getSimulationRule());
            					}
            					set(
            						current,
            						"startTime",
            						lv_startTime_5_0,
            						"cmp453.group12.classroom.dsl.ClassroomDsl.EInt");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_6=(Token)match(input,46,FOLLOW_11); 

            			newLeafNode(otherlv_6, grammarAccess.getSimulationAccess().getDurationKeyword_6());
            		
            // InternalClassroomDsl.g:1597:3: ( (lv_duration_7_0= ruleEInt ) )
            // InternalClassroomDsl.g:1598:4: (lv_duration_7_0= ruleEInt )
            {
            // InternalClassroomDsl.g:1598:4: (lv_duration_7_0= ruleEInt )
            // InternalClassroomDsl.g:1599:5: lv_duration_7_0= ruleEInt
            {

            					newCompositeNode(grammarAccess.getSimulationAccess().getDurationEIntParserRuleCall_7_0());
            				
            pushFollow(FOLLOW_23);
            lv_duration_7_0=ruleEInt();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getSimulationRule());
            					}
            					set(
            						current,
            						"duration",
            						lv_duration_7_0,
            						"cmp453.group12.classroom.dsl.ClassroomDsl.EInt");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_8=(Token)match(input,26,FOLLOW_11); 

            			newLeafNode(otherlv_8, grammarAccess.getSimulationAccess().getIntervalKeyword_8());
            		
            // InternalClassroomDsl.g:1620:3: ( (lv_timeInterval_9_0= ruleEInt ) )
            // InternalClassroomDsl.g:1621:4: (lv_timeInterval_9_0= ruleEInt )
            {
            // InternalClassroomDsl.g:1621:4: (lv_timeInterval_9_0= ruleEInt )
            // InternalClassroomDsl.g:1622:5: lv_timeInterval_9_0= ruleEInt
            {

            					newCompositeNode(grammarAccess.getSimulationAccess().getTimeIntervalEIntParserRuleCall_9_0());
            				
            pushFollow(FOLLOW_8);
            lv_timeInterval_9_0=ruleEInt();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getSimulationRule());
            					}
            					set(
            						current,
            						"timeInterval",
            						lv_timeInterval_9_0,
            						"cmp453.group12.classroom.dsl.ClassroomDsl.EInt");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_10=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_10, grammarAccess.getSimulationAccess().getRightCurlyBracketKeyword_10());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSimulation"


    // $ANTLR start "entryRuleEntityId"
    // InternalClassroomDsl.g:1647:1: entryRuleEntityId returns [String current=null] : iv_ruleEntityId= ruleEntityId EOF ;
    public final String entryRuleEntityId() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleEntityId = null;


        try {
            // InternalClassroomDsl.g:1647:48: (iv_ruleEntityId= ruleEntityId EOF )
            // InternalClassroomDsl.g:1648:2: iv_ruleEntityId= ruleEntityId EOF
            {
             newCompositeNode(grammarAccess.getEntityIdRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEntityId=ruleEntityId();

            state._fsp--;

             current =iv_ruleEntityId.getText(); 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEntityId"


    // $ANTLR start "ruleEntityId"
    // InternalClassroomDsl.g:1654:1: ruleEntityId returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (this_ID_0= RULE_ID (kw= '-' (this_ID_2= RULE_ID | this_INT_3= RULE_INT ) )* ) ;
    public final AntlrDatatypeRuleToken ruleEntityId() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token this_ID_0=null;
        Token kw=null;
        Token this_ID_2=null;
        Token this_INT_3=null;


        	enterRule();

        try {
            // InternalClassroomDsl.g:1660:2: ( (this_ID_0= RULE_ID (kw= '-' (this_ID_2= RULE_ID | this_INT_3= RULE_INT ) )* ) )
            // InternalClassroomDsl.g:1661:2: (this_ID_0= RULE_ID (kw= '-' (this_ID_2= RULE_ID | this_INT_3= RULE_INT ) )* )
            {
            // InternalClassroomDsl.g:1661:2: (this_ID_0= RULE_ID (kw= '-' (this_ID_2= RULE_ID | this_INT_3= RULE_INT ) )* )
            // InternalClassroomDsl.g:1662:3: this_ID_0= RULE_ID (kw= '-' (this_ID_2= RULE_ID | this_INT_3= RULE_INT ) )*
            {
            this_ID_0=(Token)match(input,RULE_ID,FOLLOW_44); 

            			current.merge(this_ID_0);
            		

            			newLeafNode(this_ID_0, grammarAccess.getEntityIdAccess().getIDTerminalRuleCall_0());
            		
            // InternalClassroomDsl.g:1669:3: (kw= '-' (this_ID_2= RULE_ID | this_INT_3= RULE_INT ) )*
            loop22:
            do {
                int alt22=2;
                int LA22_0 = input.LA(1);

                if ( (LA22_0==47) ) {
                    alt22=1;
                }


                switch (alt22) {
            	case 1 :
            	    // InternalClassroomDsl.g:1670:4: kw= '-' (this_ID_2= RULE_ID | this_INT_3= RULE_INT )
            	    {
            	    kw=(Token)match(input,47,FOLLOW_45); 

            	    				current.merge(kw);
            	    				newLeafNode(kw, grammarAccess.getEntityIdAccess().getHyphenMinusKeyword_1_0());
            	    			
            	    // InternalClassroomDsl.g:1675:4: (this_ID_2= RULE_ID | this_INT_3= RULE_INT )
            	    int alt21=2;
            	    int LA21_0 = input.LA(1);

            	    if ( (LA21_0==RULE_ID) ) {
            	        alt21=1;
            	    }
            	    else if ( (LA21_0==RULE_INT) ) {
            	        alt21=2;
            	    }
            	    else {
            	        NoViableAltException nvae =
            	            new NoViableAltException("", 21, 0, input);

            	        throw nvae;
            	    }
            	    switch (alt21) {
            	        case 1 :
            	            // InternalClassroomDsl.g:1676:5: this_ID_2= RULE_ID
            	            {
            	            this_ID_2=(Token)match(input,RULE_ID,FOLLOW_44); 

            	            					current.merge(this_ID_2);
            	            				

            	            					newLeafNode(this_ID_2, grammarAccess.getEntityIdAccess().getIDTerminalRuleCall_1_1_0());
            	            				

            	            }
            	            break;
            	        case 2 :
            	            // InternalClassroomDsl.g:1684:5: this_INT_3= RULE_INT
            	            {
            	            this_INT_3=(Token)match(input,RULE_INT,FOLLOW_44); 

            	            					current.merge(this_INT_3);
            	            				

            	            					newLeafNode(this_INT_3, grammarAccess.getEntityIdAccess().getINTTerminalRuleCall_1_1_1());
            	            				

            	            }
            	            break;

            	    }


            	    }
            	    break;

            	default :
            	    break loop22;
                }
            } while (true);


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEntityId"


    // $ANTLR start "entryRuleQualifiedId"
    // InternalClassroomDsl.g:1697:1: entryRuleQualifiedId returns [String current=null] : iv_ruleQualifiedId= ruleQualifiedId EOF ;
    public final String entryRuleQualifiedId() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleQualifiedId = null;


        try {
            // InternalClassroomDsl.g:1697:51: (iv_ruleQualifiedId= ruleQualifiedId EOF )
            // InternalClassroomDsl.g:1698:2: iv_ruleQualifiedId= ruleQualifiedId EOF
            {
             newCompositeNode(grammarAccess.getQualifiedIdRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleQualifiedId=ruleQualifiedId();

            state._fsp--;

             current =iv_ruleQualifiedId.getText(); 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleQualifiedId"


    // $ANTLR start "ruleQualifiedId"
    // InternalClassroomDsl.g:1704:1: ruleQualifiedId returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (this_EntityId_0= ruleEntityId (kw= '.' this_EntityId_2= ruleEntityId )* ) ;
    public final AntlrDatatypeRuleToken ruleQualifiedId() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;
        AntlrDatatypeRuleToken this_EntityId_0 = null;

        AntlrDatatypeRuleToken this_EntityId_2 = null;



        	enterRule();

        try {
            // InternalClassroomDsl.g:1710:2: ( (this_EntityId_0= ruleEntityId (kw= '.' this_EntityId_2= ruleEntityId )* ) )
            // InternalClassroomDsl.g:1711:2: (this_EntityId_0= ruleEntityId (kw= '.' this_EntityId_2= ruleEntityId )* )
            {
            // InternalClassroomDsl.g:1711:2: (this_EntityId_0= ruleEntityId (kw= '.' this_EntityId_2= ruleEntityId )* )
            // InternalClassroomDsl.g:1712:3: this_EntityId_0= ruleEntityId (kw= '.' this_EntityId_2= ruleEntityId )*
            {

            			newCompositeNode(grammarAccess.getQualifiedIdAccess().getEntityIdParserRuleCall_0());
            		
            pushFollow(FOLLOW_46);
            this_EntityId_0=ruleEntityId();

            state._fsp--;


            			current.merge(this_EntityId_0);
            		

            			afterParserOrEnumRuleCall();
            		
            // InternalClassroomDsl.g:1722:3: (kw= '.' this_EntityId_2= ruleEntityId )*
            loop23:
            do {
                int alt23=2;
                int LA23_0 = input.LA(1);

                if ( (LA23_0==48) ) {
                    alt23=1;
                }


                switch (alt23) {
            	case 1 :
            	    // InternalClassroomDsl.g:1723:4: kw= '.' this_EntityId_2= ruleEntityId
            	    {
            	    kw=(Token)match(input,48,FOLLOW_9); 

            	    				current.merge(kw);
            	    				newLeafNode(kw, grammarAccess.getQualifiedIdAccess().getFullStopKeyword_1_0());
            	    			

            	    				newCompositeNode(grammarAccess.getQualifiedIdAccess().getEntityIdParserRuleCall_1_1());
            	    			
            	    pushFollow(FOLLOW_46);
            	    this_EntityId_2=ruleEntityId();

            	    state._fsp--;


            	    				current.merge(this_EntityId_2);
            	    			

            	    				afterParserOrEnumRuleCall();
            	    			

            	    }
            	    break;

            	default :
            	    break loop23;
                }
            } while (true);


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleQualifiedId"


    // $ANTLR start "entryRuleEString"
    // InternalClassroomDsl.g:1743:1: entryRuleEString returns [String current=null] : iv_ruleEString= ruleEString EOF ;
    public final String entryRuleEString() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleEString = null;


        try {
            // InternalClassroomDsl.g:1743:47: (iv_ruleEString= ruleEString EOF )
            // InternalClassroomDsl.g:1744:2: iv_ruleEString= ruleEString EOF
            {
             newCompositeNode(grammarAccess.getEStringRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEString=ruleEString();

            state._fsp--;

             current =iv_ruleEString.getText(); 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEString"


    // $ANTLR start "ruleEString"
    // InternalClassroomDsl.g:1750:1: ruleEString returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (this_STRING_0= RULE_STRING | this_ID_1= RULE_ID ) ;
    public final AntlrDatatypeRuleToken ruleEString() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token this_STRING_0=null;
        Token this_ID_1=null;


        	enterRule();

        try {
            // InternalClassroomDsl.g:1756:2: ( (this_STRING_0= RULE_STRING | this_ID_1= RULE_ID ) )
            // InternalClassroomDsl.g:1757:2: (this_STRING_0= RULE_STRING | this_ID_1= RULE_ID )
            {
            // InternalClassroomDsl.g:1757:2: (this_STRING_0= RULE_STRING | this_ID_1= RULE_ID )
            int alt24=2;
            int LA24_0 = input.LA(1);

            if ( (LA24_0==RULE_STRING) ) {
                alt24=1;
            }
            else if ( (LA24_0==RULE_ID) ) {
                alt24=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 24, 0, input);

                throw nvae;
            }
            switch (alt24) {
                case 1 :
                    // InternalClassroomDsl.g:1758:3: this_STRING_0= RULE_STRING
                    {
                    this_STRING_0=(Token)match(input,RULE_STRING,FOLLOW_2); 

                    			current.merge(this_STRING_0);
                    		

                    			newLeafNode(this_STRING_0, grammarAccess.getEStringAccess().getSTRINGTerminalRuleCall_0());
                    		

                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:1766:3: this_ID_1= RULE_ID
                    {
                    this_ID_1=(Token)match(input,RULE_ID,FOLLOW_2); 

                    			current.merge(this_ID_1);
                    		

                    			newLeafNode(this_ID_1, grammarAccess.getEStringAccess().getIDTerminalRuleCall_1());
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEString"


    // $ANTLR start "entryRuleEInt"
    // InternalClassroomDsl.g:1777:1: entryRuleEInt returns [String current=null] : iv_ruleEInt= ruleEInt EOF ;
    public final String entryRuleEInt() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleEInt = null;


        try {
            // InternalClassroomDsl.g:1777:44: (iv_ruleEInt= ruleEInt EOF )
            // InternalClassroomDsl.g:1778:2: iv_ruleEInt= ruleEInt EOF
            {
             newCompositeNode(grammarAccess.getEIntRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEInt=ruleEInt();

            state._fsp--;

             current =iv_ruleEInt.getText(); 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEInt"


    // $ANTLR start "ruleEInt"
    // InternalClassroomDsl.g:1784:1: ruleEInt returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : ( (kw= '-' )? this_INT_1= RULE_INT ) ;
    public final AntlrDatatypeRuleToken ruleEInt() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;
        Token this_INT_1=null;


        	enterRule();

        try {
            // InternalClassroomDsl.g:1790:2: ( ( (kw= '-' )? this_INT_1= RULE_INT ) )
            // InternalClassroomDsl.g:1791:2: ( (kw= '-' )? this_INT_1= RULE_INT )
            {
            // InternalClassroomDsl.g:1791:2: ( (kw= '-' )? this_INT_1= RULE_INT )
            // InternalClassroomDsl.g:1792:3: (kw= '-' )? this_INT_1= RULE_INT
            {
            // InternalClassroomDsl.g:1792:3: (kw= '-' )?
            int alt25=2;
            int LA25_0 = input.LA(1);

            if ( (LA25_0==47) ) {
                alt25=1;
            }
            switch (alt25) {
                case 1 :
                    // InternalClassroomDsl.g:1793:4: kw= '-'
                    {
                    kw=(Token)match(input,47,FOLLOW_47); 

                    				current.merge(kw);
                    				newLeafNode(kw, grammarAccess.getEIntAccess().getHyphenMinusKeyword_0());
                    			

                    }
                    break;

            }

            this_INT_1=(Token)match(input,RULE_INT,FOLLOW_2); 

            			current.merge(this_INT_1);
            		

            			newLeafNode(this_INT_1, grammarAccess.getEIntAccess().getINTTerminalRuleCall_1());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEInt"


    // $ANTLR start "entryRuleEDouble"
    // InternalClassroomDsl.g:1810:1: entryRuleEDouble returns [String current=null] : iv_ruleEDouble= ruleEDouble EOF ;
    public final String entryRuleEDouble() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleEDouble = null;


        try {
            // InternalClassroomDsl.g:1810:47: (iv_ruleEDouble= ruleEDouble EOF )
            // InternalClassroomDsl.g:1811:2: iv_ruleEDouble= ruleEDouble EOF
            {
             newCompositeNode(grammarAccess.getEDoubleRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEDouble=ruleEDouble();

            state._fsp--;

             current =iv_ruleEDouble.getText(); 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEDouble"


    // $ANTLR start "ruleEDouble"
    // InternalClassroomDsl.g:1817:1: ruleEDouble returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : ( (kw= '-' )? this_INT_1= RULE_INT (kw= '.' this_INT_3= RULE_INT )? ) ;
    public final AntlrDatatypeRuleToken ruleEDouble() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;
        Token this_INT_1=null;
        Token this_INT_3=null;


        	enterRule();

        try {
            // InternalClassroomDsl.g:1823:2: ( ( (kw= '-' )? this_INT_1= RULE_INT (kw= '.' this_INT_3= RULE_INT )? ) )
            // InternalClassroomDsl.g:1824:2: ( (kw= '-' )? this_INT_1= RULE_INT (kw= '.' this_INT_3= RULE_INT )? )
            {
            // InternalClassroomDsl.g:1824:2: ( (kw= '-' )? this_INT_1= RULE_INT (kw= '.' this_INT_3= RULE_INT )? )
            // InternalClassroomDsl.g:1825:3: (kw= '-' )? this_INT_1= RULE_INT (kw= '.' this_INT_3= RULE_INT )?
            {
            // InternalClassroomDsl.g:1825:3: (kw= '-' )?
            int alt26=2;
            int LA26_0 = input.LA(1);

            if ( (LA26_0==47) ) {
                alt26=1;
            }
            switch (alt26) {
                case 1 :
                    // InternalClassroomDsl.g:1826:4: kw= '-'
                    {
                    kw=(Token)match(input,47,FOLLOW_47); 

                    				current.merge(kw);
                    				newLeafNode(kw, grammarAccess.getEDoubleAccess().getHyphenMinusKeyword_0());
                    			

                    }
                    break;

            }

            this_INT_1=(Token)match(input,RULE_INT,FOLLOW_46); 

            			current.merge(this_INT_1);
            		

            			newLeafNode(this_INT_1, grammarAccess.getEDoubleAccess().getINTTerminalRuleCall_1());
            		
            // InternalClassroomDsl.g:1839:3: (kw= '.' this_INT_3= RULE_INT )?
            int alt27=2;
            int LA27_0 = input.LA(1);

            if ( (LA27_0==48) ) {
                alt27=1;
            }
            switch (alt27) {
                case 1 :
                    // InternalClassroomDsl.g:1840:4: kw= '.' this_INT_3= RULE_INT
                    {
                    kw=(Token)match(input,48,FOLLOW_47); 

                    				current.merge(kw);
                    				newLeafNode(kw, grammarAccess.getEDoubleAccess().getFullStopKeyword_2_0());
                    			
                    this_INT_3=(Token)match(input,RULE_INT,FOLLOW_2); 

                    				current.merge(this_INT_3);
                    			

                    				newLeafNode(this_INT_3, grammarAccess.getEDoubleAccess().getINTTerminalRuleCall_2_1());
                    			

                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEDouble"


    // $ANTLR start "ruleDayOfWeek"
    // InternalClassroomDsl.g:1857:1: ruleDayOfWeek returns [Enumerator current=null] : ( (enumLiteral_0= 'MONDAY' ) | (enumLiteral_1= 'TUESDAY' ) | (enumLiteral_2= 'WEDNESDAY' ) | (enumLiteral_3= 'THURSDAY' ) | (enumLiteral_4= 'FRIDAY' ) | (enumLiteral_5= 'SATURDAY' ) | (enumLiteral_6= 'SUNDAY' ) ) ;
    public final Enumerator ruleDayOfWeek() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;
        Token enumLiteral_4=null;
        Token enumLiteral_5=null;
        Token enumLiteral_6=null;


        	enterRule();

        try {
            // InternalClassroomDsl.g:1863:2: ( ( (enumLiteral_0= 'MONDAY' ) | (enumLiteral_1= 'TUESDAY' ) | (enumLiteral_2= 'WEDNESDAY' ) | (enumLiteral_3= 'THURSDAY' ) | (enumLiteral_4= 'FRIDAY' ) | (enumLiteral_5= 'SATURDAY' ) | (enumLiteral_6= 'SUNDAY' ) ) )
            // InternalClassroomDsl.g:1864:2: ( (enumLiteral_0= 'MONDAY' ) | (enumLiteral_1= 'TUESDAY' ) | (enumLiteral_2= 'WEDNESDAY' ) | (enumLiteral_3= 'THURSDAY' ) | (enumLiteral_4= 'FRIDAY' ) | (enumLiteral_5= 'SATURDAY' ) | (enumLiteral_6= 'SUNDAY' ) )
            {
            // InternalClassroomDsl.g:1864:2: ( (enumLiteral_0= 'MONDAY' ) | (enumLiteral_1= 'TUESDAY' ) | (enumLiteral_2= 'WEDNESDAY' ) | (enumLiteral_3= 'THURSDAY' ) | (enumLiteral_4= 'FRIDAY' ) | (enumLiteral_5= 'SATURDAY' ) | (enumLiteral_6= 'SUNDAY' ) )
            int alt28=7;
            switch ( input.LA(1) ) {
            case 49:
                {
                alt28=1;
                }
                break;
            case 50:
                {
                alt28=2;
                }
                break;
            case 51:
                {
                alt28=3;
                }
                break;
            case 52:
                {
                alt28=4;
                }
                break;
            case 53:
                {
                alt28=5;
                }
                break;
            case 54:
                {
                alt28=6;
                }
                break;
            case 55:
                {
                alt28=7;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 28, 0, input);

                throw nvae;
            }

            switch (alt28) {
                case 1 :
                    // InternalClassroomDsl.g:1865:3: (enumLiteral_0= 'MONDAY' )
                    {
                    // InternalClassroomDsl.g:1865:3: (enumLiteral_0= 'MONDAY' )
                    // InternalClassroomDsl.g:1866:4: enumLiteral_0= 'MONDAY'
                    {
                    enumLiteral_0=(Token)match(input,49,FOLLOW_2); 

                    				current = grammarAccess.getDayOfWeekAccess().getMONDAYEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getDayOfWeekAccess().getMONDAYEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:1873:3: (enumLiteral_1= 'TUESDAY' )
                    {
                    // InternalClassroomDsl.g:1873:3: (enumLiteral_1= 'TUESDAY' )
                    // InternalClassroomDsl.g:1874:4: enumLiteral_1= 'TUESDAY'
                    {
                    enumLiteral_1=(Token)match(input,50,FOLLOW_2); 

                    				current = grammarAccess.getDayOfWeekAccess().getTUESDAYEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getDayOfWeekAccess().getTUESDAYEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalClassroomDsl.g:1881:3: (enumLiteral_2= 'WEDNESDAY' )
                    {
                    // InternalClassroomDsl.g:1881:3: (enumLiteral_2= 'WEDNESDAY' )
                    // InternalClassroomDsl.g:1882:4: enumLiteral_2= 'WEDNESDAY'
                    {
                    enumLiteral_2=(Token)match(input,51,FOLLOW_2); 

                    				current = grammarAccess.getDayOfWeekAccess().getWEDNESDAYEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getDayOfWeekAccess().getWEDNESDAYEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;
                case 4 :
                    // InternalClassroomDsl.g:1889:3: (enumLiteral_3= 'THURSDAY' )
                    {
                    // InternalClassroomDsl.g:1889:3: (enumLiteral_3= 'THURSDAY' )
                    // InternalClassroomDsl.g:1890:4: enumLiteral_3= 'THURSDAY'
                    {
                    enumLiteral_3=(Token)match(input,52,FOLLOW_2); 

                    				current = grammarAccess.getDayOfWeekAccess().getTHURSDAYEnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_3, grammarAccess.getDayOfWeekAccess().getTHURSDAYEnumLiteralDeclaration_3());
                    			

                    }


                    }
                    break;
                case 5 :
                    // InternalClassroomDsl.g:1897:3: (enumLiteral_4= 'FRIDAY' )
                    {
                    // InternalClassroomDsl.g:1897:3: (enumLiteral_4= 'FRIDAY' )
                    // InternalClassroomDsl.g:1898:4: enumLiteral_4= 'FRIDAY'
                    {
                    enumLiteral_4=(Token)match(input,53,FOLLOW_2); 

                    				current = grammarAccess.getDayOfWeekAccess().getFRIDAYEnumLiteralDeclaration_4().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_4, grammarAccess.getDayOfWeekAccess().getFRIDAYEnumLiteralDeclaration_4());
                    			

                    }


                    }
                    break;
                case 6 :
                    // InternalClassroomDsl.g:1905:3: (enumLiteral_5= 'SATURDAY' )
                    {
                    // InternalClassroomDsl.g:1905:3: (enumLiteral_5= 'SATURDAY' )
                    // InternalClassroomDsl.g:1906:4: enumLiteral_5= 'SATURDAY'
                    {
                    enumLiteral_5=(Token)match(input,54,FOLLOW_2); 

                    				current = grammarAccess.getDayOfWeekAccess().getSATURDAYEnumLiteralDeclaration_5().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_5, grammarAccess.getDayOfWeekAccess().getSATURDAYEnumLiteralDeclaration_5());
                    			

                    }


                    }
                    break;
                case 7 :
                    // InternalClassroomDsl.g:1913:3: (enumLiteral_6= 'SUNDAY' )
                    {
                    // InternalClassroomDsl.g:1913:3: (enumLiteral_6= 'SUNDAY' )
                    // InternalClassroomDsl.g:1914:4: enumLiteral_6= 'SUNDAY'
                    {
                    enumLiteral_6=(Token)match(input,55,FOLLOW_2); 

                    				current = grammarAccess.getDayOfWeekAccess().getSUNDAYEnumLiteralDeclaration_6().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_6, grammarAccess.getDayOfWeekAccess().getSUNDAYEnumLiteralDeclaration_6());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleDayOfWeek"


    // $ANTLR start "ruleOperationalState"
    // InternalClassroomDsl.g:1924:1: ruleOperationalState returns [Enumerator current=null] : ( (enumLiteral_0= 'INACTIVE' ) | (enumLiteral_1= 'ACTIVE' ) ) ;
    public final Enumerator ruleOperationalState() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;


        	enterRule();

        try {
            // InternalClassroomDsl.g:1930:2: ( ( (enumLiteral_0= 'INACTIVE' ) | (enumLiteral_1= 'ACTIVE' ) ) )
            // InternalClassroomDsl.g:1931:2: ( (enumLiteral_0= 'INACTIVE' ) | (enumLiteral_1= 'ACTIVE' ) )
            {
            // InternalClassroomDsl.g:1931:2: ( (enumLiteral_0= 'INACTIVE' ) | (enumLiteral_1= 'ACTIVE' ) )
            int alt29=2;
            int LA29_0 = input.LA(1);

            if ( (LA29_0==56) ) {
                alt29=1;
            }
            else if ( (LA29_0==57) ) {
                alt29=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 29, 0, input);

                throw nvae;
            }
            switch (alt29) {
                case 1 :
                    // InternalClassroomDsl.g:1932:3: (enumLiteral_0= 'INACTIVE' )
                    {
                    // InternalClassroomDsl.g:1932:3: (enumLiteral_0= 'INACTIVE' )
                    // InternalClassroomDsl.g:1933:4: enumLiteral_0= 'INACTIVE'
                    {
                    enumLiteral_0=(Token)match(input,56,FOLLOW_2); 

                    				current = grammarAccess.getOperationalStateAccess().getINACTIVEEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getOperationalStateAccess().getINACTIVEEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:1940:3: (enumLiteral_1= 'ACTIVE' )
                    {
                    // InternalClassroomDsl.g:1940:3: (enumLiteral_1= 'ACTIVE' )
                    // InternalClassroomDsl.g:1941:4: enumLiteral_1= 'ACTIVE'
                    {
                    enumLiteral_1=(Token)match(input,57,FOLLOW_2); 

                    				current = grammarAccess.getOperationalStateAccess().getACTIVEEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getOperationalStateAccess().getACTIVEEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleOperationalState"


    // $ANTLR start "ruleHVACMode"
    // InternalClassroomDsl.g:1951:1: ruleHVACMode returns [Enumerator current=null] : ( (enumLiteral_0= 'OFF' ) | (enumLiteral_1= 'HEATING' ) | (enumLiteral_2= 'COOLING' ) | (enumLiteral_3= 'AUTOMATIC' ) ) ;
    public final Enumerator ruleHVACMode() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;


        	enterRule();

        try {
            // InternalClassroomDsl.g:1957:2: ( ( (enumLiteral_0= 'OFF' ) | (enumLiteral_1= 'HEATING' ) | (enumLiteral_2= 'COOLING' ) | (enumLiteral_3= 'AUTOMATIC' ) ) )
            // InternalClassroomDsl.g:1958:2: ( (enumLiteral_0= 'OFF' ) | (enumLiteral_1= 'HEATING' ) | (enumLiteral_2= 'COOLING' ) | (enumLiteral_3= 'AUTOMATIC' ) )
            {
            // InternalClassroomDsl.g:1958:2: ( (enumLiteral_0= 'OFF' ) | (enumLiteral_1= 'HEATING' ) | (enumLiteral_2= 'COOLING' ) | (enumLiteral_3= 'AUTOMATIC' ) )
            int alt30=4;
            switch ( input.LA(1) ) {
            case 58:
                {
                alt30=1;
                }
                break;
            case 59:
                {
                alt30=2;
                }
                break;
            case 60:
                {
                alt30=3;
                }
                break;
            case 61:
                {
                alt30=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 30, 0, input);

                throw nvae;
            }

            switch (alt30) {
                case 1 :
                    // InternalClassroomDsl.g:1959:3: (enumLiteral_0= 'OFF' )
                    {
                    // InternalClassroomDsl.g:1959:3: (enumLiteral_0= 'OFF' )
                    // InternalClassroomDsl.g:1960:4: enumLiteral_0= 'OFF'
                    {
                    enumLiteral_0=(Token)match(input,58,FOLLOW_2); 

                    				current = grammarAccess.getHVACModeAccess().getOFFEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getHVACModeAccess().getOFFEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:1967:3: (enumLiteral_1= 'HEATING' )
                    {
                    // InternalClassroomDsl.g:1967:3: (enumLiteral_1= 'HEATING' )
                    // InternalClassroomDsl.g:1968:4: enumLiteral_1= 'HEATING'
                    {
                    enumLiteral_1=(Token)match(input,59,FOLLOW_2); 

                    				current = grammarAccess.getHVACModeAccess().getHEATINGEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getHVACModeAccess().getHEATINGEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalClassroomDsl.g:1975:3: (enumLiteral_2= 'COOLING' )
                    {
                    // InternalClassroomDsl.g:1975:3: (enumLiteral_2= 'COOLING' )
                    // InternalClassroomDsl.g:1976:4: enumLiteral_2= 'COOLING'
                    {
                    enumLiteral_2=(Token)match(input,60,FOLLOW_2); 

                    				current = grammarAccess.getHVACModeAccess().getCOOLINGEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getHVACModeAccess().getCOOLINGEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;
                case 4 :
                    // InternalClassroomDsl.g:1983:3: (enumLiteral_3= 'AUTOMATIC' )
                    {
                    // InternalClassroomDsl.g:1983:3: (enumLiteral_3= 'AUTOMATIC' )
                    // InternalClassroomDsl.g:1984:4: enumLiteral_3= 'AUTOMATIC'
                    {
                    enumLiteral_3=(Token)match(input,61,FOLLOW_2); 

                    				current = grammarAccess.getHVACModeAccess().getAUTOMATICEnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_3, grammarAccess.getHVACModeAccess().getAUTOMATICEnumLiteralDeclaration_3());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleHVACMode"


    // $ANTLR start "ruleSensorType"
    // InternalClassroomDsl.g:1994:1: ruleSensorType returns [Enumerator current=null] : ( (enumLiteral_0= 'OCCUPANCY' ) | (enumLiteral_1= 'TEMPERATURE' ) | (enumLiteral_2= 'ILLUMINANCE' ) ) ;
    public final Enumerator ruleSensorType() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;


        	enterRule();

        try {
            // InternalClassroomDsl.g:2000:2: ( ( (enumLiteral_0= 'OCCUPANCY' ) | (enumLiteral_1= 'TEMPERATURE' ) | (enumLiteral_2= 'ILLUMINANCE' ) ) )
            // InternalClassroomDsl.g:2001:2: ( (enumLiteral_0= 'OCCUPANCY' ) | (enumLiteral_1= 'TEMPERATURE' ) | (enumLiteral_2= 'ILLUMINANCE' ) )
            {
            // InternalClassroomDsl.g:2001:2: ( (enumLiteral_0= 'OCCUPANCY' ) | (enumLiteral_1= 'TEMPERATURE' ) | (enumLiteral_2= 'ILLUMINANCE' ) )
            int alt31=3;
            switch ( input.LA(1) ) {
            case 62:
                {
                alt31=1;
                }
                break;
            case 63:
                {
                alt31=2;
                }
                break;
            case 64:
                {
                alt31=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 31, 0, input);

                throw nvae;
            }

            switch (alt31) {
                case 1 :
                    // InternalClassroomDsl.g:2002:3: (enumLiteral_0= 'OCCUPANCY' )
                    {
                    // InternalClassroomDsl.g:2002:3: (enumLiteral_0= 'OCCUPANCY' )
                    // InternalClassroomDsl.g:2003:4: enumLiteral_0= 'OCCUPANCY'
                    {
                    enumLiteral_0=(Token)match(input,62,FOLLOW_2); 

                    				current = grammarAccess.getSensorTypeAccess().getOCCUPANCYEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getSensorTypeAccess().getOCCUPANCYEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:2010:3: (enumLiteral_1= 'TEMPERATURE' )
                    {
                    // InternalClassroomDsl.g:2010:3: (enumLiteral_1= 'TEMPERATURE' )
                    // InternalClassroomDsl.g:2011:4: enumLiteral_1= 'TEMPERATURE'
                    {
                    enumLiteral_1=(Token)match(input,63,FOLLOW_2); 

                    				current = grammarAccess.getSensorTypeAccess().getTEMPERATUREEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getSensorTypeAccess().getTEMPERATUREEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalClassroomDsl.g:2018:3: (enumLiteral_2= 'ILLUMINANCE' )
                    {
                    // InternalClassroomDsl.g:2018:3: (enumLiteral_2= 'ILLUMINANCE' )
                    // InternalClassroomDsl.g:2019:4: enumLiteral_2= 'ILLUMINANCE'
                    {
                    enumLiteral_2=(Token)match(input,64,FOLLOW_2); 

                    				current = grammarAccess.getSensorTypeAccess().getILLUMINANCEEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getSensorTypeAccess().getILLUMINANCEEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSensorType"


    // $ANTLR start "ruleStateVariable"
    // InternalClassroomDsl.g:2029:1: ruleStateVariable returns [Enumerator current=null] : ( (enumLiteral_0= 'OCCUPANCY' ) | (enumLiteral_1= 'TEMPERATURE' ) | (enumLiteral_2= 'ILLUMINANCE' ) | (enumLiteral_3= 'OCCUPANCY_PERCENTAGE' ) ) ;
    public final Enumerator ruleStateVariable() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;


        	enterRule();

        try {
            // InternalClassroomDsl.g:2035:2: ( ( (enumLiteral_0= 'OCCUPANCY' ) | (enumLiteral_1= 'TEMPERATURE' ) | (enumLiteral_2= 'ILLUMINANCE' ) | (enumLiteral_3= 'OCCUPANCY_PERCENTAGE' ) ) )
            // InternalClassroomDsl.g:2036:2: ( (enumLiteral_0= 'OCCUPANCY' ) | (enumLiteral_1= 'TEMPERATURE' ) | (enumLiteral_2= 'ILLUMINANCE' ) | (enumLiteral_3= 'OCCUPANCY_PERCENTAGE' ) )
            {
            // InternalClassroomDsl.g:2036:2: ( (enumLiteral_0= 'OCCUPANCY' ) | (enumLiteral_1= 'TEMPERATURE' ) | (enumLiteral_2= 'ILLUMINANCE' ) | (enumLiteral_3= 'OCCUPANCY_PERCENTAGE' ) )
            int alt32=4;
            switch ( input.LA(1) ) {
            case 62:
                {
                alt32=1;
                }
                break;
            case 63:
                {
                alt32=2;
                }
                break;
            case 64:
                {
                alt32=3;
                }
                break;
            case 65:
                {
                alt32=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 32, 0, input);

                throw nvae;
            }

            switch (alt32) {
                case 1 :
                    // InternalClassroomDsl.g:2037:3: (enumLiteral_0= 'OCCUPANCY' )
                    {
                    // InternalClassroomDsl.g:2037:3: (enumLiteral_0= 'OCCUPANCY' )
                    // InternalClassroomDsl.g:2038:4: enumLiteral_0= 'OCCUPANCY'
                    {
                    enumLiteral_0=(Token)match(input,62,FOLLOW_2); 

                    				current = grammarAccess.getStateVariableAccess().getOCCUPANCYEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getStateVariableAccess().getOCCUPANCYEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:2045:3: (enumLiteral_1= 'TEMPERATURE' )
                    {
                    // InternalClassroomDsl.g:2045:3: (enumLiteral_1= 'TEMPERATURE' )
                    // InternalClassroomDsl.g:2046:4: enumLiteral_1= 'TEMPERATURE'
                    {
                    enumLiteral_1=(Token)match(input,63,FOLLOW_2); 

                    				current = grammarAccess.getStateVariableAccess().getTEMPERATUREEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getStateVariableAccess().getTEMPERATUREEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalClassroomDsl.g:2053:3: (enumLiteral_2= 'ILLUMINANCE' )
                    {
                    // InternalClassroomDsl.g:2053:3: (enumLiteral_2= 'ILLUMINANCE' )
                    // InternalClassroomDsl.g:2054:4: enumLiteral_2= 'ILLUMINANCE'
                    {
                    enumLiteral_2=(Token)match(input,64,FOLLOW_2); 

                    				current = grammarAccess.getStateVariableAccess().getILLUMINANCEEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getStateVariableAccess().getILLUMINANCEEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;
                case 4 :
                    // InternalClassroomDsl.g:2061:3: (enumLiteral_3= 'OCCUPANCY_PERCENTAGE' )
                    {
                    // InternalClassroomDsl.g:2061:3: (enumLiteral_3= 'OCCUPANCY_PERCENTAGE' )
                    // InternalClassroomDsl.g:2062:4: enumLiteral_3= 'OCCUPANCY_PERCENTAGE'
                    {
                    enumLiteral_3=(Token)match(input,65,FOLLOW_2); 

                    				current = grammarAccess.getStateVariableAccess().getOCCUPANCY_PERCENTAGEEnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_3, grammarAccess.getStateVariableAccess().getOCCUPANCY_PERCENTAGEEnumLiteralDeclaration_3());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleStateVariable"


    // $ANTLR start "ruleComparisonOperator"
    // InternalClassroomDsl.g:2072:1: ruleComparisonOperator returns [Enumerator current=null] : ( (enumLiteral_0= '==' ) | (enumLiteral_1= '>' ) | (enumLiteral_2= '<' ) ) ;
    public final Enumerator ruleComparisonOperator() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;


        	enterRule();

        try {
            // InternalClassroomDsl.g:2078:2: ( ( (enumLiteral_0= '==' ) | (enumLiteral_1= '>' ) | (enumLiteral_2= '<' ) ) )
            // InternalClassroomDsl.g:2079:2: ( (enumLiteral_0= '==' ) | (enumLiteral_1= '>' ) | (enumLiteral_2= '<' ) )
            {
            // InternalClassroomDsl.g:2079:2: ( (enumLiteral_0= '==' ) | (enumLiteral_1= '>' ) | (enumLiteral_2= '<' ) )
            int alt33=3;
            switch ( input.LA(1) ) {
            case 66:
                {
                alt33=1;
                }
                break;
            case 67:
                {
                alt33=2;
                }
                break;
            case 68:
                {
                alt33=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 33, 0, input);

                throw nvae;
            }

            switch (alt33) {
                case 1 :
                    // InternalClassroomDsl.g:2080:3: (enumLiteral_0= '==' )
                    {
                    // InternalClassroomDsl.g:2080:3: (enumLiteral_0= '==' )
                    // InternalClassroomDsl.g:2081:4: enumLiteral_0= '=='
                    {
                    enumLiteral_0=(Token)match(input,66,FOLLOW_2); 

                    				current = grammarAccess.getComparisonOperatorAccess().getEQUALEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getComparisonOperatorAccess().getEQUALEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:2088:3: (enumLiteral_1= '>' )
                    {
                    // InternalClassroomDsl.g:2088:3: (enumLiteral_1= '>' )
                    // InternalClassroomDsl.g:2089:4: enumLiteral_1= '>'
                    {
                    enumLiteral_1=(Token)match(input,67,FOLLOW_2); 

                    				current = grammarAccess.getComparisonOperatorAccess().getGREATER_THANEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getComparisonOperatorAccess().getGREATER_THANEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalClassroomDsl.g:2096:3: (enumLiteral_2= '<' )
                    {
                    // InternalClassroomDsl.g:2096:3: (enumLiteral_2= '<' )
                    // InternalClassroomDsl.g:2097:4: enumLiteral_2= '<'
                    {
                    enumLiteral_2=(Token)match(input,68,FOLLOW_2); 

                    				current = grammarAccess.getComparisonOperatorAccess().getLESS_THANEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getComparisonOperatorAccess().getLESS_THANEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleComparisonOperator"


    // $ANTLR start "ruleActionType"
    // InternalClassroomDsl.g:2107:1: ruleActionType returns [Enumerator current=null] : ( (enumLiteral_0= 'TURN_ON' ) | (enumLiteral_1= 'TURN_OFF' ) | (enumLiteral_2= 'SET_MODE' ) | (enumLiteral_3= 'NOTIFY' ) ) ;
    public final Enumerator ruleActionType() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;


        	enterRule();

        try {
            // InternalClassroomDsl.g:2113:2: ( ( (enumLiteral_0= 'TURN_ON' ) | (enumLiteral_1= 'TURN_OFF' ) | (enumLiteral_2= 'SET_MODE' ) | (enumLiteral_3= 'NOTIFY' ) ) )
            // InternalClassroomDsl.g:2114:2: ( (enumLiteral_0= 'TURN_ON' ) | (enumLiteral_1= 'TURN_OFF' ) | (enumLiteral_2= 'SET_MODE' ) | (enumLiteral_3= 'NOTIFY' ) )
            {
            // InternalClassroomDsl.g:2114:2: ( (enumLiteral_0= 'TURN_ON' ) | (enumLiteral_1= 'TURN_OFF' ) | (enumLiteral_2= 'SET_MODE' ) | (enumLiteral_3= 'NOTIFY' ) )
            int alt34=4;
            switch ( input.LA(1) ) {
            case 69:
                {
                alt34=1;
                }
                break;
            case 70:
                {
                alt34=2;
                }
                break;
            case 71:
                {
                alt34=3;
                }
                break;
            case 72:
                {
                alt34=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 34, 0, input);

                throw nvae;
            }

            switch (alt34) {
                case 1 :
                    // InternalClassroomDsl.g:2115:3: (enumLiteral_0= 'TURN_ON' )
                    {
                    // InternalClassroomDsl.g:2115:3: (enumLiteral_0= 'TURN_ON' )
                    // InternalClassroomDsl.g:2116:4: enumLiteral_0= 'TURN_ON'
                    {
                    enumLiteral_0=(Token)match(input,69,FOLLOW_2); 

                    				current = grammarAccess.getActionTypeAccess().getTURN_ONEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getActionTypeAccess().getTURN_ONEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalClassroomDsl.g:2123:3: (enumLiteral_1= 'TURN_OFF' )
                    {
                    // InternalClassroomDsl.g:2123:3: (enumLiteral_1= 'TURN_OFF' )
                    // InternalClassroomDsl.g:2124:4: enumLiteral_1= 'TURN_OFF'
                    {
                    enumLiteral_1=(Token)match(input,70,FOLLOW_2); 

                    				current = grammarAccess.getActionTypeAccess().getTURN_OFFEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getActionTypeAccess().getTURN_OFFEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalClassroomDsl.g:2131:3: (enumLiteral_2= 'SET_MODE' )
                    {
                    // InternalClassroomDsl.g:2131:3: (enumLiteral_2= 'SET_MODE' )
                    // InternalClassroomDsl.g:2132:4: enumLiteral_2= 'SET_MODE'
                    {
                    enumLiteral_2=(Token)match(input,71,FOLLOW_2); 

                    				current = grammarAccess.getActionTypeAccess().getSET_MODEEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getActionTypeAccess().getSET_MODEEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;
                case 4 :
                    // InternalClassroomDsl.g:2139:3: (enumLiteral_3= 'NOTIFY' )
                    {
                    // InternalClassroomDsl.g:2139:3: (enumLiteral_3= 'NOTIFY' )
                    // InternalClassroomDsl.g:2140:4: enumLiteral_3= 'NOTIFY'
                    {
                    enumLiteral_3=(Token)match(input,72,FOLLOW_2); 

                    				current = grammarAccess.getActionTypeAccess().getNOTIFYEnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_3, grammarAccess.getActionTypeAccess().getNOTIFYEnumLiteralDeclaration_3());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleActionType"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000000050L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000001000L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x0000100180016000L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000100180012000L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000100100002000L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000000002000L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000000000008000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000800000000020L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000000000020000L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000000000040000L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000000009682000L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000000009002000L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000000008002000L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000000100000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0300000000000000L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000000000800000L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x3C00000000000000L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x0000000002000000L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0xC000000000000000L,0x0000000000000001L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0000000004000000L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x0000000010000000L});
    public static final BitSet FOLLOW_25 = new BitSet(new long[]{0x00FE000000000000L});
    public static final BitSet FOLLOW_26 = new BitSet(new long[]{0x0000000020000000L});
    public static final BitSet FOLLOW_27 = new BitSet(new long[]{0x0000000040000000L});
    public static final BitSet FOLLOW_28 = new BitSet(new long[]{0x0000000200000000L});
    public static final BitSet FOLLOW_29 = new BitSet(new long[]{0x0000001400002000L});
    public static final BitSet FOLLOW_30 = new BitSet(new long[]{0xC000008000000000L,0x0000000000000003L});
    public static final BitSet FOLLOW_31 = new BitSet(new long[]{0x0000001800002000L});
    public static final BitSet FOLLOW_32 = new BitSet(new long[]{0x0000000000002000L,0x00000000000001E0L});
    public static final BitSet FOLLOW_33 = new BitSet(new long[]{0x0000002000000002L});
    public static final BitSet FOLLOW_34 = new BitSet(new long[]{0x0000000200000002L});
    public static final BitSet FOLLOW_35 = new BitSet(new long[]{0x0000004000000000L});
    public static final BitSet FOLLOW_36 = new BitSet(new long[]{0x0000010000000000L});
    public static final BitSet FOLLOW_37 = new BitSet(new long[]{0x0000000000000000L,0x000000000000001CL});
    public static final BitSet FOLLOW_38 = new BitSet(new long[]{0x00000E0000800002L});
    public static final BitSet FOLLOW_39 = new BitSet(new long[]{0x00000C0000800002L});
    public static final BitSet FOLLOW_40 = new BitSet(new long[]{0x00000C0000000002L});
    public static final BitSet FOLLOW_41 = new BitSet(new long[]{0x0000080000000002L});
    public static final BitSet FOLLOW_42 = new BitSet(new long[]{0x0000200000000000L});
    public static final BitSet FOLLOW_43 = new BitSet(new long[]{0x0000400000000000L});
    public static final BitSet FOLLOW_44 = new BitSet(new long[]{0x0000800000000002L});
    public static final BitSet FOLLOW_45 = new BitSet(new long[]{0x0000000000000030L});
    public static final BitSet FOLLOW_46 = new BitSet(new long[]{0x0001000000000002L});
    public static final BitSet FOLLOW_47 = new BitSet(new long[]{0x0000000000000020L});

}