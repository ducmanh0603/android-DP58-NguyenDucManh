package com.devpro.adr58_nguyenducmanh_day5;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    // Top icons
    private ImageView iconadd, iconsearch;

    // Bottom nav icons
    private ImageView iconHome, iconMessage, iconNotification, iconProfile;

    // Category
    private TextView activeCatView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // =========================
        // RecyclerView Pinterest
        // =========================

        RecyclerView recyclerView = findViewById(R.id.recyclerView);

        List<PinItem> items = new ArrayList<>();

        items.add(new PinItem(R.drawable.anh2));
        items.add(new PinItem(R.drawable.anh1));
        items.add(new PinItem(R.drawable.anh5));
        items.add(new PinItem(R.drawable.anh3));
        items.add(new PinItem(R.drawable.anh6));
        items.add(new PinItem(R.drawable.anh4));
        items.add(new PinItem(R.drawable.anh7));
        items.add(new PinItem(R.drawable.anh8));

        StaggeredGridLayoutManager layoutManager =
                new StaggeredGridLayoutManager(
                        2,
                        StaggeredGridLayoutManager.VERTICAL
                );

        layoutManager.setGapStrategy(
                StaggeredGridLayoutManager.GAP_HANDLING_MOVE_ITEMS_BETWEEN_SPANS
        );

        recyclerView.setLayoutManager(layoutManager);

        recyclerView.setAdapter(new PinAdapter(items));

        // =========================
        // Category Bar
        // =========================

        TextView catForYou  = findViewById(R.id.cat_for_you);
        TextView catPopular = findViewById(R.id.cat_popular);
        TextView catDesign  = findViewById(R.id.cat_design);
        TextView catFashion = findViewById(R.id.cat_fashion);
        TextView catFood    = findViewById(R.id.cat_food);

        activeCatView = catForYou;

        setActiveCategory(catForYou);

        catForYou.setOnClickListener(v ->
                setActiveCategory(catForYou));

        catPopular.setOnClickListener(v ->
                setActiveCategory(catPopular));

        catDesign.setOnClickListener(v ->
                setActiveCategory(catDesign));

        catFashion.setOnClickListener(v ->
                setActiveCategory(catFashion));

        catFood.setOnClickListener(v ->
                setActiveCategory(catFood));

        // =========================
        // Top Right Icons
        // =========================

        iconadd = findViewById(R.id.ic_add);
        iconsearch = findViewById(R.id.ic_search);

        resetTopIcons();

        // mặc định search active
        iconsearch.setColorFilter(Color.BLACK);

        iconadd.setOnClickListener(v -> {

            resetTopIcons();

            iconadd.setColorFilter(Color.BLACK);
        });

        iconsearch.setOnClickListener(v -> {

            resetTopIcons();

            iconsearch.setColorFilter(Color.BLACK);
        });

        // =========================
        // Bottom Navigation
        // =========================

        iconHome         = findViewById(R.id.icon_home);
        iconMessage      = findViewById(R.id.icon_message);
        iconNotification = findViewById(R.id.icon_notification);
        iconProfile      = findViewById(R.id.icon_profile);

        LinearLayout tabHome =
                findViewById(R.id.tab_home);

        LinearLayout tabMessage =
                findViewById(R.id.tab_message);

        FrameLayout tabNotif =
                findViewById(R.id.tab_notification);

        LinearLayout tabProfile =
                findViewById(R.id.tab_profile);

        setActiveTab(0);

        tabHome.setOnClickListener(v ->
                setActiveTab(0));

        tabMessage.setOnClickListener(v ->
                setActiveTab(1));

        tabNotif.setOnClickListener(v ->
                setActiveTab(2));

        tabProfile.setOnClickListener(v ->
                setActiveTab(3));
    }

    // =========================
    // Category Active
    // =========================

    private void setActiveCategory(TextView selected) {

        if (activeCatView != null) {

            activeCatView.setBackgroundResource(
                    R.drawable.cat_inactive_bg
            );

            activeCatView.setTextColor(
                    Color.parseColor("#333333")
            );
        }

        selected.setBackgroundResource(
                R.drawable.cat_active_bg
        );

        selected.setTextColor(Color.WHITE);

        activeCatView = selected;
    }

    // =========================
    // Bottom Nav Active
    // =========================

    private void setActiveTab(int index) {

        int active = Color.parseColor("#000000");

        int inactive = Color.parseColor("#AAAAAA");

        iconHome.setColorFilter(
                index == 0 ? active : inactive
        );

        iconMessage.setColorFilter(
                index == 1 ? active : inactive
        );

        iconNotification.setColorFilter(
                index == 2 ? active : inactive
        );

        iconProfile.setColorFilter(
                index == 3 ? active : inactive
        );
    }

    // Top Icon Active


    private void resetTopIcons() {

        int inactive = Color.parseColor("#AAAAAA");

        iconadd.setColorFilter(inactive);

        iconsearch.setColorFilter(inactive);
    }
}