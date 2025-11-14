/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.constant;

import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author vuongdactai
 */
public class RolePermissions {

    public static Set<Permission> getPermissions(Role role) {
        Set<Permission> permissions = new HashSet<>();
        if (role == Role.ADMIN) {

            permissions.add(Permission.VIEW_HOME);
            permissions.add(Permission.VIEW_BANHANG);
            permissions.add(Permission.VIEW_SANPHAM);
            permissions.add(Permission.VIEW_HOADON);
            permissions.add(Permission.VIEW_THONGKE);
            permissions.add(Permission.VIEW_NHANVIEN);
            permissions.add(Permission.VIEW_KHACHHANG);
            permissions.add(Permission.VIEW_PHIEUGIAMGIA);
            permissions.add(Permission.VIEW_DOTGIAMGIA);

            permissions.add(Permission.ADD_SANPHAM);
            permissions.add(Permission.EDIT_SANPHAM);
            permissions.add(Permission.DELETE_SANPHAM);

            permissions.add(Permission.ADD_DOT);
            permissions.add(Permission.EDIT_DOT);
            permissions.add(Permission.DELETE_DOT);
            permissions.add(Permission.AD_DOT);
            permissions.add(Permission.KT_DOT);

            permissions.add(Permission.ADD_PHIEU);
            permissions.add(Permission.EDIT_PHIEU);
            permissions.add(Permission.DELETE_PHIEU);
            permissions.add(Permission.AD_PHIEU);
            permissions.add(Permission.KT_PHIEU);

            permissions.add(Permission.EXIT);

        } else if (role == Role.STAFF) {
            permissions.add(Permission.VIEW_HOME);
            permissions.add(Permission.VIEW_BANHANG);
            permissions.add(Permission.VIEW_SANPHAM);
            permissions.add(Permission.VIEW_HOADON);
            permissions.add(Permission.VIEW_KHACHHANG);
            permissions.add(Permission.VIEW_PHIEUGIAMGIA);
            permissions.add(Permission.VIEW_DOTGIAMGIA);
            permissions.add(Permission.EXIT);
        }
        return permissions;
    }
}
