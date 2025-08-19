package com.example.api.Products;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.api.Fragments.DashboardFragment;
import com.example.api.R;


import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {

    private final List<DashboardFragment.Product> productList;
    Context context;

    // Constructor
    public ProductAdapter(List<DashboardFragment.Product> productList,Context context) {
        this.productList = productList;
        this.context = context;
    }

    // Create a new ViewHolder for each item in the RecyclerView 
    // Inflate the layout for each item
    // ViewHolder class
    // Create ViewHolder
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_product, parent, false);
        return new ViewHolder(view);
    }

    // Bind data to the ViewHolder for each item
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        DashboardFragment.Product product = productList.get(position);
        holder.title.setText(product.title);
        holder.price.setText("₹" + product.price);
        holder.description.setText(product.description+" ");
        Glide.with(context).load(product.thumbnail).into(holder.ivThumbnail);

    }

    // Return the total number of items
    @Override
    public int getItemCount() {
        return productList.size();
    }

    // ViewHolder class
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView title, price, description;
        ImageView ivThumbnail;

        // Initialize views in the ViewHolder
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.tvTitle);
            price = itemView.findViewById(R.id.tvPrice);
            description = itemView.findViewById(R.id.description);
            ivThumbnail = itemView.findViewById(R.id.ivThumbnail);
        }
    }
}
/// how are you baby! baby doll mai sone di