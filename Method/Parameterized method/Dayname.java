class Dayname {

    public static float printday(int day) {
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

            return 5.6f;
    }

    public static void main(String[] args) {
        printday(5);
        printday(8);

        //by directly
        printday(6);
 
        // by printing statement
        System.out.println(printday(4));

        // by variable
        float x = printday(5);
        System.out.println(x);
        System.out.println(x);

    }
}
