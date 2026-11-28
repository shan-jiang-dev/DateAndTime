package com.example.DateAndTime.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.DateAndTime.Entity.DateAndTime;
import com.example.DateAndTime.Service.DateAndTimeService;


@RestController
@RequestMapping("/x")
public class DateAndTimeController {
	

	@Autowired
	DateAndTimeService dateAndTimeService;
	
	
	@PostMapping("/createdateandtime")
	public ResponseEntity<?> saveDateAndTime(@RequestBody DateAndTime dateAndTime) {
		
		dateAndTime.getLocalDateTime().getDayOfWeek();
		//System.out.println(dateAndTime.getLocalDate());
		return dateAndTimeService.saveDate(dateAndTime);
		
	}

}
