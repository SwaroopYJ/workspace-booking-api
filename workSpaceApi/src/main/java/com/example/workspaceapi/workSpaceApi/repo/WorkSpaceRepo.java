package com.example.workspaceapi.workSpaceApi.repo;

import com.example.workspaceapi.workSpaceApi.model.WorkSpace;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WorkSpaceRepo extends JpaRepository<WorkSpace, Integer> {
    List<WorkSpace> findByEmpId(Integer empId);
    boolean existsByEmpId(Integer empId);
}
