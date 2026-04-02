package com.tp.tp.Service;


import com.tp.tp.Model.InternApplicant;
import com.tp.tp.Repository.InternApplicantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InternApplicantService {

    @Autowired
    private InternApplicantRepository internApplicantRepository;

    public List<InternApplicant> getAllApplicants(){
        return internApplicantRepository.findAll();
    }
}
