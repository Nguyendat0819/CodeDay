package com.example.redit_pub_sub;

public class JsonRpcResponse {
    private String jsonrpc = "2.0";
    private Object result;
    private int id;

    public JsonRpcResponse(Object result, int id) {
        this.result = result;
        this.id = id;
    }
    // Getters
    public String getJsonrpc() { return jsonrpc; }
    public Object getResult() { return result; }
    public int getId() { return id; }
}