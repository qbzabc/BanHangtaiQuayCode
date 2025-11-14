/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.entity.base;

import duan1.constant.StatusEntity;
import lombok.Getter;
import lombok.Setter;

/**
 *
 * @author tuang
 */
@Setter
@Getter
public abstract class PrimaryEntity {

    private String id;
    private StatusEntity status;
    private long createdDate;

}
