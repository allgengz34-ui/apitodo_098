package com.unimus.apitodo;

import java.util.List;
import com.google.gson.annotations.SerializedName;

public class TodoResponse {

    @SerializedName("status")
    private boolean status;

    @SerializedName("data")
    private List<Todo> data;

    public boolean getStatus() {
        return status;
    }

    public List<Todo> getData() {
        return data;
    }
}
