package com.project.StudentLearningApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.StudentLearningApp.entity.Contact;

@Repository
public interface ContactRepo  extends JpaRepository<Contact, Long>{

}
