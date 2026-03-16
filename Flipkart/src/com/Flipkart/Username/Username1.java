package com.Flipkart.Username;

import com.tcs.flipkart.signup.Profilesignup;
public class Username1 {
	public static void main(String[] args) {

        System.out.println(Profilesignup.companyName);
        Profilesignup s = new Profilesignup();
        System.out.println(s.profileId);
        Profilesignup.showCompanyName("Flipkart");
        s.showProfileId();
        
    }
}
