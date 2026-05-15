package com.ygo.organizer.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.ygo.organizer.entities.Binder;
import com.ygo.organizer.repos.BinderRepo;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;


@RestController
public class BinderController {

    private final BinderRepo binderRepo;

    public BinderController(BinderRepo binderRepo) {
        this.binderRepo = binderRepo;
    }

    @GetMapping("/binders")
    public List<Binder> getMethodName() {
        return this.binderRepo.findAll();
    }
    

}
