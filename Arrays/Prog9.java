class Prog9{
     public static void main(String [] args){

      String[] student_name = {"Khushi","Kumkum","Bhawna","Kajal","Pooja"};

        // printing reference
           System.out.println(student_name);

        // printing length
           System.out.println(student_name.length);

        // printing elements
           System.out.println(student_name[0]);
           System.out.println(student_name[1]);
           System.out.println(student_name[2]);
           System.out.println(student_name[3]);
           System.out.println(student_name[4]);


        // updating the elements
           student_name[0] = "Kumkum";
           student_name[1] = "Bhawna";
           student_name[2] = "Kajal";
           student_name[3] = "Pooja";
           student_name[4] = "Khushi";

    
        // reaccessing the elements
           System.out.println(student_name[0]);
           System.out.println(student_name[1]);
           System.out.println(student_name[2]);
           System.out.println(student_name[3]);
           System.out.println(student_name[4]);

}
}
