package com.example.workspaceapi.workSpaceApi.controller;


import com.example.workspaceapi.workSpaceApi.model.WorkSpace;
import com.example.workspaceapi.workSpaceApi.service.WorkSpaceService;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class WorkSpaceController {
    @Autowired
    private WorkSpaceService service;

    @PostMapping("/workspace/add")
    public ResponseEntity<Object> postData(@RequestBody WorkSpace workSpace){
        return service.postData(workSpace);
    }

    @GetMapping("/workspace/get")
    public ResponseEntity<Object> getData(){
        return service.getData();
    }

    @GetMapping("/workspace/employee/get")
    public ResponseEntity<Object> getHistoryByEmpId(@RequestParam Integer empId){
        return service.getHistoryByEmpId(empId);
    }

    @PatchMapping("/workspace/patch/{id}")
    public ResponseEntity<Object> updateDate(@PathVariable Integer id, @RequestBody Map<String, Object> fields){
        return service.updateBookingDate(id, fields);
    }

    @DeleteMapping("/workspace/delete/{id}")
    public ResponseEntity<Object> deleteById(@PathVariable Integer id){
        return service.deleteWorkSpace(id);
    }

}
