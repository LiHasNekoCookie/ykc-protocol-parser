package io.github.lihasnekocookie.common;

import java.util.List;

/**
 * 解析结果条目 - 用于输出键值对
 */
public class ParseItem {

    private final String fieldName;
    private final String value;

    public ParseItem(String fieldName, String value) {
        this.fieldName = fieldName;
        this.value = value;
    }

    /**
     * 打印所有解析结果
     */
    public static void print(String title, List<ParseItem> items) {
        System.out.println("\n========== " + title + " ==========");
        for (ParseItem item : items) {
            System.out.println(item);
        }
        System.out.println();
    }

    public String getFieldName() {
        return fieldName;
    }

    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return String.format("  %-25s : %s", fieldName, value);
    }

}
