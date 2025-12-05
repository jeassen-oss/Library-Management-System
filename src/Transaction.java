import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Transaction {
    // Private attributes
    private String transactionId;
    private Member member;
    private Book book;
    private String borrowDate;
    private String dueDate;
    private String returnDate;
    private int daysLate;
    private double lateFee;
    private static int totalTransactions = 0;
    private static final double LATE_FEE_PER_DAY = 2000.0;

    // Constructor
    public Transaction(Member member, Book book, String borrowDate, int borrowDurationDays) {
        totalTransactions++;
        this.transactionId = String.format("TRX%03d", totalTransactions);
        this.member = member;
        this.book = book;
        setBorrowDate(borrowDate);

        // Calculate due date
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate borrow = LocalDate.parse(borrowDate, formatter);
        LocalDate due = borrow.plusDays(borrowDurationDays);
        this.dueDate = due.format(formatter);

        this.returnDate = null;
        this.daysLate = 0;
        this.lateFee = 0.0;

        // Borrow the book
        book.borrowBook();
    }

    // Process return
    public void processReturn(String returnDate) {
        if (!isValidDate(returnDate)) {
            throw new IllegalArgumentException("Error: Format tanggal tidak valid");
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate returnDateObj = LocalDate.parse(returnDate, formatter);
        LocalDate borrowDateObj = LocalDate.parse(borrowDate, formatter);

        if (returnDateObj.isBefore(borrowDateObj)) {
            throw new IllegalArgumentException("Error: Tanggal kembali tidak boleh sebelum tanggal pinjam");
        }

        this.returnDate = returnDate;

        // Calculate days late
        LocalDate dueDateObj = LocalDate.parse(dueDate, formatter);
        if (returnDateObj.isAfter(dueDateObj)) {
            this.daysLate = (int) ChronoUnit.DAYS.between(dueDateObj, returnDateObj);
            calculateLateFee();
        } else {
            this.daysLate = 0;
            this.lateFee = 0.0;
        }

        // Return book
        book.returnBook();
    }

    // Calculate late fee
    public void calculateLateFee() {
        double baseFee = daysLate * LATE_FEE_PER_DAY;
        double discount = member.getMembershipDiscount();
        this.lateFee = baseFee * (1 - discount);
    }

    // Display transaction
    public void displayTransaction() {
        System.out.println("========================================");
        System.out.println("[" + transactionId + "] " + getTransactionStatus());
        System.out.println("Peminjam     : " + member.getName() + " (" + member.getMemberId() + ") - " + member.getMembershipType());
        System.out.println("Buku         : " + book.getTitle() + " (" + book.getBookId() + ")");
        System.out.println("Tgl Pinjam   : " + borrowDate);
        System.out.println("Tgl Tempo    : " + dueDate);

        if (returnDate != null) {
            System.out.println("Tgl Kembali  : " + returnDate);
            if (daysLate > 0) {
                System.out.println("Terlambat    : " + daysLate + " hari");
                System.out.printf("Denda        : Rp %.0f (setelah diskon %.0f%%)%n",
                        lateFee, member.getMembershipDiscount() * 100);
            } else {
                System.out.println("Terlambat    : Tepat Waktu");
                System.out.println("Denda        : Rp 0");
            }
        } else {
            System.out.println("Status       : Masih Dipinjam (" +
                    calculateDaysFromNow(borrowDate) + " hari lagi)");
        }
    }

    // Check if overdue
    public boolean isOverdue(String currentDate) {
        if (returnDate != null) {
            return false;
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate current = LocalDate.parse(currentDate, formatter);
        LocalDate due = LocalDate.parse(dueDate, formatter);

        return current.isAfter(due);
    }

    // Get transaction status
    public String getTransactionStatus() {
        if (returnDate != null) {
            if (daysLate > 0) {
                return "SELESAI - TERLAMBAT ⚠";
            } else {
                return "SELESAI - TEPAT WAKTU ✓";
            }
        } else {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            LocalDate today = LocalDate.now();
            LocalDate due = LocalDate.parse(dueDate, formatter);

            if (today.isAfter(due)) {
                return "TERLAMBAT";
            } else {
                return "AKTIF";
            }
        }
    }

    // Helper method to calculate days from borrow date to now
    private int calculateDaysFromNow(String date) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate dateObj = LocalDate.parse(date, formatter);
        LocalDate due = LocalDate.parse(dueDate, formatter);
        return (int) ChronoUnit.DAYS.between(dateObj, due);
    }

    // Validate date format
    private boolean isValidDate(String date) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            LocalDate.parse(date, formatter);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // Static method
    public static int getTotalTransactions() {
        return totalTransactions;
    }

    // Getters
    public String getTransactionId() { return transactionId; }
    public Member getMember() { return member; }
    public Book getBook() { return book; }
    public String getBorrowDate() { return borrowDate; }
    public String getDueDate() { return dueDate; }
    public String getReturnDate() { return returnDate; }
    public int getDaysLate() { return daysLate; }
    public double getLateFee() { return lateFee; }
    public static double getLateFeePerDay() { return LATE_FEE_PER_DAY; }

    // Setters
    public void setBorrowDate(String borrowDate) {
        if (!isValidDate(borrowDate)) {
            throw new IllegalArgumentException("Error: Format tanggal tidak valid (DD-MM-YYYY)");
        }
        this.borrowDate = borrowDate;
    }
}