package com.zjj.example.model;

import java.io.Serializable;

/**
 * @Author: zhujianjian
 * @Description:用户模型
 */
public class User implements Serializable {

    private String name;
    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }
}
