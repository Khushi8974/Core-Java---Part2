class Printname2 {
    protected static void name(String name, int age) {
        for (int i = 1; i <= age; i++) {
            System.out.println(name);
        }
    }

    public static void main(String[] args) {
        name("Khushi", 22);
    }
}