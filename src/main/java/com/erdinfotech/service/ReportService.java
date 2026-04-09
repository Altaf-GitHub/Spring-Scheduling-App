package com.erdinfotech.service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ReportService {

  /*  @Scheduled(fixedRate = 1000)
    public void  report() throws InterruptedException {

        System.out.println("report() :: "+ LocalDateTime.now());

        //logic to generate report //we cna write logic here whatever we want
        Thread.sleep(2000l);
    }*/

    @Scheduled(fixedDelay = 4000)
    public void  report() throws InterruptedException {

        System.out.println("report() :: "+ LocalDateTime.now());

        //logic to generate report //we cna write logic here whatever we want
        Thread.sleep(2000l);
    }



}
