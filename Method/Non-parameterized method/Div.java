class Div{
     public static char numdiv()
 {
    int num = 7;
     if(num%7==0)
{ 
       System.out.println(" Divisible by 7");
}
else 
{ 
       System.out.println("Not Divisible by 7");
}
        return 'K';
}
    public static void main(String [] args)
 {
 
       numdiv();

      // by directly
        numdiv(); 

      // by printing statement
        System.out.println(numdiv());

      // by variables
        char x = numdiv(); 
        System.out.println(x);
        System.out.println(x);


}}