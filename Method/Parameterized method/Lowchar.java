class Lowchar{

    public static short m3(char ch) {
        if (ch >= 'A' && ch <= 'Z') {
            System.out.println("Lowercase character: " + (char)(ch + 32));
  }else 
  {
            System.out.println("Given character is not uppercase");
  }
	
	return 56;

  }
       
    public static void main(String[] args) {
        m3('V');
        m3((char)65);

        // by directly
        m3('H');

        // by printing statement
        System.out.println(m3('V'));

        // by variable
        short x = m3('K');
        System.out.println(x);
        System.out.println(x);
 
 }
}
