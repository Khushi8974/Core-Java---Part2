class Largest1{

    protected static void threenum() {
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
    }

    public static void main(String[] args) {
         
        threenum();
    }
}
