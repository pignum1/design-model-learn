package com.learn.design.singleton;

// 线程安全
public class ConfigManagerEager {
    // 1. 类加载时就创建唯一实例
    private static final ConfigManagerEager INSTANCE = new ConfigManagerEager();

    // 2. 私有化构造函数
    private ConfigManagerEager() {}

    // 3. 提供全局访问点
    public static ConfigManagerEager getInstance() {
        return INSTANCE;
    }
}
