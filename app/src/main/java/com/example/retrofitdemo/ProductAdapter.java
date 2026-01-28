package com.example.retrofitdemo;

import static androidx.core.content.ContextCompat.startActivity;
import static com.google.android.material.internal.ContextUtils.getActivity;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;


import java.io.Serializable;
import java.util.ArrayList;

public class ProductAdapter
        extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {

    private ArrayList<Product> productList;
    private OnProductClickListner listener;

    public ProductAdapter(ArrayList<Product> productList,
                          OnProductClickListner listener) {
        this.productList = productList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.product_item, parent, false);
        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ProductViewHolder holder, int position) {

        Product product = productList.get(position);

        holder.tvTitle.setText(product.getTitle());
        holder.tvBrand.setText(product.getBrand());
        holder.tvPrice.setText("$" + product.getPrice());
        holder.ratingBar.setRating(product.getRating());

        Glide.with(holder.itemView.getContext())
                .load(product.getThumbnail())
                .into(holder.imageView);

        holder.itemView.setOnClickListener(v ->
                listener.onProductClick(product)
        );
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    static class ProductViewHolder extends RecyclerView.ViewHolder {

        ImageView imageView;
        TextView tvTitle, tvBrand, tvPrice;
        RatingBar ratingBar;

        public ProductViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.imageViewProduct);
            tvTitle = itemView.findViewById(R.id.tvTitleProduct);
            tvBrand = itemView.findViewById(R.id.tvBrandProduct);
            tvPrice = itemView.findViewById(R.id.tvPriceProduct);
            ratingBar = itemView.findViewById(R.id.ratingBarProduct);
        }
    }
}
