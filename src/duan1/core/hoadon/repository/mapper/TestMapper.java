package duan1.core.hoadon.repository.mapper;

///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
// */
//package duan1.repository.mapper;
//
//import duan1.entity.Test;
//import duan1.repository.base.RowMapper;
//import java.sql.ResultSet;
//
///**
// *
// * @author tuang
// */
//public class TestMapper implements RowMapper<Test> {
//
//    @Override
//    public Test mapRow(ResultSet res) {
//        Test test = new Test();
//        try {
//            test.setDoubleTest(res.getDouble("DoubleTest"));
//            test.setBooleanTest(res.getBoolean("BooleanTest"));
//            test.setCharTest(res.getString("CharTest").charAt(0));
//            test.setLongTest(res.getLong("LongTest"));
//            test.setStringTest(res.getString("StringTest"));
//            test.setFloatTest(res.getFloat("FloatTest"));
//            return test;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return null;
//        }
//    }
//}
