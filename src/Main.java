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

}