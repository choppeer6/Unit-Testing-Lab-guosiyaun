package org.apache.commons.csv;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotNull;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import java.util.List;

public class CSVParserTestNGTest {
    private CSVParser csvParser;
    private Reader fileReader;
    private String defaultFilePath = "src/main/resources/subject.csv";
    private String[] headers = new String[]{"id", "name", "credit"};

    // @BeforeMethod：在每个测试方法运行前都会执行一次
    @BeforeMethod
    public void setUp() throws Exception {
        System.out.println("--- TestNG setUp: 准备测试环境 ---");
        CSVFormat formatter = CSVFormat.DEFAULT.withHeader(headers).withSkipHeaderRecord(true);
        Charset charset = Charset.forName("GBK");
        fileReader = new InputStreamReader(new FileInputStream(new File(defaultFilePath)), charset);
        csvParser = CSVParser.parse(fileReader, formatter);
    }

    // @AfterMethod：在每个测试方法运行后都会执行一次
    @AfterMethod
    public void tearDown() throws Exception {
        System.out.println("--- TestNG tearDown: 清理测试环境 ---");
        if (csvParser != null) {
            csvParser.close();
        }
        if (fileReader != null) {
            fileReader.close();
        }
    }

    // @Test：标记这是一个测试方法
    @Test
    public void testGetRecordNumber() throws IOException {
        System.out.println("运行 TestNG 测试: testGetRecordNumber");
        // 先读取记录，getRecordNumber() 才会更新
        csvParser.getRecords();
        assertEquals(csvParser.getRecordNumber(), 3, "记录数应该为3");
    }

    @Test
    public void testGetRecordsSize() throws IOException {
        System.out.println("运行 TestNG 测试: testGetRecordsSize");
        List<CSVRecord> records = csvParser.getRecords();
        assertNotNull(records, "记录列表不应该为空");
        assertFalse(records.isEmpty(), "记录列表不应该为空");
        assertEquals(records.size(), 3, "记录列表大小应该为3");
    }

    // 这是一个参数化测试的例子，但为了简化，我们暂时不使用@DataProvider
    // 而是通过testng.xml来传递参数
    @Parameters({"customFilePath", "expectedRecordCount"})
    @Test
    public void testWithCustomFile(@Optional("src/main/resources/subject.csv") String customFilePath, @Optional("3") int expectedRecordCount) throws Exception {
        System.out.println("运行 TestNG 参数化测试: testWithCustomFile, 文件: " + customFilePath + ", 期望记录数: " + expectedRecordCount);
        // 关闭当前parser，用新参数重新初始化
        if (csvParser != null) csvParser.close();
        if (fileReader != null) fileReader.close();

        CSVFormat formatter = CSVFormat.DEFAULT.withHeader(headers).withSkipHeaderRecord(true);
        Charset charset = Charset.forName("GBK");
        fileReader = new InputStreamReader(new FileInputStream(new File(customFilePath)), charset);
        csvParser = CSVParser.parse(fileReader, formatter);

        // 先读取记录，getRecordNumber() 才会更新
        csvParser.getRecords();
        assertEquals(csvParser.getRecordNumber(), expectedRecordCount, "自定义文件的记录数不正确");
    }
}