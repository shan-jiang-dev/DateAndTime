package com.example.DateAndTime.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.DateAndTime.Entity.DateAndTime;
import com.example.DateAndTime.Repository.DateAndTimeRepository;

@Service
public class DateAndTimeService {
	
	@Autowired
	DateAndTimeRepository dateAndTimeRepository;
	
	public ResponseEntity<?> saveDateAndTime(DateAndTime dateAndTime) {
		
		dateAndTimeRepository.save(dateAndTime);
		
		return ResponseEntity.ok().build();
	}

}
