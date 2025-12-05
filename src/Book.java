import java.time.Year;

public class Book {
    // Private attributes
    private String bookId;
    private String title;
    private String author;
    private String category;
    private int publicationYear;
    private boolean isAvailable;
    private int totalCopies;
    private int availableCopies;
    private static int totalBooks = 0;

    // Default constructor
    public Book() {
        totalBooks++;
        this.bookId = String.format("BK%03d", totalBooks);
    }

    // Parameterized constructor
    public Book(String title, String author, String category, int publicationYear, int totalCopies) {
        this();
        setTitle(title);
        setAuthor(author);
        setCategory(category);
        setPublicationYear(publicationYear);
        setTotalCopies(totalCopies);
        this.availableCopies = totalCopies;
        this.isAvailable = totalCopies > 0;
    }

    // Display book info
    public void displayBookInfo() {
        System.out.println("========================================");
        System.out.println("[" + bookId + "] " + title);
        System.out.println("Penulis      : " + author);
        System.out.println("Kategori     : " + category);
        System.out.println("Tahun Terbit : " + publicationYear);
        System.out.println("Umur Buku    : " + getBookAge() + " tahun");
        System.out.println("Total Copy   : " + totalCopies + " eksemplar");
        System.out.print("Tersedia     : " + availableCopies + " eksemplar | Status: " + getAvailabilityStatus());

        if (isNewRelease()) {
            System.out.println(" ✓ [NEW RELEASE]");
        } else {
            System.out.println();
        }
    }

    // Borrow book method
    public boolean borrowBook() {
        if (availableCopies > 0) {
            availableCopies--;
            isAvailable = availableCopies > 0;
            return true;
        }
        return false;
    }

    // Return book method
    public void returnBook() {
        if (availableCopies < totalCopies) {
            availableCopies++;
            isAvailable = true;
        }
    }

    // Get book age
    public int getBookAge() {
        return Year.now().getValue() - publicationYear;
    }

    // Check if new release (within 2 years)
    public boolean isNewRelease() {
        return getBookAge() <= 2;
    }

    // Get availability status
    public String getAvailabilityStatus() {
        if (availableCopies > 5) {
            return "Banyak Tersedia ✓";
        } else if (availableCopies >= 1 && availableCopies <= 5) {
            return "Terbatas ⚠";
        } else {
            return "Tidak Tersedia ✗";
        }
    }

    // Static method to get total books
    public static int getTotalBooks() {
        return totalBooks;
    }

    // Getters
    public String getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getCategory() { return category; }
    public int getPublicationYear() { return publicationYear; }
    public boolean isAvailable() { return isAvailable; }
    public int getTotalCopies() { return totalCopies; }
    public int getAvailableCopies() { return availableCopies; }

    // Setters with validation
    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Error: Judul tidak boleh kosong");
        }
        this.title = title;
    }

    public void setAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Error: Penulis tidak boleh kosong");
        }
        this.author = author;
    }

    public void setCategory(String category) {
        if (!category.equals("Fiction") && !category.equals("Non-Fiction") &&
                !category.equals("Science") && !category.equals("Technology") &&
                !category.equals("History")) {
            throw new IllegalArgumentException("Error: Kategori harus Fiction/Non-Fiction/Science/Technology/History");
        }
        this.category = category;
    }

    public void setPublicationYear(int publicationYear) {
        if (publicationYear < 1900 || publicationYear > 2025) {
            throw new IllegalArgumentException("Error: Tahun terbit tidak valid (1900-2025)");
        }
        this.publicationYear = publicationYear;
    }

    public void setTotalCopies(int totalCopies) {
        if (totalCopies < 0) {
            throw new IllegalArgumentException("Error: Total copies tidak boleh negatif");
        }
        this.totalCopies = totalCopies;
    }

    public void setAvailableCopies(int availableCopies) {
        if (availableCopies < 0 || availableCopies > totalCopies) {
            throw new IllegalArgumentException("Error: Available copies tidak valid");
        }
        this.availableCopies = availableCopies;
        this.isAvailable = availableCopies > 0;
    }
}