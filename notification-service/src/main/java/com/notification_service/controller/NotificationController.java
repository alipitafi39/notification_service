package com.notification_service.controller;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.notification_service.dto.NotificationRequestDto;

@RestController
@RequestMapping("/notifications")
public class NotificationController {
	
	private static final Logger logger = LogManager.getLogger(NotificationController.class);
	
    @PostMapping("/send")
    public ResponseEntity<String> sendNotification(@RequestBody NotificationRequestDto request) {
        
    	String message=" Notification sent successfully to : " + request.getEmail();
    	
        logger.info(" ============ Request Recieved ================");
        logger.info(" ============ Request Payload " + request.toString() + " ================");
        
        logger.info(" ============ Api Response " + message + " ================");
        
        return ResponseEntity.ok(message);
    }    
}
