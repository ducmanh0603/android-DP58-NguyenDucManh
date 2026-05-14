package com.devpro.adr58_nguyenducmanh_day5;

import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import java.util.List;

public class PinAdapter extends RecyclerView.Adapter<PinAdapter.PinViewHolder> {

    private List<PinItem> items;

    public PinAdapter(List<PinItem> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public PinViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_pin, parent, false);
        return new PinViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PinViewHolder holder, int position) {
        PinItem pin = items.get(position);

        Glide.with(holder.itemView.getContext())
                .asBitmap()
                .load(pin.getImageRes())
                .addListener(new RequestListener<Bitmap>() {
                    @Override
                    public boolean onLoadFailed(@Nullable GlideException e, Object model,
                                                Target<Bitmap> target, boolean isFirstResource) {
                        return false;
                    }

                    @Override
                    public boolean onResourceReady(Bitmap resource, Object model,
                                                   Target<Bitmap> target, DataSource dataSource,
                                                   boolean isFirstResource) {
                        holder.image.post(() -> {
                            int viewWidth = holder.image.getWidth();
                            if (viewWidth <= 0) return;

                            int viewHeight = (int) ((float) resource.getHeight()
                                    / resource.getWidth() * viewWidth);

                            ViewGroup.LayoutParams params = holder.image.getLayoutParams();
                            params.height = viewHeight;
                            holder.image.setLayoutParams(params);
                            holder.image.setImageBitmap(resource);
                        });

                        return true;
                    }
                })
                .submit();
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class PinViewHolder extends RecyclerView.ViewHolder {
        ImageView image;

        PinViewHolder(View view) {
            super(view);
            image = view.findViewById(R.id.imgPin);
        }
    }
}