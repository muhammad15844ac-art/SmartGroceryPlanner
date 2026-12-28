package com.grocery.planner;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.List;

public class GroceryFragment extends Fragment {
    public static GroceryFragment newInstance(int count) {
        GroceryFragment f = new GroceryFragment();
        Bundle b = new Bundle(); b.putInt("count", count); f.setArguments(b); return f;
    }
    @Nullable @Override public View onCreateView(@NonNull LayoutInflater inflater,
            @Nullable ViewGroup container, @Nullable Bundle state) {
        View view = inflater.inflate(R.layout.fragment_grocery, container, false);
        TextView count = view.findViewById(R.id.txt_item_count);
        int n = getArguments() == null ? 6 : getArguments().getInt("count", 6);
        count.setText(n + " items to pick up");
        RecyclerView list = view.findViewById(R.id.category_list);
        list.setLayoutManager(new LinearLayoutManager(getContext()));
        List<Category> categories = Arrays.asList(
            new Category("🥬", "Vegetables", "Tomatoes, spinach, carrots"),
            new Category("🍎", "Fruits", "Apples, bananas, oranges"),
            new Category("🥛", "Dairy & Eggs", "Milk, yogurt, eggs"),
            new Category("🍞", "Bakery", "Bread, rolls, whole grains"),
            new Category("🥫", "Pantry", "Rice, pasta, beans")
        );
        list.setAdapter(new CategoryAdapter(categories, category -> {
            new AlertDialog.Builder(requireContext()).setTitle(category.name)
                .setItems(category.items.split(", "), (dialog, which) ->
                    new AlertDialog.Builder(requireContext()).setMessage(category.items.split(", ")[which] + " selected")
                        .setPositiveButton("OK", null).show())
                .setNegativeButton("Close", null).show();
        }));
        return view;
    }
    static class Category {
        String emoji, name, items;
        Category(String e, String n, String i) { emoji=e; name=n; items=i; }
    }
    interface OnCategoryClick { void onClick(Category c); }
    static class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.Holder> {
        List<Category> data; OnCategoryClick listener;
        CategoryAdapter(List<Category> d, OnCategoryClick l) { data=d; listener=l; }
        @NonNull @Override public Holder onCreateViewHolder(@NonNull ViewGroup p, int t) {
            return new Holder(LayoutInflater.from(p.getContext()).inflate(R.layout.item_category, p, false));
        }
        @Override public void onBindViewHolder(@NonNull Holder h, int pos) {
            Category c=data.get(pos); h.emoji.setText(c.emoji); h.name.setText(c.name);
            h.subtitle.setText(c.items.split(", ").length + " items • Tap to view");
            h.itemView.setOnClickListener(v -> listener.onClick(c));
        }
        @Override public int getItemCount() { return data.size(); }
        static class Holder extends RecyclerView.ViewHolder {
            TextView emoji, name, subtitle;
            Holder(View v) { super(v); emoji=v.findViewById(R.id.category_emoji);
                name=v.findViewById(R.id.category_name); subtitle=v.findViewById(R.id.category_subtitle); }
        }
    }
}
