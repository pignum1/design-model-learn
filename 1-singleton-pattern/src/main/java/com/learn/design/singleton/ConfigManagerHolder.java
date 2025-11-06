package com.learn.design.singleton;

// 线程安全，懒加载，实现简单 - 推荐使用
public class ConfigManagerHolder {
    private ConfigManagerHolder() {}

    // 静态内部类
    private static class SingletonHolder {
        private static final ConfigManagerHolder INSTANCE = new ConfigManagerHolder();
    }

    public static ConfigManagerHolder getInstance() {
        // 只有在调用 getInstance() 时，SingletonHolder 才会被加载，从而创建实例
        return SingletonHolder.INSTANCE;
    }
}
