public class LibraryApp {

    // Base class Book
    static class Book {
        private String title;
        private String author;
        private int yearPublished;

        public Book(String title, String author, int yearPublished) {
            this.title = title;
            this.author = author;
            this.yearPublished = yearPublished;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getAuthor() {
            return author;
        }

        public void setAuthor(String author) {
            this.author = author;
        }

        public int getYearPublished() {
            return yearPublished;
        }

        public void setYearPublished(int yearPublished) {
            this.yearPublished = yearPublished;
        }

        public String getType() {
            return "General";
        }

        public String getDetails() {
            return String.format("%-20s %-20s %-10d %-10s", title, author, yearPublished, getType());
        }
    }

    // Subclass Fiction
    static class Fiction extends Book {
        private String genre;

        public Fiction(String title, String author, int yearPublished, String genre) {
            super(title, author, yearPublished);
            this.genre = genre;
        }

        public String getGenre() {
            return genre;
        }

        public void setGenre(String genre) {
            this.genre = genre;
        }

        @Override
        public String getType() {
            return "Fiction";
        }

        @Override
        public String getDetails() {
            return super.getDetails() + String.format(" %-15s", genre);
        }
    }

    // Subclass NonFiction
    static class NonFiction extends Book {
        private String subject;

        public NonFiction(String title, String author, int yearPublished, String subject) {
            super(title, author, yearPublished);
            this.subject = subject;
        }

        public String getSubject() {
            return subject;
        }

        public void setSubject(String subject) {
            this.subject = subject;
        }

        @Override
        public String getType() {
            return "NonFiction";
        }

        @Override
        public String getDetails() {
            return super.getDetails() + String.format(" %-15s", subject);
        }
    }

    public static void main(String[] args) {
        // Create an array of books
        Book[] books = new Book[5];
        books[0] = new Fiction("The Hobbit", "J.R.R. Tolkien", 1937, "Fantasy");
        books[1] = new NonFiction("A Brief History of Time", "Stephen Hawking", 1988, "Science");
        books[2] = new Fiction("1984", "George Orwell", 1949, "Dystopian");
        books[3] = new NonFiction("Sapiens", "Yuval Noah Harari", 2011, "History");
        books[4] = new Fiction("To Kill a Mockingbird", "Harper Lee", 1960, "Classic");

        // Print report header
        System.out.println("Library Book Report");
        System.out.println("---------------------------------------------------------------");
        System.out.printf("%-20s %-20s %-10s %-10s %-15s%n", "Title", "Author", "Year", "Type", "Genre/Subject");
        System.out.println("---------------------------------------------------------------");

        // Loop through books and print details
        for (Book book : books) {
            System.out.println(book.getDetails());
        }

        System.out.println("---------------------------------------------------------------");
        System.out.println("Total books: " + books.length);
    }
}

