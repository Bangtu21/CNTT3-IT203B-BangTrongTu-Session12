package bai03;

import utils.DataConnect;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
//        CallableStatement cstmt = conn.prepareCall("{call GET_SURGERY_FEE(?, ?)}");
//        cstmt.setInt(1, 505);
//        cstmt.execute();
//        double cost = cstmt.getDouble(2);//Lỗi: quên bước đăng ký tham gia đầu ra
        // Phần 1:
        // Câu 1: JDBC bắt buộc phải gọi registerOutParameter() trước khi thực thi tại vì:
        // JDBC bắt buộc phải gọi registerOutParameter() để khai báo trước cho hệ quản trị cơ sở dữ liệu biết
        // tham số nào là đầu ra (OUT) và kiểu dữ liệu của nó, từ đó cấp phát bộ nhớ và chuẩn bị giá trị trả về
        // Câu 2: Nếu tham số đầu ra là kiểu DECIMAL trong SQL thì trong Java phải đăng ký bằng: Types.DECIMAL
        // Phần 2:
        try(Connection con = DataConnect.openConnection()){
            String sql = "{call GET_SURGERY_FEE(?, ?)}";

            CallableStatement call = con.prepareCall(sql);

            call.setInt(1, 505);// set tham số

            call.registerOutParameter(2, java.sql.Types.DECIMAL);// thực thi

            call.execute(); //truy vấn

            double cost = call.getDouble(2);

            System.out.println("Chi phí phẫu thuật: " + cost);

        }catch (SQLException e){
            System.err.println(e.getMessage());
        }
    }
}
