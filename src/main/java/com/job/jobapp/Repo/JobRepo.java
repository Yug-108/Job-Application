package com.job.jobapp.Repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.job.jobapp.Entity.Job;
import com.job.jobapp.company.Company;

@Repository
public interface JobRepo extends JpaRepository<Job, Long>{

	List<Job> findByCompanyId(Long id);
}
