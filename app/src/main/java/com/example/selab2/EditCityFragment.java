package com.example.selab2;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

public class EditCityFragment extends DialogFragment {

    public interface EditCityDialogListener {
        void editCity(int position, String newCityName, String newProvinceName);
    }
    private static final String ARG_POSITION = "position";
    private static final String ARG_CITY_NAME = "city_name";
    private static final String ARG_PROVINCE_NAME = "province_name";

    private EditCityDialogListener listener;

    public static EditCityFragment newInstance(int position, City city) {
        Bundle args = new Bundle();
        args.putInt(ARG_POSITION, position);
        args.putString(ARG_CITY_NAME, city.getName());
        args.putString(ARG_PROVINCE_NAME, city.getProvince());

        EditCityFragment fragment = new EditCityFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof EditCityDialogListener) {
            listener = (EditCityDialogListener) context;
        } else {
            throw new RuntimeException(context + " must implement EditCityDialogListener");
        }
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        View view = LayoutInflater.from(getContext()).inflate(R.layout.fragment_add_city, null);

        EditText editCityName = view.findViewById(R.id.edit_text_city_text);
        EditText editProvinceName = view.findViewById(R.id.edit_text_province_text);


        Bundle args = getArguments();
        int position = args.getInt(ARG_POSITION);
        String oldCity = args.getString(ARG_CITY_NAME);
        String oldProvince = args.getString(ARG_PROVINCE_NAME);

        editCityName.setText(oldCity);
        editProvinceName.setText(oldProvince);

        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        return builder
                .setView(view)
                .setTitle("Edit city")
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Save", (dialog, which) -> {
                    String newCity = editCityName.getText().toString().trim();
                    String newProvince = editProvinceName.getText().toString().trim();
                    listener.editCity(position, newCity, newProvince);
                })
                .create();
    }
}
