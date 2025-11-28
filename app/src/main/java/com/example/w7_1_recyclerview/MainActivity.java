package com.example.w7_1_recyclerview;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.w7_1_recyclerview.databinding.ActivityMainBinding;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private List<ItemData> dataList = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        //setContentView(R.layout.activity_main);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // recyclerView에 LayoutManager 설정 - LinearLayoutManager 또는 GridLayoutManager 사용 가능
        //binding.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        // recyclerView에서 사용할 데이터 초기화
        initDataList();

        // RecyclerView에 adapter 설정
        UserRecyclerViewAdapter adapter = new UserRecyclerViewAdapter(dataList, (view, position) -> {
                    Toast.makeText(MainActivity.this, "Item 클릭됨: " + dataList.get(position).text,
                            Toast.LENGTH_SHORT).show();
        });
        binding.recyclerView.setAdapter(adapter);

        binding.recyclerView.setAdapter(adapter);
    } // end of onCreate

    private void initDataList() {
        dataList.add( new ItemData(R.drawable.dokdo, "독도는 우리 땅"));
        dataList.add( new ItemData(R.drawable.dokdo, "독도는 오래 전부터 우리땅"));
        dataList.add( new ItemData(R.drawable.dokdo, "독도를 놓고"));
        dataList.add( new ItemData(R.drawable.dokdo, "왜 헛 소리를 할까"));
        dataList.add( new ItemData(R.drawable.dokdo, "아무리 헛 소리를 해도"));
        dataList.add( new ItemData(R.drawable.dokdo, "독도는 우리 땅이래!"));
    }
}