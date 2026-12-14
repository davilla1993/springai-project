package com.gfolly.springai;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class OrderTools {

    private final Map<String, String> orders = Map.of(
            "1-1001", "Wireless Headphones, $25.99, SHIPPED, Not delivered",
            "1-1002", "iPhone 16 Pro Max, $250.95, DELIVERED, 10 years ago",
            "1-1003", "Samsung Galaxy S25 Ultra, $899.99, PROCESSING, Payment confirmed",
            "1-1004", "MacBook Pro M4, $1,999.00, SHIPPED, In transit",
            "1-1005", "Apple Watch Series 10, $399.99, PENDING, Awaiting payment",
            "1-1006", "Sony WH-1000XM5, $299.99, DELIVERED, Delivered yesterday",
            "1-1007", "Dell XPS 15, $1,499.99, CANCELLED, Cancelled by customer",
            "1-1008", "iPad Pro M4, $999.00, SHIPPED, Out for delivery",
            "1-1009", "Logitech MX Master 3S, $99.99, PROCESSING, Preparing for shipment",
            "1-1010", "Samsung 65-inch OLED TV, $1,299.99, DELIVERED, Delivered 3 days ago"
        );


    @Tool(description = "Look up an order by its ID for example 1-1001 and return the product, " +
            "price and status")
    public String lookUpOrder(@ToolParam(description = "The order ID for example 1-1001") String orderId){
        return orders.getOrDefault(orderId.trim().toUpperCase(), "No order ID" + orderId);
    }
}
