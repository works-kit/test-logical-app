package com.multibahana.testlogical;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.stream.IntStream;

@SpringBootTest
@Slf4j
public class FizzBuzzOneTest {

    @Test
    void testFizzBuzzIntStream() {
        IntStream.rangeClosed(1, 100)
                .mapToObj(i ->
                        i % 15 == 0 ? "FizzBuzz" :
                                i % 3 == 0 ? "Fizz" :
                                        i % 5 == 0 ? "Buzz" :
                                                String.valueOf(i)
                )
                .forEach(System.out::println);
    }

    @Test
    void testFizzBuzzForLoop() {
        for (int i = 1; i <= 100 ; i++) {
            if (i % 15 == 0){
                log.info("Fizz Buzz", i);
            }else if (i % 3 == 0){
                log.info("Fizz", i);
            }else if (i % 5 == 0){
                log.info("Buzz", i);
            }else {
                log.info(String.valueOf(i));
            }
        }
    }

    @Test
    void testFizzBuzzWhile() {
        int i = 1;
        while (i <= 100){

            if (i % 15 == 0){
                Assertions.assertEquals(0, i % 15);
                log.info("Fizz Buzz");
            } else if (i % 3 == 0) {
                Assertions.assertEquals(0, i % 3);
                log.info("Fizz");
            } else if (i % 5 == 0) {
                Assertions.assertEquals(0, i % 5);
                log.info("Buzz");
            }else {
                log.info(String.valueOf(i));
            }
            i++;
        }
    }
}
