package com.example.retrofitdemo;

import android.os.Bundle;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import com.bumptech.glide.Glide;

public class DetailsFragment extends Fragment {

    private static final String ARG_PRODUCT = "product";

    public static DetailsFragment newInstance(Product product) {
        DetailsFragment fragment = new DetailsFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_PRODUCT, product);
        fragment.setArguments(args);
        return fragment;
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_details, container, false);

        Bundle args = getArguments();
        if (args == null) return view;

        Product product = (Product) args.getSerializable(ARG_PRODUCT);
        if (product == null) return view;

        TextView tvTitle = view.findViewById(R.id.tvTitleProduct);
        TextView tvBrand = view.findViewById(R.id.tvBrandProduct);
        TextView tvPrice = view.findViewById(R.id.tvPriceProduct);
        TextView tvDesc = view.findViewById(R.id.textViewDescreption);
        RatingBar ratingBar = view.findViewById(R.id.ratingBarProduct);
        ImageView imageView = view.findViewById(R.id.imageViewProduct);

        tvTitle.setText(product.getTitle());
        tvBrand.setText(product.getBrand());
        tvPrice.setText("$" + product.getPrice());
        tvDesc.setText(product.getDescription());
        ratingBar.setRating(product.getRating());

        Glide.with(view)
                .load(product.getThumbnail())
                .into(imageView);

        return view;
    }

}

