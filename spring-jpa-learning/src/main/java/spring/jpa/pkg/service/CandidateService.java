package spring.jpa.pkg.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import spring.jpa.pkg.entity.Candidate;
import spring.jpa.pkg.entity.Job;
import spring.jpa.pkg.repository.CandidateRepository;
import spring.jpa.pkg.repository.JobRepository;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CandidateService {

    private final CandidateRepository candidateRepository;
    private final JobRepository jobRepository;

    // 1. Create candidate with and without job
    @Transactional
    public Candidate create(Candidate candidate) {
//        for(Job job:candidate.getJobs()){
//            job.setCandidates(List.of(candidate));
//        }
//        List.of gives  Creates an immutable list. You cannot add or remove elements after creation.
        for (Job job : candidate.getJobs()) {
            job.setCandidates(new ArrayList<>());
            job.getCandidates().add(candidate);
        }
        return candidateRepository.save(candidate);
    }

    // 2. Create candidate with candidate id and  job id
    public Candidate create(Long candidateId, Long jobId) {
        Candidate candidate = candidateRepository.findById(candidateId).orElseThrow(() -> new RuntimeException("Candidate not found with id " + candidateId));
        Job job = jobRepository.findById(jobId).orElseThrow(() -> new RuntimeException("Job not found with id " + jobId));
        if (!candidate.getJobs().contains(job)) {
            candidate.getJobs().add(job);
            job.getCandidates().add(candidate);
        }
//        it will save because of dirty checking
        return candidate;
    }

    // 3. Get all candidates
    public List<Candidate> getAllCandidates() {
        return candidateRepository.findAll();
    }

    // 4. Get candidate by ID
    public Candidate getById(Long id) {
        return candidateRepository.findById(id).orElse(null);
    }

    // 5. Get all jobs of a candidate
    public List<Job> getByCandidateId(Long id) {
        Candidate candidate = candidateRepository.findById(id).orElseThrow(() -> new RuntimeException("candidate"));
        return candidate.getJobs();
    }

    // 6. Apply candidate to existing job
    @Transactional
    public Candidate applyCandidate(Long jobId, Candidate candidate) {
        Job job = jobRepository.findById(jobId).orElseThrow(() -> new RuntimeException("Job not found with id" + jobId));
        candidate.getJobs().add(job);
        return candidateRepository.save(candidate);
    }

    // 7. Delete candidate
//    What happens?
//    Candidate remains in the Candidate table.
//    Job remains in the Job table.
//    Only the relationship is removed from candidate_job.
    @Transactional
    public Candidate removeCandidateFromJob(Long candidateId, Long jobId) {
        Candidate candidate = candidateRepository.findById(candidateId).orElseThrow(() -> new RuntimeException("Candidate not found"));

        Job job = jobRepository.findById(jobId).orElseThrow(() -> new RuntimeException("Job not found"));
        candidate.getJobs().remove(job);
        job.getCandidates().remove(candidate);

        return candidate;
    }

    //    Delete a Job completely
//  What happens?
//  Job is deleted.
//  Related entries in candidate_job are removed.
//  Candidates remain in the Candidate table
    @Transactional
    public void deleteJob(Long jobId) {

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));
        for (Candidate candidate : job.getCandidates()) {
            candidate.getJobs().remove(job);
        }
        job.getCandidates().clear();
        jobRepository.delete(job);
    }

//    Delete a Candidate completely
//    What happens?
//    Candidate is deleted.
//    Related entries in candidate_job are removed.
//    Jobs remain in the Job table.
    @Transactional
    public void deleteCandidate(Long candidateId) {
        Candidate candidate = candidateRepository.findById(candidateId)
                .orElseThrow(() -> new RuntimeException("Candidate not found"));
        for (Job job : candidate.getJobs()) {
            job.getCandidates().remove(candidate);
        }
        candidate.getJobs().clear();
        candidateRepository.delete(candidate);
    }
}