class InvalidOTP extends Exception {

    public InvalidOTP(String msg) {
        super(msg);
    }
}
public class Demo3 {
    public static void main(String[] args) {
        try {
            throw new InvalidOTP("Invalid OTP");
        } 
        catch (InvalidOTP e) {
            System.out.println(e.getMessage());
        }
    }
}

