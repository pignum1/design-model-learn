---
title: 设计模式-工厂方法模式
date: 2025-10-22 10:00:00
categories:
- 算法与设计模式
- 设计模式-创建型
tags:
- Java
- 设计模式
- Creational
---

## 什么是工厂方法模式？

**工厂方法模式 (Factory Method Pattern)** 是一种创建型设计模式，它定义了一个用于创建对象的接口，但让子类决定实例化哪一个类。工厂方法使一个类的实例化延迟到其子类。

这听起来可能有点抽象，简单来说，就是将创建具体“产品”的责任从“主工厂”下放到“子工厂”中。每个“子工厂”都只负责生产一种特定的“产品”。

## 模式结构

工厂方法模式包含以下四个核心角色：

1.  **Product (抽象产品)**: 定义了工厂方法所创建的对象的接口。
2.  **ConcreteProduct (具体产品)**: 实现了抽象产品接口，是工厂方法创建的目标。
3.  **Creator (抽象创建者/工厂)**: 声明了工厂方法 `factoryMethod()`，其返回类型是 Product 接口。它也可以包含依赖于抽象产品的业务逻辑。
4.  **ConcreteCreator (具体创建者/工厂)**: 重写了工厂方法，以返回一个 ConcreteProduct 的实例。

### 结构图

下面是基于日志记录器 (`Logger`) 示例的类图，直观地展示了工厂方法模式的结构：

{% mermaid %}
%%{init: {'theme': 'neutral'}}%%
classDiagram
    direction LR

    class Logger {
        <<Interface>>
        +log(message)
    }

    class FileLogger {
        +log(message)
    }
    class DatabaseLogger {
        +log(message)
    }

    class LoggerFactory {
        <<Abstract>>
        +createLogger()$ Logger
        +logMessage(message)
    }

    class FileLoggerFactory {
        +createLogger() Logger
    }
    class DatabaseLoggerFactory {
        +createLogger() Logger
    }

    Logger <|-- FileLogger
    Logger <|-- DatabaseLogger

    LoggerFactory <|-- FileLoggerFactory
    LoggerFactory <|-- DatabaseLoggerFactory

    FileLoggerFactory ..> FileLogger : creates
    DatabaseLoggerFactory ..> DatabaseLogger : creates
{% endmermaid %}

## 代码示例

让我们通过一个具体的例子来理解：假设我们有一个日志记录器 (Logger) 的需求，我们可能需要将日志记录到文件，也可能记录到数据库。我们可以使用工厂方法模式来创建不同类型的日志记录器。

### 1. 定义抽象产品 (Product)

首先，我们定义一个 `Logger` 接口，它有一个 `log` 方法。

```java
// 抽象产品：Logger
public interface Logger {
    void log(String message);
}
```

### 2. 创建具体产品 (ConcreteProduct)

然后，我们创建两个实现了 `Logger` 接口的具体产品：`FileLogger` 和 `DatabaseLogger`。

```java
// 具体产品：文件日志记录器
public class FileLogger implements Logger {
    @Override
    public void log(String message) {
        System.out.println("File Logger: " + message);
    }
}

// 具体产品：数据库日志记录器
public class DatabaseLogger implements Logger {
    @Override
    public void log(String message) {
        System.out.println("Database Logger: " + message);
    }
}
```

### 3. 定义抽象创建者 (Creator)

接下来，我们定义一个抽象的 `LoggerFactory`，它包含一个抽象的工厂方法 `createLogger()`。

```java
// 抽象创建者：日志记录器工厂
public abstract class LoggerFactory {
    // 核心工厂方法
    public abstract Logger createLogger();

    public void logMessage(String message) {
        Logger logger = createLogger();
        logger.log(message);
    }
}
```

### 4. 创建具体创建者 (ConcreteCreator)

最后，我们创建两个具体的工厂，每个工厂负责创建一个特定的 `Logger`。

```java
// 具体创建者：文件日志记录器工厂
public class FileLoggerFactory extends LoggerFactory {
    @Override
    public Logger createLogger() {
        // 创建并返回 FileLogger 实例
        return new FileLogger();
    }
}

// 具体创建者：数据库日志记录器工厂
public class DatabaseLoggerFactory extends LoggerFactory {
    @Override
    public Logger createLogger() {
        // 创建并返回 DatabaseLogger 实例
        return new DatabaseLogger();
    }
}
```

### 如何使用？

客户端代码可以根据需要选择使用哪个工厂，从而获得对应的产品，而无需关心产品的具体创建过程。

```java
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
```

## 优缺点

### 优点

1.  **开闭原则 (Open/Closed Principle)**: 如果需要添加新的产品（例如，`EventViewerLogger`），只需创建一个新的具体产品类和一个新的具体工厂类即可，无需修改现有代码。
2.  **单一职责原则 (Single Responsibility Principle)**: 将产品创建代码从业务逻辑代码中分离出来，放在专门的工厂类中。
3.  **松耦合**: 客户端代码只依赖于抽象的产品和创建者接口，与具体实现解耦。

### 缺点

1.  **代码复杂度增加**: 每增加一个产品，就需要额外增加一个具体产品类和一个具体工厂类，导致类的数量成倍增加。

## 适用场景

1.  当一个类不知道它所必须创建的对象的类时。
2.  当一个类希望由它的子类来指定它所创建的对象时。
3.  当类将创建对象的职责委托给多个帮助子类中的某一个，并且你希望将哪一个帮助子类是代理者这一信息局部化的时候。

---

工厂方法模式是简单工厂模式（非 GoF 设计模式）的进一步抽象和推广，它解决了简单工厂不符合开闭原则的问题。
