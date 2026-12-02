
import java.util.Scanner;

public class EmailStringOperations {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Accept email address
        System.out.print("Enter student email address: ");
        String email = sc.nextLine();

        // 1. Find length of email
        System.out.println("\n1. Length of email: " + email.length());

        // 2. Extract username
        int atPosition = email.indexOf('@');

        if (atPosition != -1) {
            String username = email.substring(0, atPosition);
            System.out.println("2. Username: " + username);

            // 3. Extract and compare domain
            String domain = email.substring(atPosition + 1);
            System.out.println("3. Domain: " + domain);

            if (domain.equals("bmsce.ac.in")) {
                System.out.println("Email belongs to BMSCE.");
            } else {
                System.out.println("Email does not belong to BMSCE.");
            }
        } else {
            System.out.println("Invalid email format: @ symbol is missing.");
        }

        // 4. Convert email to lowercase
        String lowerEmail = email.toLowerCase();
        System.out.println("4. Lowercase email: " + lowerEmail);

        // 5. Check starting prefix
        System.out.print("Enter student registration number/prefix: ");
        String prefix = sc.nextLine();

        if (email.startsWith(prefix)) {
            System.out.println("5. Email starts with the given prefix.");
        } else {
            System.out.println("5. Email does not start with the given prefix.");
        }

        // 6. Check ending domain
        if (lowerEmail.endsWith("bmsce.ac.in")) {
            System.out.println("6. Email ends with bmsce.ac.in.");
        } else {
            System.out.println("6. Email does not end with bmsce.ac.in.");
        }

        // 7. Replace domain
        String updatedEmail = lowerEmail.replace(
            "bmsce.ac.in", "cse.bmsce.ac.in"
        );
        System.out.println("7. Updated email: " + updatedEmail);

        // 8. Check whether email contains a sequence
        System.out.print("Enter character/sequence to search: ");
        String search = sc.nextLine();

        if (email.contains(search)) {
            System.out.println("8. Email contains the given sequence.");
        } else {
            System.out.println("8. Email does not contain the given sequence.");
        }

        // 9. Remove leading and trailing spaces
        String trimmedEmail = email.trim();
        System.out.println("9. Trimmed email: " + trimmedEmail);

        // 10. Compare two email addresses ignoring case
        System.out.print("Enter another email address: ");
        String email2 = sc.nextLine();

        if (email.trim().equalsIgnoreCase(email2.trim())) {
            System.out.println("10. Both email addresses are identical.");
        } else {
            System.out.println("10. Email addresses are different.");
        }

        sc.close();
    }
}
