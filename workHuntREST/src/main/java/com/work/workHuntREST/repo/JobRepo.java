package com.work.workHuntREST.repo;

import java.util.ArrayList;
import com.work.workHuntREST.model.JobPost;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


/*
 
@Repository
public class JobRepo {
	
	List<JobPost> jobs = new ArrayList<JobPost>();
	
	public List<JobPost> getAllPosts() {
		return jobs;
	}
	
	public void addJob(JobPost job)
	{
		jobs.add(job);
	}

	public JobPost getJob(int postId) {
		// TODO Auto-generated method stub
		for(JobPost job: jobs) 
		{
			if(job.getPostId() == postId) 
			{
				return job;
			}
		}
		return null;
	}

	public void updateJob(JobPost job) {
		// TODO Auto-generated method stub
		for(JobPost job1: jobs) {
			if(job1.getPostId() == job.getPostId()) {
				job1.setPostProfile(job.getPostProfile());
				job1.setPostDesc(job.getPostDesc());
				job1.setReqExperience(job.getReqExperience());
				job1.setPostTechStack(job.getPostTechStack());
			}
		}
	}

	public void deleteJob(int postId) {
		// TODO Auto-generated method stub
		for(JobPost job1: jobs) {
			if(job1.getPostId() == postId) {
				jobs.remove(job1);
			}
		}
	}
}

*/

@Repository
public interface JobRepo extends JpaRepository<JobPost, Integer> {
	
	List<JobPost> findByPostProfileContainingOrPostDescContaining(String key,String key1);
}
