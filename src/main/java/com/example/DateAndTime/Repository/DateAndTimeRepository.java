package com.example.DateAndTime.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.DateAndTime.Entity.DateAndTime;

public interface DateAndTimeRepository extends JpaRepository<DateAndTime, Long>{

	
//	save(entity)
//	saveAll(entities)
//	findById(id)
//	findAll()
//	findAllById(ids)
//	existsById(id)
//	count()
//	deleteById(id)
//	delete(entity)
//	deleteAll()
//	deleteAll(entities)
}
