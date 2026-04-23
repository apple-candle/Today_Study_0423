package com.example.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.dto.EmpDto;
import com.example.mapper.EmpMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmpService {

	private final EmpMapper empMapper;
	
	public List<EmpDto> findall() {
		return empMapper.findAll();
	}
	
	@Transactional
	public void create(EmpDto empdto) {
		empMapper.insertEmp(empdto);
	}
	
	@Transactional
	public void deleteId(Integer empno) {
		empMapper.deleteById(empno);
	}
	
	public EmpDto getOneEmp(Integer empno) {
		return empMapper.getOneEmp(empno);
	}
	
	@Transactional
	public void updateProc(EmpDto empdto) {
		empMapper.updateById(empdto);
	}
}
