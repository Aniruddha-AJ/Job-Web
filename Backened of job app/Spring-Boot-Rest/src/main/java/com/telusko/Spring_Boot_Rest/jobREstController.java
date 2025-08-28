package com.telusko.Spring_Boot_Rest;

import com.telusko.Spring_Boot_Rest.model.JobPost;
import com.telusko.Spring_Boot_Rest.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.batch.BatchProperties;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000/")
public class jobREstController {

    @Autowired
    private JobService service;

    @GetMapping("jobPosts")

    public List<JobPost> getAllJobs(){
        return service.getAllJobs();
    }

    @GetMapping("jobPosts/{postId}")
    public JobPost job(@PathVariable("postId") int postId){
        return service.getJob(postId);
    }

    @PostMapping("jobPost")
    public JobPost addJob(@RequestBody JobPost jobPost){
        service.addJob(jobPost);
        return service.getJob(jobPost.getPostID());
    }

    @GetMapping("jobPost/keyword/{keyword}")
    public List<JobPost> searchByKeywords(@PathVariable("keyword") String keyword){
       return service.search(keyword);
    }

    @PutMapping("jobPost")
    public JobPost updateJob(@RequestBody JobPost jobPost){
        service.updateJob(jobPost);
        return service.getJob(jobPost.getPostID());
    }

    @DeleteMapping("jobPost/{postId}")
    public String deleteJob(@PathVariable int postId){
        service.deleteJob(postId);
        return "deleted";
    }

    @GetMapping("load")
    public String loadData(){

        service.load();

        return "success";
    }



}
