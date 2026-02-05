package com.example.listycity;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

public class AddCityDialogFragment extends DialogFragment {

    public AddCityDialogFragment() {
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {

        View view = LayoutInflater.from(getActivity()).inflate(R.layout.dialog_edit_city, null);

        EditText nameInput = view.findViewById(R.id.edit_city_name);
        EditText provinceInput = view.findViewById(R.id.edit_city_province);

        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setTitle("Add City");
        builder.setView(view);

        builder.setNegativeButton("Cancel", (dialog, which) -> {
        });

        builder.setPositiveButton("Add", (dialog, which) -> {
            String name = nameInput.getText().toString().trim();
            String province = provinceInput.getText().toString().trim();

            if (!name.isEmpty() && !province.isEmpty()) {
                City newCity = new City(name, province);

                if (getActivity() instanceof MainActivity) {
                    ((MainActivity) getActivity()).addCity(newCity);
                }
            }
        });

        return builder.create();
    }
}
