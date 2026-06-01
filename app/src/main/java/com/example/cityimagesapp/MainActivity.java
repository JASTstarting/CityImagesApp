package com.example.cityimagesapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Spinner spinnerCities;
    private ImageView imageViewCity;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinnerCities = findViewById(R.id.spinner_cities);
        Button buttonShowImage = findViewById(R.id.button_show_image);
        imageViewCity = findViewById(R.id.image_view_city);

        buttonShowImage.setOnClickListener(v -> {
            int position = spinnerCities.getSelectedItemPosition();
            showCityImage(position);
        });
    }

    private void showCityImage(int position) {
        String[] cityNames = getResources().getStringArray(R.array.city_names);

        switch (position) {
            case 0:
                imageViewCity.setImageResource(R.drawable.moscow);
                break;
            case 1:
                imageViewCity.setImageResource(R.drawable.st_petersburg);
                break;
            case 2:
                imageViewCity.setImageResource(R.drawable.novosibirsk);
                break;
            case 3:
                imageViewCity.setImageResource(R.drawable.ekaterinburg);
                break;
            case 4:
                imageViewCity.setImageResource(R.drawable.kazan);
                break;
            case 5:
                imageViewCity.setImageResource(R.drawable.sochi);
                break;
            default:
                imageViewCity.setImageResource(android.R.drawable.ic_menu_gallery);
                break;
        }

        String message = getString(R.string.city_selected) + " " + cityNames[position];
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}