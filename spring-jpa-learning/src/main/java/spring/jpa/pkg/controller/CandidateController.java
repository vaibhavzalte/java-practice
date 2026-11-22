package spring.jpa.pkg.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import spring.jpa.pkg.entity.Candidate;
import spring.jpa.pkg.service.CandidateService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/candidate")
public class CandidateController {
    private final CandidateService candidateService;

    @GetMapping("/health")
    public String getHealth(){
        return "candidate api is working";
    }

    @PostMapping("/create")
    public Candidate create(@RequestBody Candidate candidate,@RequestParam(name = "candidate-id",required = false) Long candidateId,@RequestParam(name = "job-id",required = false) Long jobId) {
        if(candidateId!=null && jobId !=null){
            return candidateService.create(candidateId,jobId);
        }
        return candidateService.create(candidate);
    }

    @GetMapping("/find-all")
    public List<Candidate> findAll(){
        return candidateService.getAllCandidates();
    }

}
