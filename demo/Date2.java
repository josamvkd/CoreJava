package com.demo;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Date2 {

	public static void main(String[] args){
		String sDate1="31-Mar-2026";
        Date date1= null;
        try {
            date1 = new SimpleDateFormat("DD-MMM-YYYY").parse(sDate1);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        System.out.println(sDate1+"\t"+date1);
	}
}
