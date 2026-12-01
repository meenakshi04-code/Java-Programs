class Book {

    String title;
    int pages;
    String author;
    int price;
    int year;

    Book (String t, int p, String a, int w, int y) {
        title = t;
        pages = p;
        author = a;
        price = w;
        year = y;
    }

    void display() {

        System.out.println("Title: " + title);
        System.out.println("Pages: " + pages);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println("Year: " + year);
    }

    public static void main(String args[]) {

        Book book1 = new Book("The Great Gatsby", 180, "F. Scott Fitzgerald", 10, 1925);
        Book book2 = new Book("To Kill a Mockingbird", 281, "Harper Lee", 15, 1960);
        Book book3 = new Book("1984", 328, "George Orwell", 12, 1949);
        Book book4 = new Book("Pride and Prejudice", 279, "Jane Austen", 8, 1813);
        Book book5 = new Book("The Catcher in the Rye", 214, "J.D. Salinger", 11, 1951);

        System.out.println("Book Details: ");
        book1.display();
        System.out.println();
        book2.display();
        System.out.println();
        book3.display();
        System.out.println();
        book4.display();
        System.out.println();
        book5.display();
    }

}

