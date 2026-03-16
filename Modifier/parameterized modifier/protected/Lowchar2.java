class Lowchar2{

    protected static void m3(char ch) {
        if (ch >= 'A' && ch <= 'Z') {
            System.out.println("Lowercase character: " + (char)(ch + 32));
        } else {
            System.out.println("Given character is not uppercase");
        }
    }

    public static void main(String[] args) {
        m3('V');
    }
}
