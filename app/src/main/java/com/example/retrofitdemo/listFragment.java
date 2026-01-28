package com.example.retrofitdemo;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class listFragment extends Fragment {

    private RecyclerView recyclerView;
    private ProductAdapter adapter;
    private ArrayList<Product> productList;

    public listFragment() {
        // Required empty public constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_list, container, false);

        // Initialize RecyclerView
        recyclerView = view.findViewById(R.id.rv_products);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        productList = new ArrayList<>();
        adapter = new ProductAdapter(productList, product -> {

            MainActivity activity = (MainActivity) requireActivity();

            if (activity.isTwoPane()) {
                DetailsFragment fragment = DetailsFragment.newInstance(product);
                requireActivity().getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.details_container, fragment)
                        .commit();
            } else {
                Intent intent = new Intent(getActivity(), DetailsActivity.class);
                intent.putExtra("product", product);
                startActivity(intent);
            }

        });
        recyclerView.setAdapter(adapter);
        fetchProducts();

        return view;
    }

    private void fetchProducts() {
        ApiServices apiService = RetrofitClient.getInstance().create(ApiServices.class);
        apiService.getProducts().enqueue(new Callback<ProductResponse>() {
            @Override
            public void onResponse(Call<ProductResponse> call, Response<ProductResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    productList.addAll(response.body().getProducts());
                    adapter.notifyDataSetChanged();
                }
            }

            @Override
            public void onFailure(Call<ProductResponse> call, Throwable t) {
                Log.e("ERROR", t.getMessage());
            }
        });
    }
}
