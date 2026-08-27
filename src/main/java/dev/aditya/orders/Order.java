package dev.aditya.orders;
public record Order(long id,String customer,String product,int quantity,String status) {}