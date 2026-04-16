package org.apache.commons.csv;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

// @RunWith：告诉JUnit用什么方式运行这个类
// @SuiteClasses：指定要运行哪些测试类
@RunWith(Suite.class)
@Suite.SuiteClasses({
        CSVParserJUnitTest.class
        // 如果你还有其他JUnit测试类，可以在这里添加，用逗号隔开
        // 例如：AnotherJUnitTest.class
})
public class AllJUnitTests {
    // 这个类本身不需要写任何代码，它只是一个测试的“入口”
}