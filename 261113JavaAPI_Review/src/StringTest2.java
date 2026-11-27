public class StringTest2 {

    public static void main(String[] args) {
        String email = "zipgagoshipda99@korea.kr";
        int slicePosition = email.indexOf("@");
        String emailId = email.substring(0, slicePosition);

        System.out.println("You're id is " + emailId);
        System.out.println("You're id is " + emailId.toUpperCase());
        System.out.println("You're id is " + emailId);
    }
}
