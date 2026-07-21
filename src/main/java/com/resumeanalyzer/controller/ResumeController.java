package com.resumeanalyzer.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.resumeanalyzer.entity.Resume;
import com.resumeanalyzer.service.ResumeService;


@RestController
@RequestMapping("/resume")
public class ResumeController {
	private final ResumeService resumeService;

	public ResumeController(ResumeService resumeService) {
		this.resumeService = resumeService;
	}
	
	@PostMapping("/save")
	public ResponseEntity<Resume> save(@RequestBody Resume resume) {
		Resume saved = resumeService.saveResume(resume);
		return ResponseEntity.status(HttpStatus.CREATED).body(saved);
	}
	
	@GetMapping("/getall")
	public ResponseEntity<List<Resume>> getAll(){
		return ResponseEntity.status(HttpStatus.OK).body(resumeService.getAll());
	}
	
	@GetMapping("/getbyid/{id}")
	public ResponseEntity<Resume> getByid(@PathVariable long id){
		Optional<Resume> resume = resumeService.findbyid(id);
		if(resume.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
		}
		return ResponseEntity.status(HttpStatus.OK).body(resume.get());
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<Resume> updatebyid(@RequestBody Resume resume,@PathVariable long id){
		Optional<Resume> res = resumeService.findbyid(id);
		if(res.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
		}
		Resume re = resumeService.saveResume(resume);
		return ResponseEntity.status(HttpStatus.OK).body(re);
		
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Resume> deletebyid(@PathVariable long id){
		Optional<Resume> res = resumeService.findbyid(id);
		if(res.isEmpty()) {
			return ResponseEntity.notFound().build();
		}
		resumeService.deletebyid(id);
		return ResponseEntity.noContent().build();
	}
}
