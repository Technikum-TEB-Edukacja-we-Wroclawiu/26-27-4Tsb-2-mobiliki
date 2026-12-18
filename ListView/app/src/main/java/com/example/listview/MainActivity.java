package com.example.listview;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    List<String> list = new ArrayList<>();
    int index = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        list.add("element 1");
        list.add("element 2");
        list.add("element 3");

        ListView listView = findViewById(R.id.listView);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(getBaseContext(), android.R.layout.simple_list_item_1,
                list);

        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
//                Toast.makeText(getBaseContext(), String.format("Kliknięto %s", list.get(position)),
//                        Toast.LENGTH_SHORT).show();

                EditText editText = findViewById(R.id.editText);
                editText.setText(list.get(position));
                index = position;

                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("Informacje");
                builder.setMessage(list.get(position));
                builder.setPositiveButton("OK", null);
                builder.setCancelable(false);
                builder.create().show();
            }
        });

        Button button = findViewById(R.id.button);
        button.setOnClickListener( v -> {

            EditText editText = findViewById(R.id.editText);
            if(index == -1){
                list.add(editText.getText().toString());
            }else{
                list.set(index, editText.getText().toString());
                index = -1;
            }

            adapter.notifyDataSetChanged();

            editText.setText("");
            
        });

    }
}