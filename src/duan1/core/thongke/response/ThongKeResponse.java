/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.thongke.response;

import lombok.*;

/**
 *
 * @author vuongdactai
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class ThongKeResponse {

    private String tenSPCT;
    private Integer soLuong;
    private Double tongTien;
    private Integer nam;
    private Integer thang;
    private Integer ngay;
    private Long date;
    private Double tongBanGhi;

}