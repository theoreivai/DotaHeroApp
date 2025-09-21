package com.reivai.dotaheroapp.ui.fragment;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.reivai.dotaheroapp.BuildConfig;
import com.reivai.dotaheroapp.R;
import com.reivai.dotaheroapp.databinding.ItemHeroBinding;
import com.reivai.dotaheroapp.model.HeroDota;

import java.util.ArrayList;
import java.util.List;

public class HeroAdapter extends RecyclerView.Adapter<HeroAdapter.HeroVH> {

    private List<HeroDota> heroes = new ArrayList<>();
    private OnItemClickListener listener;
    private Context context;

    public interface OnItemClickListener {
        void onClick(HeroDota hero);
        void onFavoriteClick(HeroDota hero, boolean newState);
    }

    public HeroAdapter(Context context, OnItemClickListener l) {
        this.context = context;
        this.listener = l;
    }

    public void setHeroes(List<HeroDota> list) {
        this.heroes = list == null ? new ArrayList<>() : list;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public HeroAdapter.HeroVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_hero, parent, false);
        return new HeroVH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull HeroAdapter.HeroVH holder, int position) {
        HeroDota hero = heroes.get(position);

        holder.name.setText(hero.localized_name);
        Glide.with(holder.itemView.getContext())
                .load(BuildConfig.IMAGE_URL + hero.image)
                .into(holder.imgHero);

        if (hero.primary_attr.equalsIgnoreCase("str"))
            holder.imgAttr.setImageResource(R.drawable.ic_str);
        else if (hero.primary_attr.equalsIgnoreCase("agi"))
            holder.imgAttr.setImageResource(R.drawable.ic_agi);
        else if (hero.primary_attr.equalsIgnoreCase("int"))
            holder.imgAttr.setImageResource(R.drawable.ic_int);
        else if (hero.primary_attr.equalsIgnoreCase("all"))
            holder.imgAttr.setImageResource(R.drawable.ic_uni);
        else
            holder.imgAttr.setVisibility(View.INVISIBLE);

        holder.itemView.setOnClickListener(view -> listener.onClick(hero));
    }

    @Override
    public int getItemCount() {
        return heroes.size();
    }

    public class HeroVH extends RecyclerView.ViewHolder {
        TextView name;
        ImageView imgHero, imgAttr;
        public HeroVH(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.tvNameHero);
            imgHero = itemView.findViewById(R.id.imgHero);
            imgAttr = itemView.findViewById(R.id.imgAttr);
        }
    }
}
