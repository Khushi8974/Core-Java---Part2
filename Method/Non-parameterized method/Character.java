class Character{
     public static char checkupper()
 {
     char ch = 'V';
     if(ch>='A' && ch<='Z')
{ 
       System.out.println("Character is uppercase");
}
else 
{ 
       System.out.println("Character is not uppercase");
}
        return 'K';
}
        public static void main(String [] args)
 {
 
       checkupper();

       // by directly
        checkupper(); 

      // by printing statement
        System.out.println(checkupper());

      // by variables
        char x = checkupper(); 
        System.out.println(x);
        System.out.println(x);

}
}