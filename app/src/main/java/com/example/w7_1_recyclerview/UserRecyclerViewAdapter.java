package com.example.w7_1_recyclerview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.w7_1_recyclerview.databinding.ItemBinding;

import java.util.List;

public class UserRecyclerViewAdapter extends RecyclerView.Adapter<UserRecyclerViewAdapter.ViewHolder> {
    // 어댑터는 다음과 같은 순서로 동작
    // 1.onCreateViewHolder에서 아이템 뷰의 레이아웃을 생성
    // 2.이때 생성된 ViewHolder의 itemView(아이템 뷰 전체)에 setOnClickListener를 설정
    // 3.클릭이 발생하면, ViewHolder는 생성자에서 전달받은 OnItemClickListener 인터페이스의 메서드를 호출
    // 4.이 호출은 MainActivity에서 람다식으로 정의한 코드를 최종적으로 실행

    private List<ItemData> itemList;   // RecyclerView에 나타낼 데이터 목록
    private OnItemClickListener listener; // RecyclerView 내부의 item에 OnItemClickListener 연결

    public UserRecyclerViewAdapter( List<ItemData> itemList, OnItemClickListener listener) {
        this.itemList = itemList;                      // UserRecyclerViewAdapter의 생성자를 통해서
                                                       // 객체를 생성할 때 RecyclerView에 나타낼 데이터 받아오기
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemBinding binding = ItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        View view = binding.getRoot();

        // RecyclerView에 나타내는 하나의 항목을 나타낼 레이아웃 구조 해석해서 view 생성
        return new ViewHolder(binding, listener);  // 생성된 view를 ViewHolder에 담아서 리턴: ViewHolder 타입으로 반환
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        // viewHolder에 데이터 연결
        ItemData item = itemList.get(position);  // 데이터 목록(itemList)에서 position 번째 데이터 가져오기
        holder.bind(item);
    }

    @Override
    public int getItemCount() {
        // RecyclerView에 나타낼 전체 데이터 크기
        return itemList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        // RecyclerView에서 하나의 항목을 나타내는 구조 정의 - Holder
        private ItemBinding binding;

        public ViewHolder(ItemBinding binding, OnItemClickListener listener) { // 리스너를 파라미터로 받음
            super(binding.getRoot());
            this.binding = binding;
            binding.getRoot().setOnClickListener(v -> {
                //int position = getAdapterPosition();  // deprecated RecyclerView 1.2.0부터
                int position = getBindingAdapterPosition();
                // getAdapterPosition()은 클릭된 아이템의 최신 위치를 반환
                // RecyclerView.NO_POSITION은 아이템이 삭제되는 등 유효하지 않은 상태를 의미합니다.
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onItemClick(v, position);
                }
            });
        }

        public void bind(ItemData item) {
            // RecyclerView 내부의 item에 OnItemClickListener 연결
            binding.itemImage.setImageResource(item.imageResId);
            binding.itemText.setText(item.text);
        }
    }

    // RecyclerView는 ListView와 달리 onItemClickListener
    public interface OnItemClickListener {
        void onItemClick(View v, int position);
    }


}

