package com.example.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.dto.EmpDto;
import com.example.entity.DeptEntity;
import com.example.entity.EmpEntity;
import com.example.repository.DeptRepository;
import com.example.repository.EmpRepository;

@Service
public class EmpService {

	private final EmpRepository empRepository;
	private final DeptRepository deptRepository;
	
	public EmpService(EmpRepository empRepository, DeptRepository deptRepository) {
		this.empRepository = empRepository;
		this.deptRepository = deptRepository;
	}
	
	public List<EmpDto> findall() {
		List<EmpEntity> empList =  empRepository.findAll();
		List<EmpDto> dtoList = new ArrayList<>();
		
		for (EmpEntity emp : empList) {
	        
	        EmpDto dto = new EmpDto(
	            emp.getEmpno(), 
	            emp.getEname(), 
	            emp.getJob(),
	            emp.getMgr(), 
	            emp.getHiredate(), 
	            emp.getSal(),
	            
	            emp.getComm() != null ? emp.getComm() : 0.0, 
	            emp.getManager() != null ? emp.getManager().getEname() : "없음", 
	            emp.getDept() != null ? emp.getDept().getDeptno(): 0
	        );
	        dtoList.add(dto);
		}
		return dtoList;
	}
	
	@Transactional
	public void create(EmpDto empdto) {
		
		DeptEntity dept = null;
		if (empdto.getDept() != null) {
            dept = deptRepository.findById(empdto.getDept()).orElse(null);
        }
		
		EmpEntity empEntity = EmpEntity.builder()
				.empno(empdto.getEmpno())
				.ename(empdto.getEname())
				.job(empdto.getJob())
				.mgr(empdto.getMgr())
				.hiredate(empdto.getHiredate())
				.sal(empdto.getSal())
				.comm(empdto.getComm())
				.dept(dept)
				.build();
		
		empRepository.save(empEntity);
	}
	
	@Transactional
	public void deleteId(Integer empno) {
		empRepository.deleteById(empno);
	}
	
	public EmpDto getOneEmp(Integer empno) {
		EmpEntity emp = empRepository.findById(empno)
	            .orElseThrow(() -> new RuntimeException("데이터를 찾을 수 없습니다: " + empno));
		
		return new EmpDto(
	            emp.getEmpno(),
	            emp.getEname(),
	            emp.getJob(),
	            emp.getMgr(),
	            emp.getHiredate(),
	            emp.getSal(),
	            emp.getComm() != null ? emp.getComm() : 0.0,
	            emp.getManager() != null ? emp.getManager().getEname() : "없음",
	            emp.getDept() != null ? emp.getDept().getDeptno() : 0
	    );
	}
	
	@Transactional
	public void updateProc(EmpDto empdto) {
		EmpEntity empEntity = EmpEntity.builder()
				.empno(empdto.getEmpno())
				.ename(empdto.getEname())
				.job(empdto.getJob())
				.mgr(empdto.getMgr())
				.hiredate(empdto.getHiredate())
				.sal(empdto.getSal())
				.comm(empdto.getComm())
				.dept(empdto.getDept() != null ? DeptEntity.builder().deptno(empdto.getDept()).build() : null)
				.build();
		
		empRepository.save(empEntity);
	}
}
