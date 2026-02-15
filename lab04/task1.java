package lab04;

class LibraryBook {
    String name;
    int cost;

    LibraryBook() {
        name = "Unknown";
        cost = 0;
    }

    LibraryBook(String n) {
        name = n;
        cost = 500;
    }

    LibraryBook(String n, int c) {
        name = n;
        cost = c;
    }

    void show() {
        System.out.println("Book Name: " + name);
        System.out.println("Book Cost: " + cost);
        System.out.println();
    }

    public static void main(String[] args) {

        LibraryBook book1 = new LibraryBook();
        LibraryBook book2 = new LibraryBook("Data Structures in Java");
        LibraryBook book3 = new LibraryBook("Advanced Java", 1200);

        book1.show();
        book2.show();
        book3.show();
    }
}

