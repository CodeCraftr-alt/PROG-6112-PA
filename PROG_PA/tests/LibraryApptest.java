public class LibraryApptest {

    public static void main(String[] args) {
        runTests();
    }

    public static void runTests() {
        System.out.println("Running unit tests for LibraryApp...");

        testBookConstructorAndGetters();
        testFictionConstructorAndGetters();
        testNonFictionConstructorAndGetters();
        testBookGetDetails();
        testFictionGetDetails();
        testNonFictionGetDetails();

        System.out.println("All tests completed.");
    }

    public static void testBookConstructorAndGetters() {
        LibraryApp.Book book = new LibraryApp.Book("Test Title", "Test Author", 2020);
        assert book.getTitle().equals("Test Title") : "testBookConstructorAndGetters failed on title";
        assert book.getAuthor().equals("Test Author") : "testBookConstructorAndGetters failed on author";
        assert book.getYearPublished() == 2020 : "testBookConstructorAndGetters failed on year";
        assert book.getType().equals("General") : "testBookConstructorAndGetters failed on type";
        System.out.println("testBookConstructorAndGetters passed");
    }

    public static void testFictionConstructorAndGetters() {
        LibraryApp.Fiction fiction = new LibraryApp.Fiction("Fiction Title", "Fiction Author", 2015, "Mystery");
        assert fiction.getTitle().equals("Fiction Title") : "testFictionConstructorAndGetters failed on title";
        assert fiction.getAuthor().equals("Fiction Author") : "testFictionConstructorAndGetters failed on author";
        assert fiction.getYearPublished() == 2015 : "testFictionConstructorAndGetters failed on year";
        assert fiction.getGenre().equals("Mystery") : "testFictionConstructorAndGetters failed on genre";
        assert fiction.getType().equals("Fiction") : "testFictionConstructorAndGetters failed on type";
        System.out.println("testFictionConstructorAndGetters passed");
    }

    public static void testNonFictionConstructorAndGetters() {
        LibraryApp.NonFiction nonFiction = new LibraryApp.NonFiction("NonFiction Title", "NonFiction Author", 2010, "Biography");
        assert nonFiction.getTitle().equals("NonFiction Title") : "testNonFictionConstructorAndGetters failed on title";
        assert nonFiction.getAuthor().equals("NonFiction Author") : "testNonFictionConstructorAndGetters failed on author";
        assert nonFiction.getYearPublished() == 2010 : "testNonFictionConstructorAndGetters failed on year";
        assert nonFiction.getSubject().equals("Biography") : "testNonFictionConstructorAndGetters failed on subject";
        assert nonFiction.getType().equals("NonFiction") : "testNonFictionConstructorAndGetters failed on type";
        System.out.println("testNonFictionConstructorAndGetters passed");
    }

    public static void testBookGetDetails() {
        LibraryApp.Book book = new LibraryApp.Book("Title", "Author", 2000);
        String expected = String.format("%-20s %-20s %-10d %-10s", "Title", "Author", 2000, "General");
        assert book.getDetails().equals(expected) : "testBookGetDetails failed";
        System.out.println("testBookGetDetails passed");
    }

    public static void testFictionGetDetails() {
        LibraryApp.Fiction fiction = new LibraryApp.Fiction("Title", "Author", 2000, "Genre");
        String expected = String.format("%-20s %-20s %-10d %-10s %-15s", "Title", "Author", 2000, "Fiction", "Genre");
        assert fiction.getDetails().equals(expected) : "testFictionGetDetails failed";
        System.out.println("testFictionGetDetails passed");
    }

    public static void testNonFictionGetDetails() {
        LibraryApp.NonFiction nonFiction = new LibraryApp.NonFiction("Title", "Author", 2000, "Subject");
        String expected = String.format("%-20s %-20s %-10d %-10s %-15s", "Title", "Author", 2000, "NonFiction", "Subject");
        assert nonFiction.getDetails().equals(expected) : "testNonFictionGetDetails failed";
        System.out.println("testNonFictionGetDetails passed");
    }
}
