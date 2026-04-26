package com.example.secondwindow;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.content.Intent;

public class FourthActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fourth_main);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.menu_main) {
            startActivity(new Intent(this, MainActivity.class));
            return true;
        } else if (id == R.id.menu_second) {
            startActivity(new Intent(this, SecondActivity.class));
            return true;
        } else if (id == R.id.menu_third) {
            startActivity(new Intent(this, ThirdActivity.class));
            return true;
        } else if (id == R.id.menu_fourth) {
            startActivity(new Intent(this, FourthActivity.class));
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}