package com.testlc;

import com.hankcs.hanlp.restful.HanLPClient;
import com.testlc.service.UserService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.IOException;

@SpringBootApplication
public class TestlcApplication {

    public static void main(String[] args) throws IOException {
        SpringApplication.run(TestlcApplication.class, args);
//        HanLPClient HanLP = new HanLPClient("https://www.hanlp.com/api",  "zh"); // auth不填则匿名，zh中文，mul多语种
//        HanLP.parse("2021年HanLPv2.1为生产环境带来次世代最先进的多语种NLP技术。阿婆主来到北京立方庭参观自然语义科技公司。");
        UserService userService = new UserService();
        System.out.println(userService.countPalindrome("aba"));
    }

}
