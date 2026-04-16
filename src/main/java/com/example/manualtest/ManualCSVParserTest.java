package com.example.manualtest;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.List;

public class ManualCSVParserTest {
    public static void main(String[] args) throws IOException {
        System.out.println("====== 开始手动测试 ======");

        String[] headers = new String[]{"id", "name", "credit"};
        String filePath = "src/main/resources/subject.csv"; // 注意文件路径

        CSVFormat formatter = CSVFormat.DEFAULT
                .withHeader(headers)
                .withSkipHeaderRecord(); // 关键：告诉解析器跳过第一行表头

        FileReader fileReader = null;
        CSVParser csvParser = null;

        try {
            fileReader = new FileReader(new File(filePath));
            Charset charset = Charset.forName("GBK");
            csvParser = CSVParser.parse(fileReader, formatter);

            // 1. 先把所有记录读出来
            List<CSVRecord> records = csvParser.getRecords();

            // 2. 再检查记录总数 (此时解析器已经走到了文件末尾，recordNumber 才会是正确的值)
            long recordCount = csvParser.getRecordNumber();

            System.out.println("读取到的记录数: " + recordCount);
            if (recordCount != records.size()) {
                System.err.println("错误：记录数不正确！期望3条，实际" + recordCount + "条。");
            } else {
                System.out.println("记录数检查通过。");
            }

            if (records.isEmpty()) {
                System.err.println("错误：没有读取到任何记录！");
            } else {
                System.out.println("读取到 " + records.size() + " 条记录。");
                for (CSVRecord record : records) {
                    System.out.println("  记录: ID=" + record.get("id") + ", Name=" + record.get("name") + ", Credit=" + record.get("credit"));
                }
                // 检查第一条记录的ID是否为1
                if (!records.get(0).get("id").equals("1")) {
                    System.err.println("错误：第一条记录ID不正确！期望1，实际" + records.get(0).get("id") + "。");
                } else {
                    System.out.println("第一条记录ID检查通过。");
                }
            }

        } catch (IOException e) {
            System.err.println("文件读取或解析错误: " + e.getMessage());
        } finally {
            if (csvParser != null) {
                csvParser.close();
            }
            if (fileReader != null) {
                fileReader.close();
            }
        }
        System.out.println("====== 手动测试结束 ======");
    }
}