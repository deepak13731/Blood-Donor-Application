package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Donor;
import com.examly.springapp.service.DonorService;

@RestController
public class ApiController {
    
    @Autowired
    private DonorService donorService;
    
    public ApiController(DonorService donorService) {
        this.donorService = donorService;
    }

    @PostMapping("/addDonor")
    public ResponseEntity<Donor> postDonor(@RequestBody Donor donor){
        try{
            return new ResponseEntity<>(donorService.addDonor(donor),HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/getAllDonors")
    public ResponseEntity<List<Donor>> getAllDonors(){
        try{
            return new ResponseEntity<>(donorService.viewAllDonors(),HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
