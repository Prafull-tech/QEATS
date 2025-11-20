package com.crio.qeats.controller;

import lombok.Getter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Getter
public class Greeting {

    private Long id;
    private String messeage;

    public Greeting(Long id, String messeage){
        this.id = id;
        this.messeage = messeage;
    }
    
}
