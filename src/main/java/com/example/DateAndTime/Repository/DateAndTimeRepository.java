package com.example.DateAndTime.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.DateAndTime.Entity.DateAndTime;

public interface DateAndTimeRepository extends JpaRepository<DateAndTime, Long>{

}
