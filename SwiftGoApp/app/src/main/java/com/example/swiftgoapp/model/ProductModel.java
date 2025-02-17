package com.example.swiftgoapp.model;

import java.io.Serializable;

public class ProductModel implements Serializable {

    public String id,product_name,category_type,subcategory_name, product_sp, product_cp, product_qty, product_dis, product_desc, product_mpic, product_pic, updated_at, created_at;

    public boolean status;

    public ProductModel(String id, String product_name, String category_type, String subcategory_name, String product_sp, String product_cp, String product_qty, String product_dis, String product_desc, String product_mpic, String product_pic, String updated_at, String created_at, boolean status) {
        this.id = id;
        this.product_name = product_name;
        this.category_type = category_type;
        this.subcategory_name = subcategory_name;
        this.product_sp = product_sp;
        this.product_cp = product_cp;
        this.product_qty = product_qty;
        this.product_dis = product_dis;
        this.product_desc = product_desc;
        this.product_mpic = product_mpic;
        this.product_pic = product_pic;
        this.updated_at = updated_at;
        this.created_at = created_at;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getProduct_name() {
        return product_name;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public String getCategory_type() {
        return category_type;
    }

    public void setCategory_type(String category_type) {
        this.category_type = category_type;
    }

    public String getSubcategory_name() {
        return subcategory_name;
    }

    public void setSubcategory_name(String subcategory_name) {
        this.subcategory_name = subcategory_name;
    }

    public String getProduct_sp() {
        return product_sp;
    }

    public void setProduct_sp(String product_sp) {
        this.product_sp = product_sp;
    }

    public String getProduct_cp() {
        return product_cp;
    }

    public void setProduct_cp(String product_cp) {
        this.product_cp = product_cp;
    }

    public String getProduct_qty() {
        return product_qty;
    }

    public void setProduct_qty(String product_qty) {
        this.product_qty = product_qty;
    }

    public String getProduct_dis() {
        return product_dis;
    }

    public void setProduct_dis(String product_dis) {
        this.product_dis = product_dis;
    }

    public String getProduct_desc() {
        return product_desc;
    }

    public void setProduct_desc(String product_desc) {
        this.product_desc = product_desc;
    }

    public String getProduct_mpic() {
        return product_mpic;
    }

    public void setProduct_mpic(String product_mpic) {
        this.product_mpic = product_mpic;
    }

    public String getProduct_pic() {
        return product_pic;
    }

    public void setProduct_pic(String product_pic) {
        this.product_pic = product_pic;
    }

    public String getUpdated_at() {
        return updated_at;
    }

    public void setUpdated_at(String updated_at) {
        this.updated_at = updated_at;
    }

    public String getCreated_at() {
        return created_at;
    }

    public void setCreated_at(String created_at) {
        this.created_at = created_at;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
}