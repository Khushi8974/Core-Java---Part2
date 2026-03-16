class Largest{

    public static String threenum() {
        int a = 9;
        int b = 23;
        int c = 4;

    if (a >= b && a >= c) 
        {
            System.out.println("Largest number is: " + a);
        }else if (b >= a && b >= c) 
        {
            System.out.println("Largest number is: " + b);
        } else 
        {
            System.out.println("Largest number is: " + c);
        }
          return "Khushi";
    }

    public static void main(String[] args) {
         
        threenum();

       // by directly
        threenum(); 

      // by printing statement
        System.out.println(threenum());

      // by variables
        String x = threenum(); 
        System.out.println(x);
        System.out.println(x);

    }
}
