package com.example.workspaceapi.workSpaceApi.service.workspaceimpl;

import com.example.workspaceapi.workSpaceApi.model.WorkSpace;
import com.example.workspaceapi.workSpaceApi.repo.WorkSpaceRepo;
import com.example.workspaceapi.workSpaceApi.service.WorkSpaceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.support.ManagedProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;
import tools.jackson.databind.ObjectMapper;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;

@Service
public class WorkSpaceImpl implements WorkSpaceService {

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private WorkSpaceRepo workSpaceRepo;


    @Override
    public ResponseEntity<Object> postData(WorkSpace workSpace) {
        if(workSpaceRepo.existsByEmpId(workSpace.getEmpId())){
            return ResponseEntity.badRequest().build();
        }
        WorkSpace save = workSpaceRepo.save(workSpace);

        return ResponseEntity.status(HttpStatus.CREATED).body(save);
    }

    @Override
    public ResponseEntity<Object> getData() {
        List<WorkSpace> data = workSpaceRepo.findAll();
        if(data.isEmpty()){
            return ResponseEntity.badRequest().body("No data found!");
        }
        return ResponseEntity.ok(data);
    }

    @Override
    public ResponseEntity<Object> getHistoryByEmpId(Integer empId) {
        List<WorkSpace> data = workSpaceRepo.findByEmpId(empId);
        if(data.isEmpty()){
            return ResponseEntity.badRequest().body("Record not found!");
        }
        return ResponseEntity.ok(data);
    }

    @Override
    public ResponseEntity<Object> updateBookingDate(Integer id, Map<String, Object> fields) {
        WorkSpace data = workSpaceRepo.findById(id).orElse(null);
        if(data == null){
            return ResponseEntity.badRequest().body("Record not found with id: " + id);
        }
        fields.forEach((k,v) -> {
            Field field = ReflectionUtils.findField(WorkSpace.class, k);

            if(field!=null){
                field.setAccessible(true);

                Object convertedValue = objectMapper.convertValue(v, field.getType());
                ReflectionUtils.setField(field, data, convertedValue);

            }
        });
        WorkSpace save = workSpaceRepo.save(data);
        return ResponseEntity.ok(save);
    }

    @Override
    public ResponseEntity<Object> deleteWorkSpace(Integer id) {
        WorkSpace data = workSpaceRepo.findById(id).orElse(null);
        if(data == null){
            return ResponseEntity.badRequest().body("Record not found with id: " + id);
        }
        workSpaceRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
