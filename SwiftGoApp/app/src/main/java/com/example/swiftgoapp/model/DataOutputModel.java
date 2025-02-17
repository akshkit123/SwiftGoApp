package com.example.swiftgoapp.model;

import java.util.ArrayList;

public class DataOutputModel {

    boolean status;

    String message;
    ArrayList<BannerModel> banner;
    ArrayList<CouponModel> coupon;
    ArrayList<CategoryModel> category;

    ArrayList<SubCategoryModel> subCategory;
    ArrayList<ProductModel> product;
    ArrayList<PinCodeModel> pincode;

    public DataOutputModel(ArrayList<BannerModel> banner, ArrayList<CouponModel> coupon, ArrayList<CategoryModel> category, ArrayList<SubCategoryModel> subCategory, ArrayList<ProductModel> product, ArrayList<PinCodeModel> pincode) {
        this.banner = banner;
        this.coupon = coupon;
        this.category = category;
        this.subCategory = subCategory;
        this.product = product;
        this.pincode = pincode;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public ArrayList<BannerModel> getBanner() {
        return banner;
    }

    public void setBanner(ArrayList<BannerModel> banner) {
        this.banner = banner;
    }

    public ArrayList<CouponModel> getCoupon() {
        return coupon;
    }

    public void setCoupon(ArrayList<CouponModel> coupon) {
        this.coupon = coupon;
    }

    public ArrayList<CategoryModel> getCategory() {
        return category;
    }

    public void setCategory(ArrayList<CategoryModel> category) {
        this.category = category;
    }

    public ArrayList<SubCategoryModel> getSubCategory() {
        return subCategory;
    }

    public void setSubCategory(ArrayList<SubCategoryModel> subCategory) {
        this.subCategory = subCategory;
    }

    public ArrayList<ProductModel> getProduct() {
        return product;
    }

    public void setProduct(ArrayList<ProductModel> product) {
        this.product = product;
    }

    public ArrayList<PinCodeModel> getPincode() {
        return pincode;
    }

    public void setPincode(ArrayList<PinCodeModel> pincode) {
        this.pincode = pincode;
    }
}