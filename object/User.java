class User {
        String user_name = "Khushi";
        int user_id = 403578;
        char gender = 'F';
        double browser_version = 120.0f;
        String user_email_id = "fghhhf@gmail.com";
        boolean is_active = true;
        float user_rating = 3.6f;
        Static String user_application = "Amazon";
        Static long customer_care_number = 180030009009l;
        
        
        

    public static void main(String[] args) {
      System.out.println(new User());
      User x =  new User();
      User y =  new User();
      User z =  new User();
      new User();
      

     // accessing static variable directly
     
      System.out.println(user_application);
      System.out.println(customer_care_number);
   
    // accessing static variable by class name
     
      System.out.println(User.user_application);
      System.out.println(User.customer_care_number);
 
      // accessing static variable by object reference
     
      System.out.println(user_application);
      System.out.println(customer_care_number);

      // accessing non-static variable by object reference
      System.out.println(x.user_name);
      System.out.println(x.user_id);
      System.out.println(x.gender);
      System.out.println(x.browser_version);
      System.out.println(x.user_email_id);
      System.out.println(x.is_active);
      System.out.println(x.user_rating);


      public static void login(String un, int pwd)
	{
		System.out.println("loggedin successfully");	
	}
      public static void logout()
	{
		System.out.println("loggedout successfully");
	}
      public void viewProfile()
	{
		System.out.println(user_name);
		System.out.println(gender);
	}
      public void viewContactDetails(int user_id)
	{
		System.out.println(user_phone_number);
		System.out.println(user_email_id);
	}
      private static void userRating(float Rating)
	{
		System.out.println(rating);	
	}
      private  void browserVersion()
	{
		System.out.println(browser_version);
	}
      private static void applicationType(String app)
	{
		System.out.println(user_application);

	}
      private void customerCare()
	{
		System.out.println(user_phone_number);
		System.out.println(user_email_id);
	}


      // by class name
      System.out.println(User.user_name);
      System.out.println(User.user_id);              
      System.out.println(User.gender);
      System.out.println(User.browser_version);
      System.out.println(User.user_email_id);
      System.out.println(User.is_active);
      System.out.println(User.user_rating);
      System.out.println(User.user_application);
      System.out.println(User.customer_care_number);

		
	// by object ref 
	System.out.println(X.user_name);
	System.out.println(X.user_phone_number);
	System.out.println(Y.user_id);
	System.out.println(Z.gender);
	System.out.println(Z.user_age); 
     
    
     System.out.println(user_name);
     System.out.println(user_phone_no);
     System.out.println(user_id);
     System.out.println(gender);
     System.out.println(browser_version);
     System.out.println(z.user_age);
     System.out.println(z.is_user_logged_in);
     System.out.println(z.user_email_id);
     System.out.println(z.is_active);
     System.out.println(z.user_rating);

    }
}
