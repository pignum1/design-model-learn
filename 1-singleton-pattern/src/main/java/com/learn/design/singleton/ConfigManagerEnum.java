package com.learn.design.singleton;

// 线程安全，防止反序列化重新创建对象 - 最佳实践
public enum ConfigManagerEnum {
    INSTANCE;

    // 可以添加方法和属性
    public void doSomething() {
        System.out.println("Enum Singleton is doing something.");
    }
}
