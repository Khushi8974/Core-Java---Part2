class Prog4{
     public static void main(String [] args){
       long[] phn_no = {5678934567l,7833456879l,5976789456l};

        // printing reference
           System.out.println(phn_no);

        // printing length
           System.out.println(phn_no.length);

        // printing elements
           System.out.println(phn_no[0]);
           System.out.println(phn_no[1]);
           System.out.println(phn_no[2]);

        // updating the elements
           phn_no[0] = 45789934568l;
           phn_no[1] = 78945677888l;
           phn_no[2] = 63567845677l;

           
        // reaccessing the elements
           System.out.println(phn_no[0]);
           System.out.println(phn_no[1]);
           System.out.println(phn_no[2]);

}
}
