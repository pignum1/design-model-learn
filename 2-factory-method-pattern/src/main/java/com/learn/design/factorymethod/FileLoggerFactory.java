package com.learn.design.factorymethod;

// 具体创建者：文件日志记录器工厂
public class FileLoggerFactory extends LoggerFactory {
    @Override
    public Logger createLogger() {
        // 创建并返回 FileLogger 实例
        return new FileLogger();
    }
}
