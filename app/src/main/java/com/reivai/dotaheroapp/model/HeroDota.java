package com.reivai.dotaheroapp.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

@Entity(tableName = "heroes")
public class HeroDota {

    @PrimaryKey
    @Expose
    @SerializedName("id")
    public String id;

    @Expose
    @SerializedName("name")
    public String name;

    @Expose
    @SerializedName("localized_name")
    public String localized_name;

    @Expose
    @SerializedName("primary_attr")
    public String primary_attr;

    @Expose
    @SerializedName("attack_type")
    public String attack_type;

    @Expose
    @SerializedName("roles")
    public List<String> roles;
    
    @Expose
    @SerializedName("base_health")
    public int base_health;
    
    @Expose
    @SerializedName("base_attack_min")
    public int base_attack_min;

    @Expose
    @SerializedName("base_attack_max")
    public int base_attack_max;

    @Expose
    @SerializedName("base_mana")
    public int base_mana;

    @Expose
    @SerializedName("move_speed")
    public int move_speed;
    
    @Expose
    @SerializedName("img")
    public String image;

    public boolean isFavorite;
}
