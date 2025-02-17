package com.example.swiftgoapp.Utlis;

public class ConstantData {


    public static final String SERVER_IMG_ADDRESS = "http://192.168.43.25:8000";
    public static final String SERVER_ADDRESS =SERVER_IMG_ADDRESS + "/";

    public static final String REGISTER_METHOD="api_register";
    //public static final String GET_SUBCATEGORIES_METHOD = SERVER_ADDRESS + "api/getSubcategories?category_name=";

    public static final String GET_PRODUCTS_BY_SUBCATEGORY = SERVER_ADDRESS + "api/getProductsBySubcategory?subcategory_name=";

    public static final String ADD_ORDER_METHOD=SERVER_ADDRESS+"addorder";

    public static final String GET_ORDER_METHOD=SERVER_ADDRESS+"getorder";

    public static final String APPLY_COUPON_METHOD=SERVER_ADDRESS+"applycoupon";
    public static final String UPDATE_ORDER_METHOD = SERVER_ADDRESS + "updateqty";

    public static final String CONFIRM_ORDER_METHOD=SERVER_ADDRESS+"confirmorder";

    public static final String EDIT_PROFILE=SERVER_ADDRESS+"api_edituser";

    public static final String REMOVE_ORDER_METHOD=SERVER_ADDRESS+"removeorder";
    public static final String GET_ORDER_HIS_METHOD=SERVER_ADDRESS+"orderhistory";

    public static final String LOGIN_METHOD= SERVER_ADDRESS  + "api_login";

    public static final String DATA_METHOD= SERVER_ADDRESS  + "api_data";

    public static final String CUSTOMER_ID = "YOUR_MESSAGECENTRAL_CUSTOMER_ID";
    public static final String AUTH_TOKEN = "YOUR_MESSAGECENTRAL_AUTH_TOKEN";

    public static final String SP_NAME = "shared_pref";
    public static final String SP_USERID = "id";
    public static final String SP_EMAIL = "email";

    public static final String SP_USERNAME = "name";
    public static final String SP_MOBNO = "mobno";
    public static final String SP_IS_LOGIN = "is_login";

    public static final String SP_ADDRESS = "address";

}
