package com.example.swiftgoapp.model;

public class BannerModel {

    public String banner_pic,updated_at,created_at,id;

    public boolean status;

    public BannerModel(String banner_pic, String updated_at, String created_at, String id, boolean status) {
        this.banner_pic = banner_pic;
        this.updated_at = updated_at;
        this.created_at = created_at;
        this.id = id;
        this.status = status;
    }

    public String getBanner_pic() {
        return banner_pic;
    }

    public void setBanner_pic(String banner_pic) {
        this.banner_pic = banner_pic;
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

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
}
