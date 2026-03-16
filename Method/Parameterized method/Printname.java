class Printname {

    public static int name(String name, int age) {
        for (int i = 1; i <= age; i++) {
            System.out.println(name);
        }
        return 67;
    }

    public static void main(String[] args) {

        name("Khushi", 22); 

        // by directly
        name("Kumkum", 5); 

        // by printing statement
        System.out.println(name("Khushi", 3));

        // by variables
        int x = name("Verma", 2); 
        System.out.println(x);
        System.out.println(x);

    }
}
