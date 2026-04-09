package com.erdinfotech.service;

import org.springframework.scheduling.annotation.Scheduled;

import java.time.LocalDateTime;

public class CronService {

    //every second :  ******
    //every minutes : 0 0/1 ****
    //every hours : 0 0 ***
    //every day at 9:00 AM : 009 ***
    // every day at 11:30 AM : 0 30 11 ***
    //every monday 9: 00 AM : 0 0 9 * * MON
    //every Monday to Friday at 9:00 AM : 0 0 9-12* * MON-FRI
    // every Dec-31st at 12:00 AM : 0 0 0 31 12 *
   // 02-Jun at 9:00 am every year : 0 0 9 2 JUN*
   @Scheduled(cron = "0 0/1 * * * *")
   public void report() throws  Exception{
       System.out.println("report() method executed :: "+ LocalDateTime.now());
       //logic to generate report
   }
}
