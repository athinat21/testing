package com.testing.fundamental.advanced;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    public void setUp(){
        calculator = new Calculator();
    }

    @Test
    public void testAddition(){
        //given
        double num1 = 5.0;
        double num2 = 3.0;
        //Calculator calculator = new Calculator();

        //when
       double result =  calculator.add(num1, num2);
        //then

        //assertEquals(8.0,result);
        assertThat(result).isEqualTo(8.0);

    }


    @Test
    public void testSubstraction(){
        //given
        double num1 = 5.0;
        double num2 = 3.0;
        //Calculator calculator = new Calculator();
        //when
        double result =  calculator.substract(num1, num2);
        //then
        assertEquals(2.0,result);

    }

}
