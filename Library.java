class Library {

    static int totalBooksIssued = 0;

    void issueBook() {
        totalBooksIssued++;
    }

    public static void main(String[] args) {

        Library user1 = new Library();
        Library user2 = new Library();

        user1.issueBook(); 
        user1.issueBook(); 
        user2.issueBook(); 

        System.out.println("Total Books Issued = " + Library.totalBooksIssued);
    }
}