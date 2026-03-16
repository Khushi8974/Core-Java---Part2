class Prog7{
     public static void main(String [] args){

      char[] student_name = {'K','H','U','S','H','I'};

        // printing reference
           System.out.println(student_name);

        // printing length
           System.out.println(student_name.length + "\n");

        // printing elements
           System.out.println(student_name[0]);
           System.out.println(student_name[1]);
           System.out.println(student_name[2]);
           System.out.println(student_name[3]);
           System.out.println(student_name[4]);
           System.out.println(student_name[5] + "\n");


        // updating the elements
           student_name[0] = 'K';
           student_name[1] = 'U';
           student_name[2] = 'M';
           student_name[3] = 'K';
           student_name[4] = 'U';
           student_name[5] = 'M';

           
        // reaccessing the elements
           System.out.println(student_name[0]);
           System.out.println(student_name[1]);
           System.out.println(student_name[2]);
           System.out.println(student_name[3]);
           System.out.println(student_name[4]);
           System.out.println(student_name[5]);

}
}
