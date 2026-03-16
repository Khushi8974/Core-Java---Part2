class Printname {
    public static char name() {
        String name = "Khushi";
        int age = 22;
        for (int i = 1; i <= age; i++) {
            System.out.println(name);
        }
         return 'V';
    }

    public static void main(String[] args) {
        name();

        // by directly
        name(); 

      // by printing statement
        System.out.println(name());

      // by variables
        char x = name(); 
        System.out.println(x);
        System.out.println(x);

    }
}
