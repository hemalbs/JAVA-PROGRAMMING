import java.util.Scanner;

class EmailOperations
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student email: ");
        String email = sc.nextLine();

        // 1. Length of email
        System.out.println("Length: " + email.length());

        // 2. Extract username
        int pos = email.indexOf('@');
        String username = email.substring(0, pos);
        System.out.println("Username: " + username);

        // 3. Extract and compare domain
        String domain = email.substring(pos + 1);
        System.out.println("Domain: " + domain);

        if(domain.equals("bmsce.ac.in"))
            System.out.println("Belongs to BMSCE");
        else
            System.out.println("Does not belong to BMSCE");

        // 4. Convert to lowercase
        System.out.println("Lowercase: " + email.toLowerCase());

        // 5. Check prefix
        System.out.print("Enter registration number: ");
        String prefix = sc.nextLine();

        if(email.startsWith(prefix))
            System.out.println("Email starts with given prefix");
        else
            System.out.println("Email does not start with given prefix");

        // 6. Check ending domain
        if(email.endsWith("bmsce.ac.in"))
            System.out.println("Valid domain ending");
        else
            System.out.println("Invalid domain ending");

        // 7. Replace domain
        String updated = email.replace("bmsce.ac.in",
                                       "cse.bmsce.ac.in");
        System.out.println("Updated email: " + updated);

        // 8. Check whether email contains a sequence
        System.out.print("Enter character or sequence to search: ");
        String search = sc.nextLine();

        if(email.contains(search))
            System.out.println("Email contains " + search);
        else
            System.out.println("Email does not contain " + search);

        // 9. Remove leading and trailing spaces
        String trimmed = email.trim();
        System.out.println("Trimmed email: " + trimmed);

        // 10. Compare two email addresses
        System.out.print("Enter another email: ");
        String email2 = sc.nextLine();

        if(email.equalsIgnoreCase(email2))
            System.out.println("Both emails are identical");
        else
            System.out.println("Both emails are different");

        System.out.println("\nHEMAL");
        System.out.println("1WN25CS091");
        sc.close();
    }
}