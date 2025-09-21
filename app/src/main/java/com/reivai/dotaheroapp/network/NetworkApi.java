package com.reivai.dotaheroapp.network;

import com.reivai.dotaheroapp.model.HeroDota;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public interface NetworkApi {

    @GET("api/herostats")
    Call<List<HeroDota>> getHeroStats();
}