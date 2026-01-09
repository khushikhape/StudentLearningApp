package com.project.StudentLearningApp.repository;


import com.project.StudentLearningApp.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<Users, Integer> {
	

	Optional<Users> findById(Long userId);
	
	Optional<Users> findByEmail(String email);
	
	boolean existsByEmail(String email);

	
	

}
