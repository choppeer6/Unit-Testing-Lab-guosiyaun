软件测试实验报告：单元测试实验

**姓名**：郭思媛\
**学号**：092301207\
**日期**：2026年4月9日\
**实验名称**：单元测试

一、 实验目标

1.  掌握基于 **JUnit** 和 **TestNG** 框架对 Java
    类中方法开展单元测试的方法。

2.  能够针对单一类方法编写测试用例，并掌握将多个单元测试组装为测试集（Test
    Suite）运行的技术。

3.  通过对比手动驱动测试与自动化框架测试，理解 JUnit
    等框架在自动化、断言校验及测试组织方面的必要性。

4.  掌握 **TestNG** 的参数化测试特性，理解其在复杂测试场景下的优势。

二、 实验内容与要求

5.  **待测对象选择**：选择 [Apache Commons CSV]{.underline} 库中的
    [CSVParser]{.underline} 类作为待测对象，将其源码导入项目工程。

6.  **缺陷注入**：在 [CSVParser]{.underline}
    源码中注入一个不影响编译的逻辑缺陷（例如计数器差一错误）。

7.  **手动单元测试**：编写不依赖框架的 [main()]{.underline}
    方法，手动驱动并校验至少3个关键方法。

8.  **JUnit 自动化测试**：使用 JUnit 4
    构造测试用例并运行，组装测试集实现批量运行。

9.  **TestNG 参数化测试**：利用 TestNG 实现输入数据参数化的单元测试。

10. **对比分析**：讨论不同测试方法的优缺点。

三、 实验环境

- **操作系统**：Windows 10 / 11

- **开发环境**：IntelliJ IDEA 2025.1

- **Java 版本**：JDK 1.8

- **构建工具**：Maven 3.9.10

- **测试框架**：JUnit 4.13.1, TestNG 7.4.0

- **依赖库**：Apache Commons CSV 1.8

四、 缺陷注入方案设计

为了验证单元测试的有效性，我在 [CSVParser.java]{.underline}
源码中注入了一个典型的**逻辑计数缺陷**。

4.1. 缺陷注入点

修改 [getRecordNumber()]{.underline} 方法，使其返回的记录数比实际多 1。

**修改后的代码片段：**

> public long getRecordNumber() {
>
> // 缺陷注入：故意让返回的记录数比实际多 1 (差一错误)
>
> return this.recordNumber + 1;
>
> }

4.2. 缺陷分析

该缺陷属于"差一错误"（Off-by-one
error），在实际开发中非常隐蔽。如果系统依赖该行数进行后续逻辑判断（如分页、数据对齐），将导致严重的业务错误。

五、 实验步骤与过程

5.1. 准备测试数据 ([subject.csv]{.underline})

创建包含表头和 3 条数据的测试文件：

> id,name,credit
>
> 1,Alice,100
>
> 2,Bob,200
>
> 3,Charlie,300

5.2. 手动驱动测试 (Manual Test)

编写 [ManualCSVParserTest.java]{.underline}，手动调用方法并打印结果。

![](media/image1.png){width="6.268055555555556in"
height="2.379861111111111in"}

![](media/image2.png){width="6.268055555555556in"
height="2.8055555555555554in"}

**实验发现：** 在手动测试中，我发现必须先调用 [getRecords()]{.underline}
读完所有数据，解析器才会走到文件末尾，此时
[getRecordNumber()]{.underline} 才会返回正确的总数。此外，必须配置
[.withSkipHeaderRecord()]{.underline} 否则会将表头误读为数据。

5.3. JUnit 自动化测试

编写 [CSVParserJUnitTest.java]{.underline}，利用 [\@Before]{.underline}
准备环境，[\@Test]{.underline} 编写断言。

**核心测试逻辑：**

> \@Test
>
> public void testGetRecordNumber() throws IOException {
>
> csvParser.getRecords(); // 强迫解析器读完全部数据
>
> assertEquals(\"记录数应该为3\", 3, csvParser.getRecordNumber());
>
> }

![](media/image3.png){width="6.268055555555556in"
height="2.0319444444444446in"}

![](media/image4.png){width="6.268055555555556in"
height="1.7284722222222222in"}

5.4. TestNG 参数化测试

编写 [CSVParserTestNGTest.java]{.underline}，通过
[testng.xml]{.underline} 传入不同的 CSV 文件路径和期望行数。

**参数化配置 ([testng.xml]{.underline})：**

> \<test name=\"Test with custom file parameters\"\>
>
> \<parameter name=\"customFilePath\"
> value=\"src/main/resources/subject2.csv\"/\>
>
> \<parameter name=\"expectedRecordCount\" value=\"2\"/\>
>
> \<classes\>
>
> \<class name=\"org.apache.commons.csv.CSVParserTestNGTest\" /\>
>
> \</classes\>
>
> \</test\>

![](media/image5.png){width="6.268055555555556in"
height="1.7340277777777777in"}

![](media/image6.png){width="6.268055555555556in"
height="2.3430555555555554in"}

六、 实验结果分析与对比

  ----------------------------------------------------------------------------------------------------------------------------------------
  测试方法     优点                                                             缺点
  ------------ ---------------------------------------------------------------- ----------------------------------------------------------
  **手动测试   简单直接，无需额外框架，适合极小规模快速验证。                   校验全靠肉眼观察，无法自动对比结果，难以维护和重复运行。
  (main)**                                                                      

  **JUnit      自动化断言（Assert），支持测试集批量运行，报告清晰。             学习成本略高于 main 方法，参数化支持相对较弱（JUnit 4）。
  框架**                                                                        

  **TestNG     功能更强大，原生支持复杂的参数化测试，适合大规模数据驱动测试。   配置相对复杂（需 XML 文件或 DataProvider）。
  框架**                                                                        
  ----------------------------------------------------------------------------------------------------------------------------------------

七、 实验总结与体会

通过本次单元测试实验，我深刻体会到了以下几点：

11. **测试的纠偏作用**：在实验初期，由于未正确配置
    [SkipHeaderRecord]{.underline}，测试结果出现了偏差。通过单元测试的报错，我快速定位并修正了逻辑，这体现了测试在开发早期的价值。

12. **框架的优越性**：相比手动打印结果，JUnit
    的断言机制让测试变得"非黑即白"，极大地提高了校验效率。

13. **参数化的重要性**：TestNG
    的参数化功能让我意识到，优秀的测试代码应该是数据与逻辑分离的，这为处理大规模、多场景的测试任务提供了可能。

14. **对流式解析的理解**：在测试 [CSVParser]{.underline}
    过程中，我理解了流式解析器位置状态对 [getRecordNumber()]{.underline}
    返回值的影响，学会了如何根据对象内部状态编写稳健的测试用例。
