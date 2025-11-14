/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.entity;

import duan1.entity.base.PrimaryEntity;
import lombok.*;

/**
 *
 * @author vuongdactai
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ChucVu extends PrimaryEntity {

    private String maChucVu;
    private String tenChucVu;
}
