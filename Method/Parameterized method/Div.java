class Div{
     public static boolean numdiv(int num)
 {
         if(num%7==0)
      { 
          System.out.println(" Divisible by 7");
      }  
         else 
         { 
           System.out.println("Not Divisible by 7");
         }
             return true;
      }
        public static void main(String [] args)
    {
       int num = 7;
       numdiv(21);

       // by directly
        numdiv('D'); 

      // by printing statement
        System.out.println(numdiv(8));

      // by variables
        boolean x = numdiv(49); 
        System.out.println(x);
        System.out.println(x);

}
}