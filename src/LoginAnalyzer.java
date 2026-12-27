import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class LoginAnalyzer {

    public boolean shouldWarn(int failedAttempt){
        if (failedAttempt>=3){
            return true;
        }
        return false;
    }

    public HashMap<String , Integer> countFailures(Scanner read){
        HashMap<String , Integer> users = new HashMap<>();
        while (read.hasNextLine()){
            String line = read.nextLine();
            String[] parts = line.trim().split("\\s+");


            if (parts.length == 2 && !parts[1].equals("")) {
                String username = parts[0];
                String attempt = parts[1];
                int count = users.getOrDefault(username, 0);
                if (parts[1].toLowerCase().equals("failed")) {
                    users.put(username, count + 1);
                }
            }
        }
        return users;

    }

    public boolean shouldWarnWithinFiveMins(ArrayList<LocalDateTime> times){
        if (times.size()<3){
            return false;
        }

        LocalDateTime oldest = times.get(times.size()-3);
        LocalDateTime newest = times.get(times.size()-1);
        Duration span = Duration.between(oldest, newest);

        if (span.compareTo(Duration.ofMinutes(5))<=0){
            return true;
        }
        return false;
    }


}