package org.kgc.easybug.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BaseDao {
    public static final String DRIVER = "com.mysql.jdbc.Driver";
    public static final String URL = "jdbc:mysql://localhost:3306/easybuy?CharacterEncoding=utf-8";
    public static final String USER = "root";
    public static final String PWD = "root";

    //初始化conn
    protected Connection conn = null;
    //初始化ps
    protected PreparedStatement ps = null;
    //初始化rs
    protected ResultSet rs = null;


    //获取连接并返回
    public Connection getConn(){
        try{
            Class.forName(DRIVER);
            conn = java.sql.DriverManager.getConnection(URL, USER, PWD);
        }catch(Exception e){
            e.printStackTrace();
        }
        return conn;
    }

    //关闭所有连接
    public void closeAll(){
        try {
            if (rs!=null){
                rs.close();
            }else {
                rs = null;
                System.out.println("rs已关闭");
            }

            if (ps!=null){
                ps.close();
            }else {
                ps = null;
                System.out.println("ps已关闭");
            }

            if (conn!=null){
                conn.close();
            }else {
                conn = null;
                System.out.println("conn已关闭");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    //增删改
    public int executeUpdate(String sql,Object... args){
        try {
            //获取连接
            getConn();
            //创建传输器
            ps = conn.prepareStatement(sql);
            //判断是否有参数
            if(args.length > 0){
                //循环遍历参数列表
                for (int i = 0; i < args.length; i++) {
                    //给ps设置参数
                    ps.setObject(i+1, args[i]);
                }
            }
            //执行传输器，返回执行结果
            return ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("更新失败，原因："+e.getMessage());
        }
        return 0;
    }

}