class Returntype
{
    public static byte m1() { return 67; }
    public static short m2() 
    { 
       return 468;
    }
    public static int m3()
    { 
       return 3000; 
    }
    public static long m4() 
    { 
       return 45678902345L; 
    }
    public static float m5() 
    { 
       return 4.5f; 
    }
    public static double m6() 
    {
       return 56.89; 
    }
    public static char m7()
    { 
       return 'A'; 
    }
    public static boolean m8() 
    { 
       return false; 
    }
    public static int m9() 
    { 
       return 567;
    }
    public static short m10() 
    { 
       return 98; 
    }
    public static String m11() 
    { 
       return "Khushi"; 
    }
    public static Customer m12() 
    { 
       return new Customer();
    }
    public static Employee m13() 
    {  
       return new Employee();
    }
    public static User m14() 
    { 
       return new User(); 
    }
    public static Student m15() 
    { 
       return new Student(); 
    }

    public static void main(String[] args) {
        System.out.println("Hi");
    }
}

class Customer {}
class Employee {}
class User {}
class Student {}


