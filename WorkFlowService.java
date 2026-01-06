package com.dev.project.dev.project;


import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WorkFlowService {

    public static WorkFlow createworkFlow;
    @Autowired
    private WorkFlowRepositry workFlowRepo;

    public static WorkFlow createworkFlow(String name, WorkFlowTransection transection) {
        WorkFlow wf = new WorkFlow();
        wf.setName(name);
        return wf;
    }



    public WorkFlow createWorkFlow(String name, List<WorkFlowTransection> transections) {
        WorkFlow wf = new WorkFlow();
        wf.setName(name);

        for (WorkFlowTransection t : transections) {
            t.setWorkFlow(wf);
        }
        wf.setTransections(transections);
        return workFlowRepo.save (wf);
    }

    public WorkFlow getWorkFlow(String name) {
        return workFlowRepo.findByName(name).orElseThrow(()->new RuntimeException("WorkFlow not found"));
    }
}
