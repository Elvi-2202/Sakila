package com.hitema.sakila.controllers;

import com.hitema.sakila.ServerStartUp;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;


@RestController
    @RequestMapping()
public class CheckController {

    private static final Logger log  = LoggerFactory.getLogger(CheckController.class);
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH.mm.ss.SSS");

    private final ServerStartUp startUp;

    public CheckController(ServerStartUp startUp) {
        this.startUp = startUp;
    }

    @GetMapping({"", "/", "/check"} )
    public String check() {
        log.debug("Check controller called");
        LocalDateTime now = LocalDateTime.now();
        var startUpTime = startUp.getStartUpTime();
//        var hours = startUpTime.until(now, ChronoUnit.HOURS);
//        var minutes =startUpTime.until(now, ChronoUnit.MINUTES);
        var seconds = startUpTime.until(now, ChronoUnit.SECONDS);
        var hours = seconds > 3600 ? seconds/3600 : 0;
        var minutes = hours > 0 ? (seconds % 3600)/60 : seconds/60;
        seconds = seconds % 60;
        var uptime = hours+"h "+minutes+"m "+seconds+"s";

        return "<title>Server Status</title>\n" +
                " <style>\n" +
                "        body {\n" +
                "            font-family: 'Segoe UI', sans-serif;\n" +
                "            background-color: #f0f0f0;\n" +
                "        }\n" +
                "        .card {\n" +
                "            "+
                "            width: 400px;\n" +
                "            margin: 100px auto;\n" +
                "            padding: 25px;\n" +
                "            background-color: #ffffff;\n" +
                "            border-radius: 12px;\n" +
                "            border: 2px solid #333;\n" +
                "            box-shadow: 0 0 15px rgba(0,0,0,0.1);\n" +
                "        }\n" +
                "</style>\n" +
                "<body>\n" +
                "<div class=\"card\">\n" +
                "    <h2 style='text-align:center'>Server UP ✅</h2>\n" +
                "    <div><span style=\"display: inline-block;width:10em;\">Démarrage du serveur </span><span>: "+startUp.getStartUpTime().format(DATE_TIME_FORMATTER)+"</span></div>\n" +
                "    <div><span style=\"display: inline-block;width:10em;\">Heure actuelle </span><span>: "+now.format(DATE_TIME_FORMATTER)+"</span></div>\n" +
                "    <div><span style=\"display: inline-block;width:10em;\">Uptime </span><span>: "+uptime+"</span></div>\n" +
                "</div>\n" +
                "</body>\n" +
                "</html>";

    }

}
