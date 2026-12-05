package com.word.controller;

import java.awt.print.Book;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.word.bookedrepo.bookedrepo;
import com.word.entities.Booked;
import com.word.service.MyTelebot;


@Controller
public class AppController {

	@GetMapping({"/about"})
	public String about() {
		return "about";
	}

	@GetMapping({"/service"})
	public String service() {
		return "service";
	}

	@GetMapping({"/menu"})
	public String menu() {
		return "menu";
	}




	@GetMapping({"/testimonial"})
	public String testimonial() {
		return "testimonial";
	}

	@GetMapping({"/contact"})
	public String contact() {
		return "contact";
	}

	private Booked getDefaultBooked() {
	    return new Booked(
	            1,
	            "Rith",
	            "087287579",
	            "rith@gmail.com",
	            "29/09/2025",
	            "5:00 PM",
	            5
	    );
	}
	
	@GetMapping("/reservation")
	public String reservation(Model model) {
	    model.addAttribute("booked", getDefaultBooked());
	    return "reservation";
	}

	@GetMapping({"/","/home"})
	public String home(Model model) {
	    model.addAttribute("booked", getDefaultBooked());
	    return "index";
	}
	
//	@GetMapping("/reservation")
//	public String reservation(Model mod) {
//
//	    Booked booked = new Booked(
//	            1,
//	            "Rith",
//	            "087287579",
//	            "rith@gmail.com",
//	            "29/09/2025",
//	            "5:00 PM",
//	            5
//	    );

//	    mod.addAttribute("booked", booked);
//	    return "reservation";
//	}
	
	@Autowired
	private bookedrepo Bookedrepo;
	
	@PostMapping("/success")
	public String success(@ModelAttribute Booked booked, Model model) {
	    model.addAttribute("booking", booked);

	    // Save reservation in the database
	    Bookedrepo.save(booked);

	    // Build a Telegram message with icons
	    String message = ""
	            + "📅 *New Reservation Received!*\n\n"
	            + "👤 Name: " + booked.getName() + "\n"
	            + "📞 Phone: " + booked.getPhoneNumber() + "\n"
	            + "✉️ Email: " + booked.getEmail() + "\n"
	            + "🗓 Date: " + booked.getBookingDate() + "\n"
	            + "⏰ Time: " + booked.getBookingTime() + "\n"
	            + "👥 Persons: " + booked.getPersons();

	    // Send the message via your Telegram bot
	    bot.sendMessage(message);

	    return "success";
	}

	@Autowired
	private MyTelebot bot;
}
