class Book {
    int BookID;
    String Title, author;
    double price;
    static int count = 0;

    Book(int a, String b, String c, double d) {
        BookID = a;
        Title = b;
        author = c;
        price = d;
        count++;
    }

    void display() {
        System.out.println("BookID = " + BookID);
        System.out.println("Title = " + Title);
        System.out.println("Author = " + author);
        System.out.println("Price = " + price);
    }

    void search(int bid) {
        if (BookID == bid) {
            display();
        }
    }

    void search(String t) {
        if (Title.equals(t)) {
            display();
        }
    }

    Book costlier(Book f) {
        if (price > f.price)
            return this;
        else
            return f;
    }

    public static void main(String args[]) {
        Book b1 = new Book(28, "DSA", "Hemanth", 300.00);
        Book b2 = new Book(14, "Java", "Himesh", 500.00);
        Book b3 = new Book(55, "Python", "Kruthik", 1500.00);

        System.out.println("Book 1:");
        b1.display();

        System.out.println("\nBook 2:");
        b2.display();

        System.out.println("\nBook 3:");
        b3.display();

        System.out.println("\n--- Search by Title ---");
        b2.search("Java");

        System.out.println("\n--- Search by Book ID ---");
        b1.search(28);

        System.out.println("\n--- Costlier Book ---");
        Book f = b1.costlier(b3);
        f.display();

        System.out.println("\nTotal Books = " + count);

        System.out.println("\nHEMAL");
        System.out.println("1WN25CS091");
    }
}
