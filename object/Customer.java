class Customer {
        static String customer_name = "Khushi";
        static long customer_phone_no = 5566347894l;
        static int customer_id = 43578;
        static char gender = 'F';
        static float height = 5.5f;
        double customer_weight = 45.4;
        boolean did_customer_bought_anything = true;
        String payment_mode = "Online";
        boolean did_customer_use_debit_card = false;
        float customer_bill = 65.98f;
 
    public static void main(String[] args) {
      System.out.println(new Customer());
       Customer x = new Customer();
       Customer y = new Customer();
       Customer z = new Customer();
       new Customer();
          System.out.println(customer_name);
          System.out.println(customer_phone_no);
          System.out.println(customer_id);
          System.out.println(gender);
          System.out.println(height);
          System.out.println(x.customer_weight);
          System.out.println(x.did_customer_bought_anything);
          System.out.println(x.payment_mode);
          System.out.println(x.did_customer_use_debit_card);
          System.out.println(x.customer_bill);
    }

}