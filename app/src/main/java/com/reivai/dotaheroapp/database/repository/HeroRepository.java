package com.reivai.dotaheroapp.database.repository;

import com.reivai.dotaheroapp.model.HeroDota;

import java.util.List;

public interface HeroRepository {

    interface Callback {
        void onSuccess(List<HeroDota> heroes);
        void onError(Throwable t);
    }

    void getHeroes(Callback cb);
    void saveHeroes(List<HeroDota> heroes);
    void setFavorite(int heroId, boolean fav);
    HeroDota getHeroById(int id);
    List<HeroDota> getFavorites();
}
