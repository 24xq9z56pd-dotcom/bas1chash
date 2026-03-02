import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Scanner;
public class Main{
    public static void main(String[] args) throws NoSuchAlgorithmException {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a password: ");
        String password = scanner.nextLine();
        System.out.println("The hashed password is: "+ hash(password));
    }
    public static String hash(String password) throws NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] Hashbytes = md.digest(password.getBytes());
        StringBuilder hexString = new StringBuilder();
        for(byte b: Hashbytes){
            hexString.append(String.format("%02x",b));
        }
        return hexString.toString();

    }
}
