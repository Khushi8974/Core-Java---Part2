class Lowchar {
    private static void convert() {
        char ch = 'V';  

        if (ch >= 'A' && ch <= 'Z') {
            System.out.println("Lowercase character: " + (char)(ch + 32));
        } else {
            System.out.println("Given character is not uppercase");
        }
    }

    public static void main(String[] args) {
        convert();
    }
}
