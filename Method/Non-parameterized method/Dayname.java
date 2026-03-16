class Dayname {

    public static boolean printday() { 
        int day = 7;
        switch (day) {
            case 1:
                System.out.println("Sunday");
                break;
            case 2:
                System.out.println("Monday");
                break;
            case 3:
                System.out.println("Tuesday");
                break;
            case 4:
                System.out.println("Wednesday");
                break;
            case 5:
                System.out.println("Thursday");
                break;
            case 6:
                System.out.println("Friday");
                break;
            case 7:
                System.out.println("Saturday");
                break;
            default:
                System.out.println("Invalid day number");
        }
            return true;
    }

    public static void main(String[] args) {
        printday();

        // by directly
        printday(); 

      // by printing statement
        System.out.println(printday());

      // by variables
        boolean x = printday(); 
        System.out.println(x);
        System.out.println(x);

    }
}
