package com.word.bookedrepo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.word.entities.Booked;

public interface bookedrepo extends JpaRepository<Booked, Integer> {
	
}
