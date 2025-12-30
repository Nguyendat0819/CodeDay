package com.example.redit_pub_sub; 
// subcriber là nhận tin nhắn
import org.springframework.stereotype.Service;

@Service
public class RedisSubcriber { 
    public void onMessage(String message) {
        // message là nội dung tin nhắn
        System.out.println(" [NHẬN TIN]: " + message); // nhận tin nhắn
    }
}