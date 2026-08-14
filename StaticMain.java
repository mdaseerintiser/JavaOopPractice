class LibraryUser {
    String name;

    // Static variable shared by all users
    static int totalBooksIssued = 0;

    LibraryUser(String name) {
        this.name = name;
    }

    // Method to issue a book
    void issueBook() {
        totalBooksIssued++;
        System.out.println(name + " issued a book.");
    }

    // Display total books issued
    static void displayTotalBooks() {
        System.out.println("Total books issued: " + totalBooksIssued);
    }
}

public class StaticMain {
    public static void main(String[] args) {

        LibraryUser user1 = new LibraryUser("Rahim");
        LibraryUser user2 = new LibraryUser("Karim");

        user1.issueBook();
        user1.issueBook();
        user2.issueBook();

        LibraryUser.displayTotalBooks();
    }
}  


/*


import java.util.Scanner;

class LibraryUser {
    String name;

    // Shared by all users
    static int totalBooksIssued = 0;

    LibraryUser(String name) {
        this.name = name;
    }

    void issueBook() {
        totalBooksIssued++;
        System.out.println(name + " issued a book.");
    }

    static void displayTotalBooks() {
        System.out.println("Total books issued: " + totalBooksIssued);
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first user's name: ");
        String name1 = input.nextLine();

        System.out.print("Enter second user's name: ");
        String name2 = input.nextLine();

        System.out.print("How many books did " + name1 + " issue? ");
        int books1 = input.nextInt();

        System.out.print("How many books did " + name2 + " issue? ");
        int books2 = input.nextInt();

        LibraryUser user1 = new LibraryUser(name1);
        LibraryUser user2 = new LibraryUser(name2);

        for (int i = 0; i < books1; i++) {
            user1.issueBook();
        }

        for (int i = 0; i < books2; i++) {
            user2.issueBook();
        }

        LibraryUser.displayTotalBooks();

        input.close();
    }
}

















*/