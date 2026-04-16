package org.apache.commons.csv;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.List;

public class CSVParserJUnitTest {
    private CSVParser csvParser;
    private FileReader fileReader;
    private String filePath = "src/main/resources/subject.csv";
    private String[] headers = new String[]{"id", "name", "credit"};

    // @Before：在每个测试方法运行前都会执行一次，用于准备测试环境
    @Before
    public void setUp() throws Exception {
        System.out.println("--- setUp: 准备测试环境 ---");
        CSVFormat formatter = CSVFormat.DEFAULT.withHeader(headers).withSkipHeaderRecord(true);
        fileReader = new FileReader(new File(filePath));
        Charset charset = Charset.forName("GBK");
        csvParser = CSVParser.parse(fileReader, formatter);
    }

    // @After：在每个测试方法运行后都会执行一次，用于清理测试环境
    @After
    public void tearDown() throws Exception {
        System.out.println("--- tearDown: 清理测试环境 ---");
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
        System.out.println("运行测试: testGetRecordNumber");
        // 先读取记录，getRecordNumber() 才会更新
        csvParser.getRecords();
        // assertEquals(期望值, 实际值)：判断两个值是否相等
        assertEquals("记录数应该为3", 3, csvParser.getRecordNumber());
    }

    @Test
    public void testGetRecordsSize() throws IOException {
        System.out.println("运行测试: testGetRecordsSize");
        List<CSVRecord> records = csvParser.getRecords();
        assertNotNull("记录列表不应该为空", records);
        assertFalse("记录列表不应该为空", records.isEmpty());
        assertEquals("记录列表大小应该为3", 3, records.size());
    }

    @Test
    public void testFirstRecordId() throws IOException {
        System.out.println("运行测试: testFirstRecordId");
        List<CSVRecord> records = csvParser.getRecords();
        // 检查第一条记录的ID是否为1
        assertEquals("第一条记录的ID应该为1", "1", records.get(0).get("id"));
    }

    // 如果你之前在CSVParser中注入了缺陷，可以在这里编写一个测试来验证它
    // @Test
    // public void testInjectedBug() throws IOException {
    //     System.out.println("运行测试: testInjectedBug");
    //     // 假设你的缺陷会导致某个方法返回null，你可以这样测试：
    //     // assertNull("这个方法应该返回null", csvParser.someBuggyMethod());
    // }
}