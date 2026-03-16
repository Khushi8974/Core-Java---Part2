class Character{
     public static boolean m2(char ch)
 {
     if(ch>='A' && ch<='Z')
{ 
       System.out.println("Uppercase character");
}
else 
{ 
       System.out.println("Not Uppercase character");
}
      return true;
}
        public static void main(String [] args)
 {
 
       m2('B');
       m2('c');

      // by directly
        m2('D'); 

      // by printing statement
        System.out.println(m2('K'));

      // by variables
        boolean x = m2('V'); 
        System.out.println(x);
        System.out.println(x);

}
}