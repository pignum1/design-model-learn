package com.learn.design.factorymethod;

// 具体创建者：数据库日志记录器工厂
public class DatabaseLoggerFactory extends LoggerFactory {
    @Override
    public Logger createLogger() {
        // 创建并返回 DatabaseLogger 实例
        return new DatabaseLogger();
    }
}
