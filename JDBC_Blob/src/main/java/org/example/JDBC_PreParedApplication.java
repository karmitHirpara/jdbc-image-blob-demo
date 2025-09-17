package org.example;


import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class JDBC_PreParedApplication {
    protected static final String url = "jdbc:mysql://localhost:3306/MY_DATABASE";
    protected static final String user = "USER";
    protected static Scanner scanner = new Scanner(System.in);

    protected static final String pass = "PASSWORD";
    protected static Connection connection;
    protected static ResultSet resultSet;
    protected static PreparedStatement preparedStatement;

    public static void main(String[] args) {
        try {
            connection = DriverManager.getConnection(url,user,pass);
            int choice = -1;
            while (choice != 0) {
                String s = "choice: \nenter 1 for blob add \nenter 2 for blob fatch \nexit for 0";
                System.out.println(s);
                choice = scanner.nextInt();
                switch (choice) {
                    case 1: //add
                    {
                        System.out.println("enter id: ");
                        int id = scanner.nextInt();
                        String sql = "insert into blobdemo values(?,?);";
                        String path = "D:\\JDBCProject\\JDBC_Blob\\src\\main\\java\\res\\lion.jpg";
                        File file = new File(path);
                        System.out.println("---------------------------------------------------");
                        FileInputStream fis = new FileInputStream(file);
                        preparedStatement = connection.prepareStatement(sql);
                        preparedStatement.setInt(1, id);
                        preparedStatement.setBinaryStream(2, fis);
                        int add = preparedStatement.executeUpdate();
                        if (add > 0) System.out.println("add sucess!");
                        else System.out.println("invalid...");
                        break;
                    }
                    case 2: //fatch
                    {
                        String sql = "select image from blobdemo where id = ?";
                        System.out.println("enter id");
                        int id = scanner.nextInt();
                        preparedStatement = connection.prepareStatement(sql);
                        preparedStatement.setInt(1,id);
                        resultSet = preparedStatement.executeQuery();
                        if(resultSet.next()){
                            InputStream is = resultSet.getAsciiStream("image");
                            FileOutputStream fos = new FileOutputStream("D:\\JDBCProject\\JDBC_Blob\\src\\main\\java\\res\\pr123.jpg");
                            byte []buffer = new byte[1024];
                            while (is.read(buffer)>0){
                                fos.write(buffer);
                            }
                            System.out.println("fatch sucees!");
                            fos.close();
                        }else System.out.println("invaild data");
                        System.out.println("----------------------------------------------");
                        break;
                    }
                    default:
                    {
                        scanner.close();
                        preparedStatement.close();
                        connection.close();
                        break;
                    }
                }
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}
