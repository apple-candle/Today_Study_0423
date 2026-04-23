package com.example.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name="dept")
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeptEntity {

	@Id
	private Integer deptno;
	
	private String dname;
	private String loc;
	
}
