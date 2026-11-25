package com.example.DateAndTime.Entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.ZonedDateTime;
import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "dateandtime")
public class DateAndTime {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	
	private LocalDate localDate;
	
	private LocalTime localTime;
	
	private LocalDateTime localDateTime;
	
	private OffsetDateTime offsetDateTime;
	
	private ZonedDateTime zonedDateTime;
	
	private Date legacyDate;
}
