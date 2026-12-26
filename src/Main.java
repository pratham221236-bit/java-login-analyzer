import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.Scanner;
import java.util.HashMap;
import java.time.LocalDateTime;

public static void main(String[] args) throws IOException {

    File file = new File("logins.txt");
    LoginAnalyzer la = new LoginAnalyzer();


    int logFail = 0;
    HashMap<String , Integer> users = new HashMap<>();

    try(Scanner read = new Scanner(file)) {
        users = la.countFailures(read);

        for(var user : users.entrySet()) {
            if (la.shouldWarn(user.getValue())) {
                System.out.println("Warning: " +user.getKey() +" had "+ user.getValue() +" failed login attempts.");
            }
        }

        System.out.println(users);
    }
    catch(FileNotFoundException e) {
        System.out.println("File not found");
    }

    readTimestamp();

}

static void readTimestamp() throws FileNotFoundException{
    try (Scanner read = new Scanner(new File("timed-logins.txt"))) {
        HashMap<String , LocalDateTime> lastFailure = new HashMap<>();
        while(read.hasNextLine()) {
            String line = read.nextLine();
            String[] parts = line.trim().split("\\s+");
            String text = parts[0];
            LocalDateTime time = LocalDateTime.parse(text);
            String username = parts[1];
            String result = parts[2];
            if (result.toUpperCase().equals("FAILED")) {
                LocalDateTime previous = lastFailure.get(username);
                lastFailure.put(username, time);
                if (previous != null) {
                    Duration gap = Duration.between(previous , time);
                    System.out.println(username + ": " + gap.toMinutes() + " minutes since last failure");
                }
                System.out.println(time +" "+ username +" "+ result);
            }

        }

    }
    catch (FileNotFoundException e) {
        System.out.println("File not found");
    }
}