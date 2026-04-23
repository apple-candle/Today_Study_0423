package com.example.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.example.dto.EmpDto;

@Mapper
public interface EmpMapper {

	List<EmpDto> findAll();
	EmpDto getOneEmp(Integer empno);
	void insertEmp(EmpDto empdto);
	void deleteById(Integer empno);
	void updateById(EmpDto empdto);
}
