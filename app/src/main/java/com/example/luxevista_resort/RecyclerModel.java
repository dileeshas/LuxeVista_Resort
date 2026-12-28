package com.example.luxevista_resort;

public class RecyclerModel {

    int recycler_img;
    String recycler_type;
    String recycler_description;
    String recycler_price;
    String bookingbtn_txt;

    public RecyclerModel(String recycler_type, int recycler_img, String recycler_description, String recycler_price, String bookingbtn_txt) {
        this.recycler_img = recycler_img;
        this.recycler_type = recycler_type;
        this.recycler_description = recycler_description;
        this.recycler_price = recycler_price;
        this.bookingbtn_txt = bookingbtn_txt;
    }

}
