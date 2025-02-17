package com.example.swiftgoapp.model;

import android.os.Parcel;
import android.os.Parcelable;

public class SubCategoryModel implements Parcelable {
    private String category_type, subcategory_name, subcategory_pic, updated_at, created_at, id;

    public SubCategoryModel(String category_type, String subcategory_name, String subcategory_pic, String updated_at, String created_at, String id) {
        this.category_type = category_type;
        this.subcategory_name = subcategory_name;
        this.subcategory_pic = subcategory_pic;
        this.updated_at = updated_at;
        this.created_at = created_at;
        this.id = id;
    }

    protected SubCategoryModel(Parcel in) {
        category_type = in.readString();
        subcategory_name = in.readString();
        subcategory_pic = in.readString();
        updated_at = in.readString();
        created_at = in.readString();
        id = in.readString();
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(category_type);
        dest.writeString(subcategory_name);
        dest.writeString(subcategory_pic);
        dest.writeString(updated_at);
        dest.writeString(created_at);
        dest.writeString(id);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<SubCategoryModel> CREATOR = new Creator<SubCategoryModel>() {
        @Override
        public SubCategoryModel createFromParcel(Parcel in) {
            return new SubCategoryModel(in);
        }

        @Override
        public SubCategoryModel[] newArray(int size) {
            return new SubCategoryModel[size];
        }
    };

    // ✅ Getters & Setters
    public String getCategory_type() { return category_type; }
    public void setCategory_type(String category_type) { this.category_type = category_type; }
    public String getSubcategory_name() { return subcategory_name; }
    public void setSubcategory_name(String subcategory_name) { this.subcategory_name = subcategory_name; }
    public String getSubcategory_pic() { return subcategory_pic; }
    public void setSubcategory_pic(String subcategory_pic) { this.subcategory_pic = subcategory_pic; }
    public String getUpdated_at() { return updated_at; }
    public void setUpdated_at(String updated_at) { this.updated_at = updated_at; }
    public String getCreated_at() { return created_at; }
    public void setCreated_at(String created_at) { this.created_at = created_at; }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
}
