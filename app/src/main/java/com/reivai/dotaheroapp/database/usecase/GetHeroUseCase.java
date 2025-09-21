package com.reivai.dotaheroapp.database.usecase;

import com.reivai.dotaheroapp.database.repository.HeroRepository;
import com.reivai.dotaheroapp.model.HeroDota;

import java.util.List;

public class GetHeroUseCase {

    private HeroRepository repo;

    public GetHeroUseCase(HeroRepository repo) {
        this.repo = repo;
    }

    public interface Callback {
        void onSuccess(List<HeroDota> heroes);
        void onError(Throwable t);
    }

    public void execute(final Callback cb) {
        repo.getHeroes(new HeroRepository.Callback() {
            @Override
            public void onSuccess(List<HeroDota> heroes) {
                cb.onSuccess(heroes);
            }

            @Override
            public void onError(Throwable t) {
                cb.onError(t);
            }
        });
    }
}
