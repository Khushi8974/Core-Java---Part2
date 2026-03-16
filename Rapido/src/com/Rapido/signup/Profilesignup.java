package com.Rapido.signup;
public class Profilesignup {

    // ===== 5 Static Variables =====
    public static String companyName = "Rapido";
    static String companyLocation = "Bangalore";
    static boolean isCompanyActive = true;
    static int totalUsers = 1000000;
    static String founder = "Aravind Sanka";

    // ===== 5 Non-Static Variables =====
    public int profileId = 101;
    String userName = "Khushi";
    int age = 24;
    String email = "khushi@gmail.com";
    double walletBalance = 500.0;

    // ===== Static Methods =====

    public static void showCompanyName() {   // non-parameterized
        System.out.println(companyName);
    }

    public static void showCompanyName(String name) {   // parameterized
        System.out.println(name);
    }

    private static void showFounder() {   // non-parameterized
        System.out.println("Founder: " + founder);
    }

    protected static void showTotalUsers(int users) {   // parameterized
        System.out.println("Total Users: " + users);
    }

    static void showCompanyStatus() {   // default
        System.out.println(isCompanyActive);
    }

    // ===== Non-Static Methods =====

    public void showProfileId() {   // non-parameterized
        System.out.println("Profile ID: " + profileId);
    }

    public void showProfileId(int id) {   // parameterized
        System.out.println("Profile ID: " + id);
    }

    private void showUserName() {   // non-parameterized
        System.out.println("User Name: " + userName);
    }

    protected void showEmail(String mail) {   // parameterized
        System.out.println("Email: " + mail);
    }

    void showWalletBalance() {   // default
        System.out.println("Wallet Balance: " + walletBalance);
    }

    // ===== Main Method =====
    public static void main(String[] args) {

        Profilesignup p = new Profilesignup();

        System.out.println("---- Static Method Calls ----");

        // Non-parameterized
        showCompanyName();
        showFounder();
        showCompanyStatus();

        // Parameterized
        showCompanyName("Ola");
        showTotalUsers(1500000);

        System.out.println("---- Non-Static Method Calls ----");

        // Non-parameterized
        p.showProfileId();
        p.showUserName();
        p.showWalletBalance();

        // Parameterized
        p.showProfileId(202);
        p.showEmail("khushi123@gmail.com");
    }
}
