package org.example;

import org.example.utils.DBUtil;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;


//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) {
        // 再也不需要写那三行连接信息了！
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM books")) {
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("books_id"));
                System.out.println("书名: " + rs.getString("title")); // 中文乱码问题已解决
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}