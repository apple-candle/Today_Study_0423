package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.EmpEntity;

public interface EmpRepository extends JpaRepository<EmpEntity, Integer>{

}
