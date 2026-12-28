package com.grocery.planner;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.button.MaterialButton;

public class MealPlannerFragment extends Fragment {
    private final String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
    private final String[] meals = {"Avocado toast", "Veggie rice bowl", "Grilled chicken salad", "Lentil soup", "Pasta primavera", "Homemade wraps", "Roasted vegetables"};
    @Nullable @Override public View onCreateView(@NonNull LayoutInflater inflater,
            @Nullable ViewGroup container, @Nullable Bundle state) {
        View v = inflater.inflate(R.layout.fragment_meals, container, false);
        LinearLayout list = v.findViewById(R.id.meal_days);
        for (int i=0; i<days.length; i++) {
            final int index=i;
            MaterialCardView card = new MaterialCardView(requireContext());
            LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(-1, -2);
            cp.bottomMargin = 12; card.setLayoutParams(cp); card.setRadius(18); card.setCardElevation(2);
            LinearLayout row = new LinearLayout(requireContext()); row.setOrientation(LinearLayout.VERTICAL);
            row.setPadding(18, 14, 18, 14);
            TextView day = new TextView(requireContext()); day.setText(days[i]);
            day.setTextSize(17); day.setTextColor(0xFF1F2D20); day.setTypeface(null, 1);
            TextView meal = new TextView(requireContext()); meal.setText("🍽  " + meals[i]);
            meal.setTextSize(15); meal.setTextColor(0xFF526452); meal.setPadding(0, 7, 0, 8);
            MaterialButton add = new MaterialButton(requireContext()); add.setText("Change meal");
            add.setOnClickListener(x -> Toast.makeText(getContext(), "Meal editor for " + days[index] + " (demo)", Toast.LENGTH_SHORT).show());
            row.addView(day); row.addView(meal); row.addView(add); card.addView(row); list.addView(card);
        }
        return v;
    }
}
