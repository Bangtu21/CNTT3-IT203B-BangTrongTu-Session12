package bai04;

import utils.DataConnect;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
//        for(TestRessult tr: list){
//            String sql = "INSERT INTO results(data) VALUES('"+tr.getData()+"')";
//            Statement stmt = conn.createStatement();
//            stmt.executeUpdate(sql);
//        }
        //Phần 1:
        // Câu 1: sự lãng phí tài nguyên của Database Server khi phải phân tích (Parse) và lập kế hoạch thực
        //      thi (Execution Plan) 1.000 lần cho cùng một cấu trúc câu lệnh đó là:
        // Database phải tạo execution plan 1.000 lần thay vì tái sử dụng, gây tốn tài nguyên và làm chậm hệ thống.
        //Phần 2
        // Tạo list
        List<TestResult> list = new ArrayList<>();
        list.add(new TestResult("A"));
        list.add(new TestResult("B"));
        list.add(new TestResult("C"));

        String sql = "INSERT INTO results(data) VALUES(?)";
        try(Connection con = DataConnect.openConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            for (TestResult tr : list) {
                ps.setString(1, tr.getData());// nạp tham số
                ps.executeUpdate(); // thực thi
            }

            System.out.println("Nạp thành công");
        }catch (SQLException e){
            System.err.println(e.getMessage());
        }
    }
}
