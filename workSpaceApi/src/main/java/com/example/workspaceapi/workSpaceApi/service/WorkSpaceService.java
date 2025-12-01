package com.example.workspaceapi.workSpaceApi.service;

import com.example.workspaceapi.workSpaceApi.model.WorkSpace;
import org.springframework.http.ResponseEntity;

import java.util.Map;

public interface WorkSpaceService {

    public ResponseEntity<Object> postData(WorkSpace workSpace);

    public ResponseEntity<Object> getData();

    public ResponseEntity<Object> getHistoryByEmpId(Integer empId);

    public ResponseEntity<Object> updateBookingDate(Integer id, Map<String, Object> fields);

    public ResponseEntity<Object> deleteWorkSpace(Integer id);

}
