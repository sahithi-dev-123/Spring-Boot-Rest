package com.work.workHuntREST.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.work.workHuntREST.model.JobPost;
import com.work.workHuntREST.repo.JobRepo;

@Service
public class JobService {
	
	@Autowired
	private JobRepo repo;
	
	public void addJob(JobPost jobPost) {
		//repo.addJob(jobPost);
		repo.save(jobPost);
	}
	
	public List<JobPost> getAllJobs() {
		//return repo.getAllPosts();
		return repo.findAll();
	}

	public JobPost getJob(int postId) {
		// TODO Auto-generated method stub
		//return repo.getJob(postId);
		return repo.findById(postId).orElse(new JobPost());
	}

	public void updateJob(JobPost job) {
		// TODO Auto-generated method stub
		//repo.updateJob(job);
		repo.save(job);
	}

	public void deleteJob(int postId) {
		// TODO Auto-generated method stub
		//repo.deleteJob(postId);
		repo.deleteById(postId);
	}

	public void load() {
		// TODO Auto-generated method stub
		List<JobPost> jobs = new ArrayList<> (List.of(
				new JobPost(111,"Java Developer", "Need to work in Java",3,List.of("Java")),
				new JobPost(112,"Python Developer", "Need a Skilled professional to work in Python",5,List.of("Python")),
				new JobPost(113,"React Developer", "Require a Team Player to work in React",1,List.of("React")),
				new JobPost(114,"Angular Developer", "Require an Angular JS Skilled professional",2,List.of("Angular")),
				new JobPost(115,"Node Developer", "Need a Talented professional to work in Node JS",8,List.of("Node"))
				));
		
		repo.saveAll(jobs);
	}

	public List<JobPost> search(String key) {
		// TODO Auto-generated method stub
		return repo.findByPostProfileContainingOrPostDescContaining(key,key);
	}
}
