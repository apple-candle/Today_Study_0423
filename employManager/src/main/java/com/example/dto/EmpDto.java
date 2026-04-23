package com.example.dto;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmpDto {

	private Integer empno;
	private String ename;
	private String job;
	private Integer mgr;
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate hiredate;
	private Double sal;
	private Double comm;
	private String manager;
	private Integer dept;
	
}
