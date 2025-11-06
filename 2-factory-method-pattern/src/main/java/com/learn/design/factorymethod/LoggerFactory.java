package com.learn.design.factorymethod;

// 抽象创建者：日志记录器工厂
public abstract class LoggerFactory {
    // 核心工厂方法
    public abstract Logger createLogger();

    public void logMessage(String message) {
        Logger logger = createLogger();
        logger.log(message);
    }
}
