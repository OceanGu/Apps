package org.example;

import org.junit.jupiter.api.Test;

public class Main {
    @Test
    public  void  test(){
        proxy proxy = new proxy(new CalculatorImpl());
        Calculator calculator = (Calculator) proxy.getProxy();
        calculator.div(2, 4)
    }
}