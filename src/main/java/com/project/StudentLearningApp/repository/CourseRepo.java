package com.project.StudentLearningApp.repository;

import com.project.StudentLearningApp.dto.CourseRequest;
import com.project.StudentLearningApp.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepo  extends JpaRepository<Course, Long>{
    List<Course> findByCourseNameContainingIgnoreCase(String courseName);
    
    Course getCourseByid(Long CourseId);

	Course save(CourseRequest courseRequest);

	



}
