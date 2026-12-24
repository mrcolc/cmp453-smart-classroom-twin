import java.nio.file.Files;
import java.nio.file.Path;

public class SmartClassroomSimulator {
	public static void run(String modelPath, String eventsPath) throws Exception {
		System.out.println("Loaded model: " + modelPath);
		System.out.println("Events file : " + eventsPath);
		System.out.println("--- GENERATED MODEL JSON ---");
		System.out.println(Files.readString(Path.of(modelPath)));
	}
}