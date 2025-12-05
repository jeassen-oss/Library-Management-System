import java.time.Year;

public class Member {
    // Private attributes
    private String memberId;
    private String name;
    private String email;
    private String phoneNumber;
    private int registrationYear;
    private String membershipType;
    private static int totalMembers = 0;

    // Default constructor
    public Member() {
        totalMembers++;
        this.memberId = String.format("MBR%03d", totalMembers);
    }

    // Parameterized constructor
    public Member(String name, String email, String phoneNumber, int registrationYear, String membershipType) {
        this();
        setName(name);
        setEmail(email);
        setPhoneNumber(phoneNumber);
        setRegistrationYear(registrationYear);
        setMembershipType(membershipType);
    }

    // Display info method
    public void displayInfo() {
        System.out.println("========================================");
        System.out.println("[" + memberId + "] " + name);
        System.out.println("Email        : " + email);
        System.out.println("Phone        : " + phoneNumber);
        System.out.print("Membership   : " + membershipType + " ");

        // Display stars based on membership type
        if (membershipType.equals("Platinum")) {
            System.out.println("⭐⭐⭐");
        } else if (membershipType.equals("Gold")) {
            System.out.println("⭐⭐");
        } else {
            System.out.println("⭐");
        }

        System.out.println("Tahun Daftar : " + registrationYear);
        System.out.println("Durasi Member: " + getMembershipDuration() + " tahun");
        System.out.println("Batas Pinjam : " + getMaxBorrowLimit() + " buku");
        System.out.println("Diskon Denda : " + (int)(getMembershipDiscount() * 100) + "%");
    }

    // Upgrade membership method
    public void upgradeMembership(String newType) {
        if (!newType.equals("Silver") && !newType.equals("Gold") && !newType.equals("Platinum")) {
            throw new IllegalArgumentException("Error: Membership type harus Silver/Gold/Platinum");
        }

        if (membershipType.equals("Silver") && (newType.equals("Gold") || newType.equals("Platinum"))) {
            this.membershipType = newType;
        } else if (membershipType.equals("Gold") && newType.equals("Platinum")) {
            this.membershipType = newType;
        } else if (membershipType.equals(newType)) {
            System.out.println("Member sudah memiliki tipe " + newType);
        } else {
            System.out.println("Upgrade tidak valid. Urutan: Silver → Gold → Platinum");
        }
    }

    // Get max borrow limit based on membership
    public int getMaxBorrowLimit() {
        switch (membershipType) {
            case "Platinum": return 10;
            case "Gold": return 7;
            case "Silver": return 5;
            default: return 0;
        }
    }

    // Calculate membership duration
    public int getMembershipDuration() {
        return Year.now().getValue() - registrationYear;
    }

    // Get membership discount
    public double getMembershipDiscount() {
        switch (membershipType) {
            case "Platinum": return 0.50;
            case "Gold": return 0.30;
            case "Silver": return 0.10;
            default: return 0.0;
        }
    }

    // Static method to get total members
    public static int getTotalMembers() {
        return totalMembers;
    }

    // Getters
    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
    public int getRegistrationYear() { return registrationYear; }
    public String getMembershipType() { return membershipType; }

    // Setters with validation
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Error: Nama tidak boleh kosong");
        }
        this.name = name;
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@") || !email.contains(".")) {
            throw new IllegalArgumentException("Error: Email tidak valid (harus mengandung @ dan .)");
        }
        this.email = email;
    }

    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.length() < 10 || phoneNumber.length() > 13 || !phoneNumber.matches("\\d+")) {
            throw new IllegalArgumentException("Error: Phone harus 10-13 digit");
        }
        this.phoneNumber = phoneNumber;
    }

    public void setRegistrationYear(int registrationYear) {
        if (registrationYear < 2015 || registrationYear > 2025) {
            throw new IllegalArgumentException("Error: Tahun registrasi harus antara 2015-2025");
        }
        this.registrationYear = registrationYear;
    }

    public void setMembershipType(String membershipType) {
        if (!membershipType.equals("Silver") && !membershipType.equals("Gold") && !membershipType.equals("Platinum")) {
            throw new IllegalArgumentException("Error: Membership type harus Silver/Gold/Platinum");
        }
        this.membershipType = membershipType;
    }
}