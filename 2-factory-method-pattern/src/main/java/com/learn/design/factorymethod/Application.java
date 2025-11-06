package com.learn.design.factorymethod;

public class Application {
    public static void main(String[] args) {
        // 使用文件日志工厂
        LoggerFactory fileFactory = new FileLoggerFactory();
        fileFactory.logMessage("This is a test message."); // 输出: File Logger: This is a test message.

        // 使用数据库日志工厂
        LoggerFactory dbFactory = new DatabaseLoggerFactory();
        dbFactory.logMessage("This is another test message."); // 输出: Database Logger: This is another test message.
    }
}
