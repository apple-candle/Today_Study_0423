package com.example.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name="emp")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmpEntity {
	
	@Id
	private Integer empno;
	
	private String ename;
	private String job;
	
	@Column(insertable = false, updatable = false)
	private Integer mgr;
	
	private LocalDate hiredate;
	private Double sal;
	private Double comm;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "mgr")
	private EmpEntity manager;
	
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "deptno")
	private DeptEntity dept;
}
