package org.example;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.expression.spel.ast.PropertyOrFieldReference;
import org.springframework.stereotype.Component;

@Component
public class OrderService {


    public OrderService(){
        System.out.println("OrderService Created");
    }
    public void  placeOrder() {
      System.out.println("Order Placed");
    }
}

