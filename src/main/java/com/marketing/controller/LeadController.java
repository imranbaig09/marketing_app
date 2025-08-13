package com.marketing.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.marketing.entity.Lead;
import com.marketing.service.LeadService;



@Controller
public class LeadController {
	
	@Autowired
	private LeadService leadService;

	//handler method
	//http://localhost:8080/view
	@RequestMapping("/view")
	public String viewCreateLeadForm() {
		return "create_lead";
		//RequestDispatcher
	}
	
	@RequestMapping("/saveLead")
	public String saveLead(Lead lead, Model model) {
		leadService.saveLead(lead);
	   model.addAttribute("msg", "Lead is Saved!!");
		return "create_lead";
	}
}
