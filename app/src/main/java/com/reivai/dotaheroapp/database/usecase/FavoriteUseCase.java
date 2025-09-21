package com.reivai.dotaheroapp.database.usecase;

import com.reivai.dotaheroapp.database.repository.HeroRepository;

public class FavoriteUseCase {

    private HeroRepository repo;

    public FavoriteUseCase(HeroRepository repo) {
        this.repo = repo;
    }

    public void execute(int heroId, boolean fav) {
        repo.setFavorite(heroId, fav);
    }
}
