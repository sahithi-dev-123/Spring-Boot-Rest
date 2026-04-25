package com.work.workHuntREST;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.work.workHuntREST.model.JobPost;
import com.work.workHuntREST.service.JobService;

/*
@Controller
public class JobRestController {
	
	@Autowired
	private JobService service;
	
	@GetMapping("jobposts")
	@ResponseBody
	public List<JobPost> getAllJobs() {
		return service.getAllJobs();
	}
}
*/

/*
@RestController
public class JobRestController {
	
	@Autowired
	private JobService service;
	
	@GetMapping("jobposts")
	public List<JobPost> getAllJobs() {
		return service.getAllJobs();
	}
}
*/

//The above two are same i.e.. if all the methods in the controller are ResponseBody, then you can declare RestController


@RestController
@CrossOrigin(origins ="http://localhost:3000")
public class JobRestController {
	
	@Autowired
	private JobService service;
	
	@PostMapping("/jobpost")
	public JobPost addJob(@RequestBody JobPost job) {
		service.addJob(job);
		//return job;
		return service.getJob(job.getPostId());
	}
	
	/*
	@PostMapping(path= "/jobpost", consumes="application/json")
	public JobPost addJob(@RequestBody JobPost job) {
		service.addJob(job);
		//return job;
		return service.getJob(job.getPostId());
	}
	*/
	
	// Jackson Library converts the objects to json. Spring uses jackson by default
	
	//Jackson Data format XML can be used to convert objects to xml
	
	@GetMapping("jobposts")
	public List<JobPost> getAllJobs() {
		return service.getAllJobs();
	}
	
	//It only converts the objects to json
	//It won't allow xml, even if you install the libraries or jar in pom.xml
	
	/*
	@GetMapping(path="jobposts", produces= {"application/json"})
	public List<JobPost> getAllJobs() {
		return service.getAllJobs();
	}
	*/
	
	@GetMapping("jobpost/{postId}")
	public JobPost getJob(@PathVariable("postId") int postId) {
		return service.getJob(postId);
	}
	
	@PutMapping("jobpost")
	public JobPost updateJob(@RequestBody JobPost job) {
		service.updateJob(job);
		return service.getJob(job.getPostId());
	}
	
	@DeleteMapping("jobpost/{postId}")
	public String deleteJob(@PathVariable int postId)
	{
		service.deleteJob(postId);
		return "Deleted";
	}
	
	@GetMapping("load")
	public String loadData() {
		service.load();
		return "success";
	}
	
	@GetMapping("jobposts/keyword/{keyword}")
	public List<JobPost> searchByKeyword(@PathVariable("keyword") String key) {
		return service.search(key);
	}
	
}
