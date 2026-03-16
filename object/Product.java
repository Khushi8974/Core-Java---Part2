class Product {
        static String product_name = "Mobile";
        static long product_id = 5566347894l;
        static int model_number = 43578;
        static char charger_type = 'C';
        static float screen_size = 6.5f;
        double product_weight_in_gram = 195.65;
        boolean is_touch_screen = true;
        String company = "Samsung";
        boolean comes_with_a_charger = true;
        float price = 35.9f;


    public static void main(String[] args) {
      Product x =  new Product();
      Product y =  new Product();
      Product z =  new Product();
      new Product();
    
        System.out.println(new Product());
        System.out.println(product_name);
        System.out.println(product_id);
        System.out.println(model_number);
        System.out.println(charger_type);
        System.out.println(screen_size);
        System.out.println(x.product_weight_in_gram);
        System.out.println(x.is_touch_screen);
        System.out.println(x.company);
        System.out.println(x.comes_with_a_charger);
        System.out.println(x.price);

       
    }
}
