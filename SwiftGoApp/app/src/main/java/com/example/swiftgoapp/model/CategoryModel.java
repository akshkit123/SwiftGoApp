package com.example.swiftgoapp.model;

import java.io.Serializable;

public class CategoryModel implements Serializable {

    public String category_name,category_pic,updated_at,created_at,id;

    public CategoryModel(String category_name, String category_pic, String updated_at, String created_at, String id) {
        this.category_name = category_name;
        this.category_pic = category_pic;
        this.updated_at = updated_at;
        this.created_at = created_at;
        this.id = id;
    }

    public String getCategory_name() {
        return category_name;
    }

    public void setCategory_name(String category_name) {
        this.category_name = category_name;
    }

    public String getCategory_pic() {
        return category_pic;
    }

    public void setCategory_pic(String category_pic) {
        this.category_pic = category_pic;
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

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
