package com.project.StudentLearningApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.StudentLearningApp.entity.Question;

@Repository
public interface QuestionRepo extends JpaRepository<Question, Long> {
	

}
