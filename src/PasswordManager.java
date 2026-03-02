import java.io.*;
import java.security.MessageDigest;
import java.util.Scanner;
//Simulates stored passwords in secure database
public class PasswordManager {

    private static final String HASH_FILE = "password.txt";

    // Method to hash any input string
    public static String hash(String input) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] hashBytes = md.digest(input.getBytes());

        StringBuilder hexString = new StringBuilder();
        for (byte b : hashBytes) {
            hexString.append(String.format("%02x", b));
        }
        return hexString.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("1. Set password");
            System.out.println("2. Verify password");
            System.out.print("Choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume leftover newline

            if (choice == 1) {
                System.out.print("Enter new password: ");
                String password = sc.nextLine();
                String hashed = hash(password);

                try (FileWriter writer = new FileWriter(HASH_FILE)) {
                    writer.write(hashed);
                }

                System.out.println("Password saved securely (hashed)!");
            }
            else if (choice == 2) {
                File file = new File(HASH_FILE);
                if (!file.exists()) {
                    System.out.println("No password set yet! Please set a password first.");
                    return;
                }

                System.out.print("Enter password to verify: ");
                String password = sc.nextLine();
                String hashedInput = hash(password);

                String storedHash;
                try (BufferedReader reader = new BufferedReader(new FileReader(HASH_FILE))) {
                    storedHash = reader.readLine();
                }

                // Remove any extra whitespace
                if (hashedInput.equals(storedHash.trim())) {
                    System.out.println("Password is correct! ✅");
                } else {
                    System.out.println("Wrong password! ❌");
                }
            }
            else {
                System.out.println("Invalid choice.");
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        finally {
            sc.close();
        }
    }
}