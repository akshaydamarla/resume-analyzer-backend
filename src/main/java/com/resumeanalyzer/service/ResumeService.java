package com.resumeanalyzer.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.resumeanalyzer.entity.Resume;
import com.resumeanalyzer.exception.ResumeNotFoundException;
import com.resumeanalyzer.repository.ResumeRepository;

@Service
public class ResumeService {
	
	private final ResumeRepository repository;
	public String test() {
		return "ResumeService Working!!!";
	}
	
	public ResumeService(ResumeRepository repository) {
		super();
		this.repository = repository;
	}
	//for adding resumes
	public Resume saveResume(Resume resume) {
		System.out.println("Name: "+resume.getName());
		System.out.println("Email: "+resume.getEmail());
		System.out.println("Phone: "+resume.getPhone());
		System.out.println("CGPA: "+resume.getCgpa());
		return repository.save(resume);
	}
	//for getting all records
	public List<Resume> getAll(){
		return repository.findAll();
	}
	
	//returning record by id
	public Resume findbyid(long id) {
		return repository.findById(id).orElseThrow(()->
			 new ResumeNotFoundException("Resume not found with id: "+id));
		
	}
	
	//deleting a record by id
	public void deletebyid(long id) {
		repository.deleteById(id);
	}

}
