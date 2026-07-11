package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Donor;
import com.examly.springapp.repository.DonorRepository;

@Service
public class DonorService {
    
    @Autowired
    private DonorRepository donorRepository;

    public DonorService(DonorRepository donorRepository){
        this.donorRepository=donorRepository;
    }

    public Donor addDonor(Donor donor){
        return donorRepository.save(donor);
    }

    public List<Donor> viewAllDonors(){
        return donorRepository.findAll();
    }
}
