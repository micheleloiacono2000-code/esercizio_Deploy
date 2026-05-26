package com.example.esercizio_Deploy;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;

@RestController

public class DeployController {

    @GetMapping()
    public int name(){
        Random random = new Random();
        int x = random.nextInt(100);
        int y = random.nextInt(100);
        System.out.println(x + " " + y);
        return  x + y ;
    }

}
