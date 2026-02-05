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

public class EditCityDialogFragment extends DialogFragment {

    private static final String ARG_CITY = "arg_city";
    private static final String ARG_POS = "arg_pos";

    private City city;
    private int position;

    public EditCityDialogFragment() {
        // empty constructor required
    }

    public static EditCityDialogFragment newInstance(City city, int position) {
        EditCityDialogFragment fragment = new EditCityDialogFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_CITY, city);
        args.putInt(ARG_POS, position);
        fragment.setArguments(args);
        return fragment;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {

        // get city from Bundle
        if (getArguments() != null) {
            city = (City) getArguments().getSerializable(ARG_CITY);
            position = getArguments().getInt(ARG_POS, -1);
        }

        // inflate dialog layout
        View view = LayoutInflater.from(getActivity()).inflate(R.layout.dialog_edit_city, null);

        EditText nameInput = view.findViewById(R.id.edit_city_name);
        EditText provinceInput = view.findViewById(R.id.edit_city_province);

        // pre-fill existing values
        if (city != null) {
            nameInput.setText(city.getName());
            provinceInput.setText(city.getProvince());
        }

        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setTitle("Edit City");
        builder.setView(view);

        builder.setNegativeButton("Cancel", (dialog, which) -> {
            // do nothing
        });

        builder.setPositiveButton("Save", (dialog, which) -> {
            if (city != null) {
                city.setName(nameInput.getText().toString().trim());
                city.setProvince(provinceInput.getText().toString().trim());
            }

            // refresh list in activity
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).refreshList();
            }
        });

        return builder.create();
    }
}
