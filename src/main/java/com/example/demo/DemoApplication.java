// DemoApplication.java
package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}//整个文件都是springboot的配置，包括启动类、配置文件、依赖等。是springboot的入口。
//这个类是springboot的启动类,启动类是springboot项目的入口，也是程序的入口。他负责启动整个应用程序。