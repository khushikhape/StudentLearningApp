package com.project.StudentLearningApp.repository;

import com.project.StudentLearningApp.entity.UserTestResult;
import com.project.StudentLearningApp.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserTestResultRepo extends JpaRepository<UserTestResult, Long> {
	
    List<Users> findByUserId(Long userId);


}
