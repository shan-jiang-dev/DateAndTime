package com.example.DateAndTime.Entity;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Date;
import org.springframework.web.context.request.WebRequest;

public class SampleDateTime {

	public static void main(String[] args) {
		
		//*********** LocalDate **********//
		// Input format for LocalDate: "yyyy-MM-dd"
		
//		LocalDate today = LocalDate.now();
//		
//		System.out.println("Today's Date: " + today);
//		
//		LocalDate specific = LocalDate.of(2026, 12, 3);
//		System.out.println("Specific Date: " + specific);
//		
//		LocalDate futureDate = today.plusWeeks(20);
//		
//		System.out.println("Future Date: " + futureDate);
//		
//		LocalDate pastDate = today.minusWeeks(16);
//		
//		boolean isAfter = today.isAfter(pastDate);
//		boolean isBefore = today.isBefore(futureDate);
//		
//		System.out.println("Past Date: " + pastDate);
//		System.out.println(today + " is after " + pastDate + " is " + isAfter);
//		System.out.println(today + " is before " + futureDate + " is " + isBefore);
		
		
		//*********** LocalTime **********//
		// Input format for LocalTime: HH:mm:ss
	
//		LocalTime time = LocalTime.now();
//		System.out.println(time); // 14:31:46.979887 hour:minute:second.nanosecond
//		
//		LocalTime specificTime = LocalTime.of(18, 30, 56);
//		System.out.println(specificTime);
//	
//		System.out.println(time.getHour());
//		System.out.println(time.getMinute());
		
		
		//*********** LocalDateTime **********//
		// Input format for LocalDateTime: "yyyy-MM-dd'T'HH:mm:ss.NNNNNN"
		
//		LocalDateTime localDateTime = LocalDateTime.now();
//		System.out.println(localDateTime);
	
		
		//*********** OffsetDateTime **********//
		// Input format for OffsetDateTime : "yyyy-MM-dd'T'HH:mm:ss.NNNNNN-05:00" means we are behind UTC time for 5 hours， UTC (Coordinated Universal Time). 
		// UTC : 18:00
		// New York: 13:00 UTC-5 
		
		
//		OffsetDateTime offsetDateTime = OffsetDateTime.now();
//		System.out.println(offsetDateTime); // 2026-11-27T15:15:15.364991-05:00 比UTC晚5小时
		
		
		//*********** ZonedDateTime **********//
		// Input format for ZonedDateTime : "yyyy-MM-dd'T'HH:mm:ss.NNNNNN-05:00[Asia/Calcutta]"
		// [Asia/Calcutta] is zoneId
		
		ZonedDateTime zonedDateTime = ZonedDateTime.now();
		System.out.println(zonedDateTime); // 2026-11-27T15:23:24.989246-05:00[America/New_York]
		
		ZoneId zoneId = ZoneId.of("America/New_York");
		System.out.println(zoneId);
//		
//		// Get the current time in New York
//		
		OffsetDateTime offsetDateTime = OffsetDateTime.now(zoneId);
	    System.out.println(offsetDateTime);
//		
		
		//*********** Date **********//
		Date date = new Date();
		System.out.println(date);  // Fri Nov 27 15:35:21 EST 2026
		System.out.println(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(date)); //2026-11-27 15:37:26
		
	}
}




