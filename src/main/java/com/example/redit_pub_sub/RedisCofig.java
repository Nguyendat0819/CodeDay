package com.example.redit_pub_sub; //  Đã sửa khớp với folder redit

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.listener.PatternTopic;
import org.springframework.data.redis.listener.RedisMessageListenerContainer;
import org.springframework.data.redis.listener.adapter.MessageListenerAdapter;

@Configuration // đanhs dấu class này là nơi chứa các thiết lập hệ thống
public class RedisCofig {

    @Bean
    PatternTopic topic() { // tần số/ kênh 
        return new PatternTopic("tin_tuc"); // đăng ký kênh là "tin_tuc"
    }

    // Quan trọng: Tham số phải là RedisSubcriber (không có s)
    @Bean
    MessageListenerAdapter messageListenerAdapter(RedisSubcriber sub) { // MessageListenerAdapter là bộ chuyển đổi trung gian
        // nhận sub trog file RedisSubcriber 
        // khi có tin nhắn đến gọi đúng hàm onMessage của class RedisSubcriber trong file RedisSubcriber.java
        return new MessageListenerAdapter(sub, "onMessage");
    }

    @Bean
    RedisMessageListenerContainer container(RedisConnectionFactory connectionFactory,
                                            MessageListenerAdapter listenerAdapter) {
        RedisMessageListenerContainer container = new RedisMessageListenerContainer();
        container.setConnectionFactory(connectionFactory);
        container.addMessageListener(listenerAdapter, topic());
        return container;
        //  RedisMessageListenerContainer trái tim của Subcriber 
        // RedisConnectionFactory connectionFactory là quản lý kết nối với docker redis
        // quan trong là cách đăng ký goi hàm topic() lắng nghe kênh 
    }

    @Bean
    StringRedisTemplate template(RedisConnectionFactory connectionFactory) {
        return new StringRedisTemplate(connectionFactory);
        // StringRedisTemplate  công cụ hỗ trợ gửi tin nhắn
        // tạo file này để NewsController có để @Autowired sử dụng 
    }

    // Thành phần,Vai trò thực tế
    // Topic,"Tên căn phòng (ví dụ: Phòng ""tin_tuc"")."
    // Adapter,Người thông dịch (Biết phải gọi ai khi có người gõ cửa).
    // Container,Tòa nhà (Nơi duy trì các phòng và bộ phận thông dịch hoạt động).
    // Template,Chiếc loa (Dùng để phát thông báo vào phòng).
}