import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.Scanner;
import java.util.HashMap;

public static void main(String[] args) throws IOException {

    File file = new File("logins.txt");
    LoginAnalyzer la = new LoginAnalyzer();


    int logFail = 0;
    HashMap<String , Integer> users = new HashMap<>();

    try(Scanner read = new Scanner(file)) {
        while(read.hasNextLine()) {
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

}