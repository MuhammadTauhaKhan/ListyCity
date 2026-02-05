package com.example.listycity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ArrayList<City> cityDataList;
    private CityArrayAdapter cityAdapter;
    private ListView cityListView;
    private Button addCityButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cityListView = findViewById(R.id.city_list);
        addCityButton = findViewById(R.id.add_city_button);

        cityDataList = new ArrayList<>();
        cityDataList.add(new City("Lahore", "Punjab"));
        cityDataList.add(new City("Karachi", "Sindh"));
        cityDataList.add(new City("Islamabad", "ICT"));

        cityAdapter = new CityArrayAdapter(this, cityDataList);
        cityListView.setAdapter(cityAdapter);

        addCityButton.setOnClickListener(v -> {
            AddCityDialogFragment dialog = new AddCityDialogFragment();
            dialog.show(getSupportFragmentManager(), "ADD_CITY");
        });

        cityListView.setOnItemClickListener((parent, view, position, id) -> {
            City clickedCity = cityDataList.get(position);
            EditCityDialogFragment dialog = EditCityDialogFragment.newInstance(clickedCity, position);
            dialog.show(getSupportFragmentManager(), "EDIT_CITY");
        });
    }

    public void refreshList() {
        cityAdapter.notifyDataSetChanged();
    }

    public void addCity(City city) {
        cityDataList.add(city);
        cityAdapter.notifyDataSetChanged();
    }
}
