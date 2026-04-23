package com.example.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.dto.EmpDto;
import com.example.service.EmpService;

@Controller
public class EmpController {
	
	private final EmpService empService;
	
	public EmpController(EmpService empService) {
		this.empService = empService;
	}
	
	@GetMapping("/index")
	public String root(Model model) {
		List<EmpDto> emplist = empService.findall();
		model.addAttribute("emplist", emplist);
		return "index";
	}
	
	@GetMapping("create")
	public String rootCreate() {
		return "create";
	}
	
	@PostMapping("/createProc")
	public String rootCreateProc(@ModelAttribute EmpDto empdto, BindingResult bindingResult) {
		
		if (bindingResult.hasErrors()) {
	        bindingResult.getAllErrors().forEach(error -> {
	            System.out.println("❌ 에러 발생 필드: " + error.getObjectName());
	            System.out.println("❌ 에러 메시지: " + error.getDefaultMessage());
	        });
	        return "index";
	    }
		empService.create(empdto);
		return "redirect:/index";
	}
	
	@GetMapping("/delete")
	public String deleteProc(@RequestParam("empno") Integer empno) {
		System.out.println("삭제 요청 도착! 사번: " + empno);
		empService.deleteId(empno);
		return "redirect:/index";
	}
	
	@GetMapping("/update")
	public String update(@RequestParam("empno") Integer empno, Model model) {
		EmpDto empdto = empService.getOneEmp(empno);
		model.addAttribute("emp", empdto);
		return "update";
	}
	
	@PostMapping("/updateProc")
	public String updateProc(@ModelAttribute EmpDto empdto) {
		empService.updateProc(empdto);
		return "redirect:/index";
	}
}
