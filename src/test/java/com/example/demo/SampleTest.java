package com.example.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

// @Testを記述した適当なテストメソッド、アサーションを記述
public class SampleTest {

    @Test
    void SampleMethodTest(){
        // 意図：1 + 1 の計算結果が、期待通り「２」になるかを検証する
        assertEquals(2, 1 + 1);
    }
}
