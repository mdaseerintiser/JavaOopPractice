
import java.time.LocalDate;
import java.util.ArrayList;

// ================= BOOKS CLASS =================

class Books {
    int BookId;
    String BookName;
    String BookAuthor;
    String YearOfPub;
    float Price;
    String Status;

    Books(int id, String name, String author,
            String year, float price, String status) {

        BookId = id;
        BookName = name;
        BookAuthor = author;
        YearOfPub = year;
        Price = price;
        Status = status;
    }

    void AddNewBooks() {
        System.out.println("New Book Added: " + BookName);
    }

    void DeleteBooks() {
        System.out.println("Book Deleted: " + BookName);
    }

    void DisplayBookDetails() {
        System.out.println("Book ID: " + BookId);
        System.out.println("Book Name: " + BookName);
        System.out.println("Author: " + BookAuthor);
        System.out.println("Year: " + YearOfPub);
        System.out.println("Price: " + Price);
        System.out.println("Status: " + Status);
    }

    void InquiryBook() {
        System.out.println("Checking Book: " + BookName);
    }
}

// ================= PUBLISHER CLASS =================

class Publisher {
    int Id;
    String Name;
    String Address;
    int PhoneNo;

    Publisher(int id, String name, String address, int phone) {
        Id = id;
        Name = name;
        Address = address;
        PhoneNo = phone;
    }

    void AddPub() {
        System.out.println("Publisher Added");
    }

    void ModifyPub() {
        System.out.println("Publisher Modified");
    }

    void DeletePub() {
        System.out.println("Publisher Deleted");
    }

    void OrderStatus() {
        System.out.println("Order Status: Confirmed");
    }
}

// ================= USER CLASS =================

class User {
    int UserID;
    String UserName;
    String UserAddress;
    int PhoneNo;

    ArrayList<Books> purchasedBooks = new ArrayList<>();

    User(int id, String name, String address, int phone) {
        UserID = id;
        UserName = name;
        UserAddress = address;
        PhoneNo = phone;
    }

    void ReturnBooks(Books book) {
        book.Status = "Available";
        System.out.println(UserName + " returned " + book.BookName);
    }

    int PayFine(LocalDate date) {
        System.out.println("Fine paid on: " + date);
        return 100;
    }

    void AddNewUser() {
        System.out.println("New User Added: " + UserName);
    }

    void DeleteUser() {
        System.out.println("User Deleted: " + UserName);
    }

    void UpdateDetails(String address, int phone) {
        UserAddress = address;
        PhoneNo = phone;
        System.out.println("User Details Updated");
    }

    void BookPurchase(Books book) {
        if (book.Status.equals("Available")) {
            purchasedBooks.add(book);
            book.Status = "Sold";
            System.out.println(UserName + " purchased " + book.BookName);
        } else {
            System.out.println("Book Not Available");
        }
    }
}

// ================= LIBRARIAN CLASS =================

class Librarian {
    int Id;
    String Name;

    ArrayList<User> users = new ArrayList<>();
    ArrayList<Books> books = new ArrayList<>();

    Publisher publisher;

    Librarian(int id, String name, Publisher publisher) {
        Id = id;
        Name = name;
        this.publisher = publisher;
    }

    void SearchBook(String name) {
        for (Books b : books) {
            if (b.BookName.equalsIgnoreCase(name)) {
                b.DisplayBookDetails();
                return;
            }
        }
        System.out.println("Book Not Found");
    }

    boolean VerifyMember(int id) {
        for (User u : users) {
            if (u.UserID == id) {
                System.out.println("Member Verified");
                return true;
            }
        }
        System.out.println("Member Not Found");
        return false;
    }

    void OrderBooks(Books book) {
        books.add(book);
        publisher.OrderStatus();
        System.out.println("Book Ordered: " + book.BookName);
    }

    void SellBooks(User user, Books book) {
        if (VerifyMember(user.UserID)) {
            user.BookPurchase(book);
        }
    }
}

// ================= MAIN CLASS =================

public class library2 {
    public static void main(String[] args) {

        // Publisher Object
        Publisher p1 = new Publisher(
                1, "ABC Publications", "Dhaka", 123456);

        // Librarian Object
        Librarian l1 = new Librarian(101, "Rahim", p1);

        // User Object
        User u1 = new User(
                201, "Abid", "Sylhet", 987654);

        // Books Objects
        Books b1 = new Books(
                1, "Java Programming", "James",
                "2024", 500.0f, "Available");

        Books b2 = new Books(
                2, "C Programming", "Dennis",
                "2023", 400.0f, "Available");

        // Adding Books and User
        l1.OrderBooks(b1);
        l1.OrderBooks(b2);

        l1.users.add(u1);

        System.out.println("\n--- BOOK DETAILS ---");
        b1.DisplayBookDetails();

        System.out.println("\n--- SEARCH BOOK ---");
        l1.SearchBook("Java Programming");

        System.out.println("\n--- VERIFY MEMBER ---");
        l1.VerifyMember(201);

        System.out.println("\n--- BOOK PURCHASE ---");
        l1.SellBooks(u1, b1);

        System.out.println("\n--- RETURN BOOK ---");
        u1.ReturnBooks(b1);

        System.out.println("\n--- PAY FINE ---");
        int fine = u1.PayFine(LocalDate.now());
        System.out.println("Fine Amount: " + fine);

        System.out.println("\n--- PUBLISHER ---");
        p1.AddPub();
        p1.OrderStatus();

        System.out.println("\n--- UPDATE USER ---");
        u1.UpdateDetails("Dhaka", 111222);
    }
}
