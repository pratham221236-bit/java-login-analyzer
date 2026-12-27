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
        HashMap<String , ArrayList<LocalDateTime>> failureTimes = new HashMap<>();

        while(read.hasNextLine()) {

            String line = read.nextLine();

            if (line.isBlank()) {
                continue;
            }

            String[] parts = line.trim().split("\\s+");
            String text = parts[0];
            LocalDateTime time = LocalDateTime.parse(text);
            String username = parts[1];
            String result = parts[2];
            LoginAnalyzer la = new LoginAnalyzer();

            if (result.toUpperCase().equals("FAILED")) {
                LocalDateTime previous = lastFailure.get(username);
                lastFailure.put(username, time);
                failureTimes.putIfAbsent(username, new ArrayList<>());
                failureTimes.get(username).add(time);
                System.out.println(username + " failures: "+ failureTimes.get(username));

//                var times = failureTimes.get(username);
//                if (times.size()>=3){
//                    LocalDateTime oldest = times.get(times.size()-3);
//                    Duration span = Duration.between(oldest, time);
//
//                    if (span.compareTo(Duration.ofMinutes(5))<=0){
//                        System.out.println("Warning "+ username + " had 3 attempts in 5 minutes!");
//                    }
//                }

                if (la.shouldWarnWithinFiveMins(failureTimes.get(username))){
                    System.out.println("Warning "+ username + " had 3 attempts in 5 minutes!");
                }

                if (previous != null) {
                    Duration gap = Duration.between(previous , time);
                    boolean withinFiveMinutes = gap.compareTo(Duration.ofMinutes(5))<=0;
                    System.out.println(username +" failures Within 5 minutes: " + withinFiveMinutes);
                    System.out.println(username + ": " + gap.toMinutes() + " minutes since last failure");
                }

            }

        }

    }
    catch (FileNotFoundException e) {
        System.out.println("File not found");
    }
}