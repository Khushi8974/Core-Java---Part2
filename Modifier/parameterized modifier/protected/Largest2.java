class Largest2{

    protected static void threenum(int a , int b , int c) {

        if (a >= b && a >= c) 
       {
            System.out.println("Largest number is: " + a);
       } 
        else if (b >= a && b >= c) 
      {
            System.out.println("Largest number is: " + b);
      } 
 else {
            System.out.println("Largest number is: " + c);
        }
    }

    public static void main(String[] args) {
         int a = 9;
        int b = 23;
        int c = 4;

        threenum(a, b, c);
    }
}