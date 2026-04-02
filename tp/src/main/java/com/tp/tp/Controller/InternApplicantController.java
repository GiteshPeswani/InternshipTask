package com.tp.tp.Controller;


import com.tp.tp.Service.InternApplicantService;
import com.tp.tp.Model.InternApplicant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/applicants")
public class InternApplicantController {
    @Autowired
    private InternApplicantService internApplicantService;

    @GetMapping
    public List<InternApplicant> getAllApplicants(){
        List<InternApplicant> list = internApplicantService.getAllApplicants();
        System.out.println(list);
        return list;
    }
}
