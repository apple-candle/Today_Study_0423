package com.example.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;

@Entity
@Table(name="salgrade")
@Getter
public class SalgradeEntity {

	@Id
	private int grade;
	
	private int losal;
	private int hisal;
}
