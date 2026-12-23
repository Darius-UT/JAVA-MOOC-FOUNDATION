public class Book {
    private String name;
    private long numberOfPages;
    private String publicationYear;

    public Book(String name, long numberOfPages, String publicationYear) {
        this.name = name;
        this.numberOfPages = numberOfPages;
        this.publicationYear = publicationYear;
    }

    public String getName() {
        return this.name;
    }

    public long getNumberOfPages() {
        return this.numberOfPages;
    }

    public String getPublicationPages() {
        return this.publicationYear;
    }

    @Override
    public String toString() {
        return this.name + ", "
                + this.numberOfPages + " pages, "
                + this.publicationYear;
    }

}
