package com.kkaheng.ui.app;

import android.os.Bundle;

import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

import com.kkaheng.ui.HUI;
import com.kkaheng.ui.Method;

public class MainActivity extends AppCompatActivity implements HUI {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(layout(LinearLayout.class, layout -> {
            layout.view(TEXT, title -> {
                title.text("a");
            });
        }));
    }

}