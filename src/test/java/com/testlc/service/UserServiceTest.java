package com.testlc.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(classes = UserService.class)
public class UserServiceTest {

    @Autowired
    private UserService userService;

    @Test
    public void testAdd() {
        int result = userService.add(1, 2);
        Assertions.assertEquals(3, result, "The addition result should be 3");
    }

    @ParameterizedTest
    @CsvSource({
            "'Mr John Smith                     ', 13, 'Mr%20John%20Smith'",
            "'Hello World      ', 11, 'Hello%20World'",
            "'Java Test Frameworks     ', 20, 'Java%20Test%20Frameworks'"
    })
    public void testURL(){
        String str = "Mr John Smith                     ";
        int strLen = 13;
        String res = userService.exchangeURL(str, strLen);
        Assertions.assertEquals("Mr%20John%20Smith", res);
    }

    @ParameterizedTest
    @CsvSource({
            "'Tact Coa', true", // 回文排列："taco cat"
            "'racecar', true", // 本身是回文
            "'hello', false", // 无法排列成回文
            "'aabbcc', true", // 可以排列成 "abc cba"
            "'aabbccd', true", // 可以排列成 "abcdcba"
            "'abcde', false", // 多个字符频率为奇数
            "'a man a plan a canal panama', true", // 可排列成回文（忽略大小写和空格）
            "'abcdabcdabcd', false", // 无法排列成回文（3个a/b/c/d）
            "'a', true", // 单字符是回文
            "'aa', true", // 双字符回文
            "'aaa', true", // 单个奇数字符仍是回文
            "'aaaa', true", // 所有字符成对
            "'aaaab', false", // 两个奇数字符
            "'aabbccdde', true", // 只有一个奇数字符 "e"
            "'abcdef', false", // 每个字符仅出现一次
            "'', true" // 空字符串是回文
    })

    public void testPalidrome(){
        String str = "Mr John Smith                     ";
        int strLen = 13;
        String res = userService.exchangeURL(str, strLen);
        Assertions.assertEquals("Mr%20John%20Smith", res);
    }
}
