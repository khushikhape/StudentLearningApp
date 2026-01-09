package com.project.StudentLearningApp.service;

import com.project.StudentLearningApp.entity.Contact;
import com.project.StudentLearningApp.repository.ContactRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ContactService {
	
	
	@Autowired
	private ContactRepo contactRepo;
	
	
	public Contact saveMessage(Contact cont)
	{
		Contact con=contactRepo.save(cont);
		
		return con;
		
	}
	
	
	public List<Contact> getAllMessage()
	{
		return contactRepo.findAll();
	}

}
