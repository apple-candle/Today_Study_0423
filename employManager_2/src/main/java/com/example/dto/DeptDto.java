package com.example.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DeptDto {

	private int deptno;
	private String dname;
	private String loc;
}
