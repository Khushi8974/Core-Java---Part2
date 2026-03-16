class Prog5{
     public static void main(String [] args){

       float[] user_height = {5.2f,4.8f,5.9f};

        // printing reference
           System.out.println(user_height);

        // printing length
           System.out.println(user_height.length);

        // printing elements
           System.out.println(user_height[0]);
           System.out.println(user_height[1]);
           System.out.println(user_height[2]);

        // updating the elements
           user_height[0] = 4.5f;
           user_height[1] = 3.9f;
           user_height[2] = 6.1f;

           
        // reaccessing the elements
           System.out.println(user_height[0]);
           System.out.println(user_height[1]);
           System.out.println(user_height[2]);

}
}
