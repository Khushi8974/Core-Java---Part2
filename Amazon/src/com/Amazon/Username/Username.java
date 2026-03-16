package com.Amazon.Username;

import com.tcs.Amazon.signup.Profilesignup;

public class Username {
	public static void main(String[] args) {

        System.out.println(Profilesignup.companyName);
        Profilesignup s = new Profilesignup();
        System.out.println(s.profileId);
        Profilesignup.showCompanyName("Amazon");
        s.showProfileId();
}
}
