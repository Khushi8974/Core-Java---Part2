class Student {

    // Static Variables
    static String college_name = "GNA University";
    static String college_location = "Punjab";
    static boolean is_college_active = true;

    // Non-Static Variables
    int roll_no = 101;
    String student_name = "Khushi";
    int age = 21;
    char gender = 'F';
    double marks = 85.5;

    // ---------------- Static Methods ----------------

    public static void showCollegeName(String name) {
        System.out.println(name);
    }

    public static void showCollegeLocation() {
        System.out.println(college_location);
    }

    private static void showCollegeStatus() {
        System.out.println("College Active");
    }

     private static void showHodName() {
        System.out.println("HOD: Dr. Sharma");
    }


    static void totalStudents(int count) {
        System.out.println(count);
    }

    static void totalStudents() {
        System.out.println(5000);
    }

    protected static void showMinimumAge(int age) {
        System.out.println(age);
    }

    protected static void showMinimumAge() {
        System.out.println(18);
    }

    // ---------------- Non-Static Methods ----------------

    public void showCourse(String course) {
        System.out.println(course);
    }

    public void showCourse() {
        System.out.println("BCA");
    }

    private void showStudentName(String name) {
        System.out.println(name);
    }

    private void showStudentName() {
        System.out.println(student_name);
    }

    void totalMarks(double m) {
        System.out.println(m * 2);
    }

    void totalMarks() {
        System.out.println(200.0);
    }

    protected void showGender(char g) {
        System.out.println(g);
    }

    protected void showGender() {
        System.out.println(gender);
    }
     // ---------------- Main Method ----------------

    public static void main(String[] args) {

        Student s = new Student();

        System.out.println("---- Non Static By Object Reference ----");

        System.out.println(s.roll_no);
        System.out.println(s.student_name);
        System.out.println(s.age);
        System.out.println(s.gender);
        System.out.println(s.marks);
        s.showCourse("B.Tech");
        s.showCourse();
        s.showStudentName("Khushi");
        s.showStudentName();
        s.totalMarks(95.0);
        s.totalMarks();
        s.showGender('F');
        s.showGender();

        System.out.println("---- Static By Directly ----");

        System.out.println(college_name);
        System.out.println(college_location);
        System.out.println(is_college_active);
        showCollegeName("Delhi university");
        showCollegeLocation();
        showCollegeStatus();
        showPrincipalName(); 
        totalStudents(6000);
        totalStudents();
        showMinimumAge(17);
        showMinimumAge();

        System.out.println("---- Static By Class Name ----");

        System.out.println(Student.college_name);
        System.out.println(Student.college_location);
        System.out.println(Student.is_college_active);
        Student.showCollegeName("GNA University");
        Student.totalStudents();
        System.out.println("---- Static By Object Reference ----");
        System.out.println(s.college_name);
        s.showCollegeLocation();
        s.totalStudents();
    }
}
