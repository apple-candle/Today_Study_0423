package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.DeptEntity;

public interface DeptRepository extends JpaRepository<DeptEntity, Integer>{

}
