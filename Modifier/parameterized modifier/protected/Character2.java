class Character2{
     protected static void m2(char ch)
 {
     if(ch>='A' && ch<='Z')
{ 
       System.out.println("Uppercase character");
}
else 
{ 
       System.out.println("Not Uppercase character");
}
}
        public static void main(String [] args)
 {
 
       m2('B');
       m2('c');
}
}