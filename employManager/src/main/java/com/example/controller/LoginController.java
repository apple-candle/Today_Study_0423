package com.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.dto.EmpDto;
import com.example.service.EmpService;

@Controller
public class LoginController {
	
	private final EmpService empService;
	
	public LoginController(EmpService empService) {
		this.empService = empService;
	}

	@GetMapping("/")
	public String rootLogin() {
		return "login";
	}
	
	@PostMapping("/loginProc")
	public String loginProc(@RequestParam("empno") Integer empno, Model model) {
		EmpDto empdto =  empService.getOneEmp(empno);
		String job = empdto.getJob();
		if("PRESIDENT".equals(job)) {
			return "redirect:/index";
		}
		else {
			model.addAttribute("emp", empdto);
			return "personal";
		}
	}
}
