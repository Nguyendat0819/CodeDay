package com.example.redit_pub_sub;

import org.springframework.stereotype.Service;

@Service
public class CalculatorServiceImpl implements ICalculatorService {
    @Override
    public int add(int a, int b) {
        return a + b;
    }

    @Override
    public String getWelcomeMessage(String name){
        return "welcome" + name +"đã đến với hệ thống JSON-RPC!";
    }


}
