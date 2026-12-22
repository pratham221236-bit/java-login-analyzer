public class LoginAnalyzer {

    public boolean shouldWarn(int failedAttempt){
        if (failedAttempt>=3){
            return true;
        }
        return false;
    }


}