package com.example.redit_pub_sub;

import java.util.List;

public class JsonRpcRequest {
    private String jsonrpc;
    private String method;
    private List<Object> params;
    private int id;

    // Getters và Setters (Quan trọng để Spring đọc được dữ liệu)
    public String getJsonrpc() { return jsonrpc; }
    public String getMethod() { return method; }
    public List<Object> getParams() { return params; }
    public int getId() { return id; }
}