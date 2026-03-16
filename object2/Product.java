class Product {

    // ---------------- Static Variables ----------------
    static String company_name = "Tata Electronics";
    static String company_location = "Bengaluru";
    static boolean is_company_active = true;

    // ---------------- Non-Static Variables ----------------
    int product_id = 456;
    String product_name = "Laptop";
    int quantity = 5;
    char category = 'E';   // E = Electronics
    double price = 50000.0;

    // Static Methods

    public static void showCompanyName(String name) {
        System.out.println(name);
    }

    public static void showCompanyLocation() {
        System.out.println(company_location);
    }

    private static void showCompanyStatus() {
        System.out.println("Company Active");
    }

    // Private Static Method
    private static void showManagerName() {
        System.out.println("Manager: Mr. Ratan");
    }

    static void totalProducts(int count) {
        System.out.println(count);
    }

    static void totalProducts() {
        System.out.println(5000);
    }

    protected static void showMinimumQuantity(int quantity) {
        System.out.println(quantity);
    }

    protected static void showMinimumQuantity() {
        System.out.println(1);
    }

    // Non-Static Methods

    public void showProductType(String type) {
        System.out.println(type);
    }

    public void showProductType() {
        System.out.println("Electronic Item");
    }

    private void showProductName(String name) {
        System.out.println(name);
    }

    private void showProductName() {
        System.out.println(product_name);
    }

    void totalPrice(double amount) {
        System.out.println(amount * 2);
    }

    void totalPrice() {
        System.out.println(100000.0);
    }

    protected void showCategory(char c) {
        System.out.println(c);
    }

    protected void showCategory() {
        System.out.println(category);
    }

    // Main Method

    public static void main(String[] args) {

        Product p = new Product();

        System.out.println("---- Non Static By Object Reference ----");

        System.out.println(p.product_id);
        System.out.println(p.product_name);
        System.out.println(p.quantity);
        System.out.println(p.category);
        System.out.println(p.price);
        p.showProductType("Gadget");
        p.showProductType();
        p.showProductName("Smartphone");
        p.showProductName();
        p.totalPrice(30000.0);
        p.totalPrice();
        p.showCategory('E');
        p.showCategory();

        System.out.println("\n---- Static By Directly ----");

        System.out.println(company_name);
        System.out.println(company_location);
        System.out.println(is_company_active);
        showCompanyName("Reliance Retail");
        showCompanyLocation();
        showCompanyStatus();
        showManagerName();
        totalProducts(8000);
        totalProducts();
        showMinimumQuantity(2);
        showMinimumQuantity();

        System.out.println("\n--- Static By Class Name ---");

        System.out.println(Product.company_name);
        System.out.println(Product.company_location);
        System.out.println(Product.is_company_active);
        Product.showCompanyName("Infosys");
        Product.totalProducts();
        System.out.println("\n--- Static By Object Reference ---");
        System.out.println(p.company_name);
        p.showCompanyLocation();
        p.totalProducts();
    }
}

