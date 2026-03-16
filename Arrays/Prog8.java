class Prog8{
     public static void main(String [] args){
        
         boolean[] y = {true,false,false,true,true};

        // printing reference
           System.out.println(y);

        // printing length
           System.out.println(y.length);

        // printing elements
           System.out.println(y[0]);
           System.out.println(y[1]);
           System.out.println(y[2]);
           System.out.println(y[3]);
           System.out.println(y[4]);


        // updating the elements
           y[0] = false;
           y[1] = true;
           y[2] = true;
           y[3] = false;
           y[4] = false;

       
        // reaccessing the elements
           System.out.println(y[0]);
           System.out.println(y[1]);
           System.out.println(y[2]);
           System.out.println(y[3]);
           System.out.println(y[4]);


}
}
