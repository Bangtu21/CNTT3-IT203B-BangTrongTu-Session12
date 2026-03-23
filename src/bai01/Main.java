package bai01;

import utils.DataConnect;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
//        String sql = "SELECT * FROM doctor WHERE code = '" + code + "' AND pass = '" + pass + "'";
//        Statement stmt = conn.createStatement();
//        ResultSet rs = stmt.executeQuery(sql); //rất nguy hiểm vì nối chuỗi trực tiếp
        /* Phần 1;
        PreparedStatement lại được coi là "tấm khiên" chống lại SQL Injection tại vì nó ngăn không cho dữ
        *liệu người dùng can thiệp vào cấu trúc câu lệnh SQL
        *
        *  Cơ chế "Pre-compiled" (biên dịch trước) giúp ích gì trong việc bảo vệ tham số đầu vào: Giúp cố định
        * cấu trúc câu lệnh SQL ngay từ đầu vào của người dùng chỉ được xử lý như dữ liệu thuần túy, không thể
        * làm thay đổi logic của câu truy vấn
        * Phần 2:
        */
        try(Connection conn = DataConnect.openConnection()){
            String sql = "SELECT * FROM doctor WHERE doctor_code = ? AND doctor_password = ?";

            PreparedStatement ps = conn.prepareStatement(sql);

            //Gán giá trị
            ps.setString(1, "110");
            ps.setString(2, "110");
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                System.out.println("Đăng nhập thành công");
            }else{
                System.err.println("Đăng nhập thất bại");
            }

        }catch (SQLException e){
            System.err.println(e.getMessage());
        }
    }
}
