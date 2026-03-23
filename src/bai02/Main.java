package bai02;

import utils.DataConnect;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
//        double temp = 37.5;
//        String sql = "UPDATE Vitals SET temperature = " + temp + " WHERE p_id = " + patient_id;
//        stmt.executeUpdate(sql); // dễ lỗi định dạng số khi nối chuỗi
        //Phần 1:
        //Các phương thức setDouble(), setInt() của PreparedStatement lại giúp lập trình viên không cần lo lắng về định dạng
        //dấu chấm hay dấu phẩy của hệ điều hành tại vì: Dữ liệu được truyền xuống Database theo đúng
        //kiểu dữ liệu (binary/typed), không phải dưới dạng chuỗi => nên không bị ảnh hưởng bởi định dạng vùng miền (locale)
        //Phần 2:
        try(Connection conn = DataConnect.openConnection()){
            String sql = "UPDATE patient SET temperature = ?, heart_rate = ? WHERE patient_id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);

            //Gán dữ liệu
            ps.setDouble(1, 37.5); // Nhiệt độ
            ps.setInt(2, 112); //Nhịp tim
            ps.setInt(3, 1); //Mã bệnh nhân

            int row = ps.executeUpdate();
            if(row>0){
                System.out.println("Cập nhật thành công");
            }else{
                System.err.println("Cập nhật thất bại");
            }

        }catch(SQLException e){
            System.err.println(e.getMessage());
        }
    }
}
