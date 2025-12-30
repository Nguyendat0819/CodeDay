
package com.example.redit_pub_sub; // ⚠️ Đã sửa khớp với folder redit của bạn

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NewsController {

    @Autowired // tự động tìm đến template
    private StringRedisTemplate template;
    // StringRedisTemplate là nó chuyên dùng để gửi/nhận dữ liệu dạng chữ (String) cho dễ đọc.

    @GetMapping("/publish") // thông qua địa chỉ trang url publish
    public String publish(@RequestParam String message) {
        template.convertAndSend("tin_tuc", message); // gửi tin nhắn qua kênh
        return "Đã gửi: " + message;
    }

    // convertAndSend: Hàm thực hiện chức năng PUBLISH(phát thanh)
    // "tin tuc"  đây là kênh
    // message là nội dung gửi
    // http:localhost:8080//publish?message=...
}