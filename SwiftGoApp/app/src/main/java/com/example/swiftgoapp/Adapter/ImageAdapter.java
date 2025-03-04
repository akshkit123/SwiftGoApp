//package com.example.swiftgoapp.Adapter;
//
//import android.support.annotation.NonNull;
//import android.view.LayoutInflater;
//import android.view.View;
//import android.view.ViewGroup;
//
//import androidx.recyclerview.widget.RecyclerView;
//import androidx.viewpager2.widget.ViewPager2;
//
//import com.bumptech.glide.Glide;
//import com.example.swiftgoapp.R;
//import com.example.swiftgoapp.Activity.image;
//import com.makeramen.roundedimageview.RoundedImageView;
//
//import java.util.List;
//
//public class ImageAdapter  extends RecyclerView.Adapter<ImageAdapter.imageViewHolder> {
//
//
//     List<image> imagelist;
//     ViewPager2 viewPager2;
//
//    public ImageAdapter(List<image> imagelist , ViewPager2 viewPager2){
//        this.imagelist = imagelist;
//        this.viewPager2 = viewPager2;
//    }
//    @NonNull
//    @Override
//    public imageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
//
//        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.image_container,parent,false);
//
//        return new imageViewHolder(view);
//    }
//
//    @Override
//    public void onBindViewHolder(@NonNull imageViewHolder holder, int position) {
//        Glide.with(holder.imageView.getContext()).load(imagelist.get(position).getImage()).into(holder.imageView);
//
//
//        if(position == imagelist.size() - 2){
//            viewPager2.post(runnable);
//        }
//    }
//
//    @Override
//    public int getItemCount() {
//        return imagelist.size();
//    }
//
//    public class imageViewHolder extends RecyclerView.ViewHolder {
//        RoundedImageView imageView;
//        public imageViewHolder(@NonNull View itemView) {
//            super(itemView);
//
//            imageView=itemView.findViewById(R.id.rounderimage1);
//        }
//    }
//
//    private Runnable runnable = new Runnable() {
//        @Override
//        public void run() {
//            imagelist.addAll(imagelist);
//            notifyDataSetChanged();
//        }
//    };
//}
//
//
