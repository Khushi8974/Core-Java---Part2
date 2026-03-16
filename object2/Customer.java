 class Customer {

    //  Static Variables
    static String company_name = "ABC Company";
    static String company_location = "Delhi";
    static boolean is_company_active = true;

    // Non-Static Variables
    int customer_id = 789;
    String customer_name = "Khushi";
    int age = 21;
    char gender = 'F';
    double balance = 5000.0;

    //Static Methods

    public static void showCompanyName(String name) {
        System.out.println(name);
    }

    public static void showCompanyLocation() {
        System.out.println(company_location);
    }

    private static void showCompanyStatus() {
        System.out.println("Company Active");
    }

    private static void showManagerName() {
        System.out.println("Manager: Mr. Sharma");
    }

    static void totalCustomers(int count) {
        System.out.println(count);
    }

    static void totalCustomers() {
        System.out.println(1000);
    }

    protected static void showMinimumAge(int age) {
        System.out.println(age);
    }

    protected static void showMinimumAge() {
        System.out.println(18);
    }

    // Non-Static Methods

    public void showAccountType(String type) {
        System.out.println(type);
    }

    public void showAccountType() {
        System.out.println("Savings");
    }

    private void showCustomerName(String name) {
        System.out.println(name);
    }

    private void showCustomerName() {
        System.out.println(customer_name);
    }

    void totalBalance(double amount) {
        System.out.println(amount * 2);
    }

    void totalBalance() {
        System.out.println(20000.0);
    }

    protected void showGender(char g) {
        System.out.println(g);
    }

    protected void showGender() {
        System.out.println(gender);
    }
       // Main Method

    public static void main(String[] args) {

        Customer c = new Customer();

        System.out.println("---- Non Static By Object Reference ----");

        System.out.println(c.customer_id);
        System.out.println(c.customer_name);
        System.out.println(c.age);
        System.out.println(c.gender);
        System.out.println(c.balance);
        c.showAccountType("Current");
        c.showAccountType();
        c.showCustomerName("Khushi");
        c.showCustomerName();
        c.totalBalance(200.0);
        c.totalBalance();
        c.showGender('F');
        c.showGender();

        System.out.println("\n---- Static By Directly ----");

        System.out.println(company_name);
        System.out.println(company_location);
        System.out.println(is_company_active);
        showCompanyName("Capgemini");
        showCompanyLocation();
        showCompanyStatus();
        showManagerName();
        totalCustomers(2000);
        totalCustomers();
        showMinimumAge(20);
        showMinimumAge();

        System.out.println("\n---- Static By Class Name ----");

        System.out.println(Customer.company_name);
        System.out.println(Customer.company_location);
        System.out.println(Customer.is_company_active);
        Customer.showCompanyName("Deloitte");
        Customer.totalCustomers();
        System.out.println("\n---- Static By Object Reference ----");
        System.out.println(c.company_name);
        c.showCompanyLocation();
        c.totalCustomers();
    }
}
