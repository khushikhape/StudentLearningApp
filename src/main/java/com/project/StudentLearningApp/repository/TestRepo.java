package com.project.StudentLearningApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.StudentLearningApp.entity.Test;

@Repository
public interface TestRepo extends JpaRepository<Test, Long> {

}
