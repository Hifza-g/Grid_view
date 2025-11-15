// MainActivity.java
package com.example.gridexample;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.GridView;

public class MainActivity extends AppCompatActivity {

    GridView gridView;

    int[] images = {
            R.drawable.ic_flower,
            R.drawable.ic_mountain,
            R.drawable.ic_sunset
    };

    String[] names = {"Flower", "Mountain", "Sunset"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        gridView = findViewById(R.id.gridView);

        com.example.gridexample.MyAdapter adapter = new com.example.gridexample.MyAdapter(this, images, names);
        gridView.setAdapter(adapter);
    }
}
