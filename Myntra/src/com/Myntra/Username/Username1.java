package com.Myntra.Username;

import com.tcs.Myntra.signup.Profilesignup;

public class Username1 {
	public static void main(String[] args) {

        System.out.println(Profilesignup.companyName);
        Profilesignup s = new Profilesignup();
        System.out.println(s.profileId);
        Profilesignup.showCompanyName("Myntra");
        s.showProfileId();
}}