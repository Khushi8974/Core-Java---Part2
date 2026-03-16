class Lowchar {
    public static boolean convert() {
        char ch = 'V';  

        if (ch >= 'A' && ch <= 'Z') {
            System.out.println("Lowercase character: " + (char)(ch + 32));
        } else {
            System.out.println("Given character is not uppercase");
        }
            return true;
    }

    public static void main(String[] args) {
        convert();

       // by directly
        convert(); 

      // by printing statement
        System.out.println(convert());

      // by variables
        boolean x = convert(); 
        System.out.println(x);
        System.out.println(x);

    }
}
