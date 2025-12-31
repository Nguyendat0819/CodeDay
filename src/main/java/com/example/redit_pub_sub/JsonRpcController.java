package com.example.redit_pub_sub;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class JsonRpcController {

    private final CalculatorServiceImpl calculatorService;

    public JsonRpcController(CalculatorServiceImpl calculatorService) {
        this.calculatorService = calculatorService;
    }

    @PostMapping("/api/jsonrpc")
    public JsonRpcResponse handleRequest(@RequestBody JsonRpcRequest request) {
        Object result = null;

        // Tự động điều hướng (Routing) dựa trên tên method trong JSON
        if ("add".equals(request.getMethod())) {
            int a = (int) request.getParams().get(0);
            int b = (int) request.getParams().get(1);
            result = calculatorService.add(a, b);
        } 
        else if ("getWelcomeMessage".equals(request.getMethod())) {
            String name = (String) request.getParams().get(0);
            result = calculatorService.getWelcomeMessage(name);
        }

        return new JsonRpcResponse(result, request.getId());
    }
}