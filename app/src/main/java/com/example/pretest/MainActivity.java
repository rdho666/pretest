package com.example.pretest;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText edttsk;
    Button btnadd;
    ListView listview;

    ArrayList<String> taskList;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edttsk = findViewById(R.id.edttsk);
        btnadd = findViewById(R.id.btnadd);
        listview = findViewById(R.id.listview);

        taskList = new ArrayList<>();
        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                taskList
        );

        listview.setAdapter(adapter);

        // Tombol tambah tugas
        btnadd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String task = edttsk.getText().toString().trim();

                if (!task.isEmpty()) {
                    taskList.add(0, task);
                    adapter.notifyDataSetChanged();
                    edttsk.setText("");
                }
            }
        });

        // list e
        listview.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

                final int selectedPosition = position;

                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("Konfirmasi");
                builder.setMessage("Apakah tugas benar-benar sudah selesai?");

                builder.setPositiveButton("udah dong", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {

                        Toast.makeText(
                                MainActivity.this,
                                "Tugas selesai",
                                Toast.LENGTH_LONG
                        ).show();

                        taskList.remove(selectedPosition);
                        adapter.notifyDataSetChanged();
                    }
                });

                builder.setNegativeButton("belum e", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });

                builder.show();
            }
        });
    }
}
