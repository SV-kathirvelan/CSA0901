class TokenGenerator {
    private static long nextToken = 1;
    private static int registeredPatientCount = 0;

    public static synchronized long generateToken() {
        return nextToken++;
    }

    public static void patientRegistered() {
        registeredPatientCount++;
    }

    public static int getRegisteredPatientCount() {
        return registeredPatientCount;
    }
}

public class Q5Demo {
    public static void main(String[] args) {
        long first = TokenGenerator.generateToken();
        TokenGenerator.patientRegistered();
        long second = TokenGenerator.generateToken();
        TokenGenerator.patientRegistered();

        System.out.println("Tokens: " + first + ", " + second);
        System.out.println("Registered: " + TokenGenerator.getRegisteredPatientCount());
    }
}
