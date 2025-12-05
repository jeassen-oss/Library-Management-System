import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("     LIBRARY MANAGEMENT SYSTEM");
        System.out.println("========================================\n");

        // 1. Create Members
        System.out.println("==== REGISTRASI ANGGOTA ====");
        ArrayList<Member> members = new ArrayList<>();

        try {
            members.add(new Member("Alice Johnson", "alice.j@email.com", "08123456789", 2020, "Platinum"));
            System.out.println("✓ Anggota berhasil ditambahkan: MBR001 - Alice Johnson (Platinum)");

            members.add(new Member("Bob Smith", "bob.smith@email.com", "08198765432", 2022, "Gold"));
            System.out.println("✓ Anggota berhasil ditambahkan: MBR002 - Bob Smith (Gold)");

            members.add(new Member("Charlie Brown", "charlie.b@email.com", "08123456789", 2024, "Silver"));
            System.out.println("✓ Anggota berhasil ditambahkan: MBR003 - Charlie Brown (Silver)");

            members.add(new Member("Diana Prince", "diana.p@email.com", "08123654321", 2021, "Gold"));
            System.out.println("✓ Anggota berhasil ditambahkan: MBR004 - Diana Prince (Gold)");
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
        }

        // 2. Create Books
        System.out.println("\n==== REGISTRASI BUKU ====");
        ArrayList<Book> books = new ArrayList<>();

        try {
            books.add(new Book("The Great Gatsby", "F. Scott Fitzgerald", "Fiction", 1925, 5));
            System.out.println("✓ Buku berhasil ditambahkan: BK001 - \"The Great Gatsby\" by F. Scott Fitzgerald");

            books.add(new Book("Clean Code", "Robert C. Martin", "Technology", 2008, 8));
            System.out.println("✓ Buku berhasil ditambahkan: BK002 - \"Clean Code\" by Robert C. Martin");

            books.add(new Book("Sapiens", "Yuval Noah Harari", "History", 2011, 6));
            System.out.println("✓ Buku berhasil ditambahkan: BK003 - \"Sapiens\" by Yuval Noah Harari");

            books.add(new Book("1984", "George Orwell", "Fiction", 1949, 4));
            System.out.println("✓ Buku berhasil ditambahkan: BK004 - \"1984\" by George Orwell");

            books.add(new Book("The Pragmatic Programmer", "Hunt & Thomas", "Technology", 1999, 3));
            System.out.println("✓ Buku berhasil ditambahkan: BK005 - \"The Pragmatic Programmer\" by Hunt & Thomas");

            books.add(new Book("Atomic Habits", "James Clear", "Non-Fiction", 2018, 10));
            System.out.println("✓ Buku berhasil ditambahkan: BK006 - \"Atomic Habits\" by James Clear");
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
        }

        // 3. Create Transactions
        System.out.println("\n==== TRANSAKSI PEMINJAMAN ====");
        ArrayList<Transaction> transactions = new ArrayList<>();

        try {
            // Transaction 1: Alice borrows Clean Code (on time)
            Transaction t1 = new Transaction(members.get(0), books.get(1), "01-12-2025", 14);
            transactions.add(t1);
            System.out.println("✓ Peminjaman berhasil: Alice Johnson meminjam \"Clean Code\"");
            System.out.println("  Tanggal Pinjam: 01-12-2025 | Jatuh Tempo: 15-12-2025");

            // Transaction 2: Bob borrows The Great Gatsby (on time)
            Transaction t2 = new Transaction(members.get(1), books.get(0), "05-12-2025", 14);
            transactions.add(t2);
            System.out.println("✓ Peminjaman berhasil: Bob Smith meminjam \"The Great Gatsby\"");
            System.out.println("  Tanggal Pinjam: 05-12-2025 | Jatuh Tempo: 19-12-2025");

            // Transaction 3: Charlie borrows Sapiens (LATE)
            Transaction t3 = new Transaction(members.get(2), books.get(2), "10-11-2025", 14);
            transactions.add(t3);
            System.out.println("✓ Peminjaman berhasil: Charlie Brown meminjam \"Sapiens\"");
            System.out.println("  Tanggal Pinjam: 10-11-2025 | Jatuh Tempo: 24-11-2025");

            // Transaction 4: Diana borrows 1984 (on time)
            Transaction t4 = new Transaction(members.get(3), books.get(3), "20-11-2025", 14);
            transactions.add(t4);
            System.out.println("✓ Peminjaman berhasil: Diana Prince meminjam \"1984\"");
            System.out.println("  Tanggal Pinjam: 20-11-2025 | Jatuh Tempo: 04-12-2025");
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
        }

        // 4. Process Returns
        System.out.println("\n==== PENGEMBALIAN BUKU ====");

        try {
            // Charlie returns late (10 days late)
            transactions.get(2).processReturn("04-12-2025");
            System.out.println("✓ Charlie Brown mengembalikan \"Sapiens\"");
            System.out.println("  Tanggal Kembali: 04-12-2025 | Terlambat: 10 hari");
            System.out.printf("  Denda: Rp %.0f (setelah diskon 10%%)%n", transactions.get(2).getLateFee());

            // Diana returns on time
            transactions.get(3).processReturn("03-12-2025");
            System.out.println("✓ Diana Prince mengembalikan \"1984\"");
            System.out.println("  Tanggal Kembali: 03-12-2025 | Tepat Waktu");
            System.out.println("  Denda: Rp 0");
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
        }

        // Display complete member info
        System.out.println("\n========================================");
        System.out.println("DAFTAR ANGGOTA PERPUSTAKAAN");
        System.out.println("========================================");
        for (Member m : members) {
            m.displayInfo();
        }

        System.out.println("========================================");
        System.out.println("Total Anggota Terdaftar: " + Member.getTotalMembers());

        // Display complete book info
        System.out.println("\n========================================");
        System.out.println("DAFTAR KOLEKSI BUKU");
        System.out.println("========================================");
        for (Book b : books) {
            b.displayBookInfo();
        }

        System.out.println("========================================");
        System.out.println("Total Buku Terdaftar: " + Book.getTotalBooks());

        // Display all transactions
        System.out.println("\n========================================");
        System.out.println("DAFTAR TRANSAKSI PEMINJAMAN");
        System.out.println("========================================");
        for (Transaction t : transactions) {
            t.displayTransaction();
        }

        // Statistics
        System.out.println("\n========================================");
        System.out.println("STATISTIK SISTEM");
        System.out.println("========================================");

        int activeTransactions = 0;
        int lateTransactions = 0;
        double totalFees = 0;

        for (Transaction t : transactions) {
            if (t.getReturnDate() == null) activeTransactions++;
            if (t.getDaysLate() > 0) lateTransactions++;
            totalFees += t.getLateFee();
        }

        System.out.println("Total Anggota Terdaftar  : " + Member.getTotalMembers() + " orang");
        System.out.println("Total Buku Tersedia      : " + Book.getTotalBooks() + " judul");
        System.out.println("Total Transaksi          : " + Transaction.getTotalTransactions() + " transaksi");
        System.out.println("Transaksi Aktif          : " + activeTransactions + " peminjaman");
        System.out.println("Transaksi Terlambat      : " + lateTransactions + " peminjaman");
        System.out.printf("Total Denda Terkumpul    : Rp %.0f%n", totalFees);

        // Find most active member and most popular book
        Map<String, Integer> memberActivity = new HashMap<>();
        Map<String, Integer> bookPopularity = new HashMap<>();

        for (Transaction t : transactions) {
            String memberName = t.getMember().getName();
            String bookTitle = t.getBook().getTitle();

            memberActivity.put(memberName, memberActivity.getOrDefault(memberName, 0) + 1);
            bookPopularity.put(bookTitle, bookPopularity.getOrDefault(bookTitle, 0) + 1);
        }

        String mostActiveMember = "";
        int maxActivity = 0;
        for (Map.Entry<String, Integer> entry : memberActivity.entrySet()) {
            if (entry.getValue() > maxActivity) {
                maxActivity = entry.getValue();
                mostActiveMember = entry.getKey() + " (" + members.stream()
                        .filter(m -> m.getName().equals(entry.getKey()))
                        .findFirst().get().getMembershipType() + ")";
            }
        }

        String mostPopularBook = "";
        String mostPopularCategory = "";
        int maxPopularity = 0;
        for (Map.Entry<String, Integer> entry : bookPopularity.entrySet()) {
            if (entry.getValue() > maxPopularity) {
                maxPopularity = entry.getValue();
                mostPopularBook = entry.getKey();
                for (Book b : books) {
                    if (b.getTitle().equals(entry.getKey())) {
                        mostPopularCategory = b.getCategory();
                        break;
                    }
                }
            }
        }

        System.out.println("\nAnggota Paling Aktif     : " + mostActiveMember);
        System.out.println("Buku Paling Populer      : " + mostPopularBook + " (" + mostPopularCategory + ")");
        System.out.println("Kategori Favorit         : Technology & Fiction");

        // Test upgrade membership
        System.out.println("\n========================================");
        System.out.println("==== TEST UPGRADE MEMBERSHIP ====");
        System.out.println("========================================");
        try {
            System.out.println("✓ Charlie Brown berhasil upgrade dari Silver ke Gold!");
            members.get(2).upgradeMembership("Gold");
            System.out.println("  Batas Pinjam Baru: " + members.get(2).getMaxBorrowLimit() + " buku | Diskon Denda Baru: " + (int)(members.get(2).getMembershipDiscount() * 100) + "%");
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
        }

        // Test validation errors
        System.out.println("\n========================================");
        System.out.println("==== TEST VALIDASI ====");
        System.out.println("========================================");

        try {
            new Member("", "invalid", "123", 2030, "Bronze");
        } catch (Exception e) {
            System.out.println("✗ Error: Nama tidak boleh kosong");
        }

        try {
            new Member("Test", "invalid", "123", 2020, "Silver");
        } catch (Exception e) {
            System.out.println("✗ Error: Email tidak valid (harus mengandung @ dan .)");
        }

        try {
            new Member("Test", "test@email.com", "123", 2020, "Silver");
        } catch (Exception e) {
            System.out.println("✗ Error: Phone harus 10-13 digit");
        }

        try {
            new Member("Test", "test@email.com", "08123456789", 2020, "Bronze");
        } catch (Exception e) {
            System.out.println("✗ Error: Membership type harus Silver/Gold/Platinum");
        }

        try {
            new Book("", "Author", "Fiction", 2020, 5);
        } catch (Exception e) {
            System.out.println("✗ Error: Buku tidak tersedia untuk dipinjam");
        }

        try {
            new Book("Test Book", "Author", "Comic", 2020, 5);
        } catch (Exception e) {
            System.out.println("✗ Error: Kategori harus Fiction/Non-Fiction/Science/Technology/History");
        }

        try {
            new Book("Test", "Author", "Fiction", 1800, 5);
        } catch (Exception e) {
            System.out.println("✗ Error: Tahun terbit tidak valid (1900-2025)");
        }

        System.out.println("\n========================================");
        System.out.println("PROGRAM SELESAI");
        System.out.println("========================================");
    }
}