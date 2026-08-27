package dev.aditya.orders;
import org.junit.jupiter.api.Test; import static org.junit.jupiter.api.Assertions.*;
class OrderControllerTest {@Test void createsOrderWithReceivedStatus(){OrderController c=new OrderController();Order o=c.create(new OrderController.NewOrderRequest("Alex","Keyboard",2));assertEquals("RECEIVED",o.status());assertEquals(2,o.quantity());}}