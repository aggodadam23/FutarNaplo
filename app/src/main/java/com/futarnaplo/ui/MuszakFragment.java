package com.futarnaplo.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.futarnaplo.R;
import com.futarnaplo.viewmodel.MuszakViewModel;

public class MuszakFragment extends Fragment {

    private MuszakViewModel viewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_muszak, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(MuszakViewModel.class);
        // TODO: aktiv muszak LiveData figyelese es gomb esemenyek bekotese
    }

    public void ujCimDialogMegnyitasa() {
        // TODO: gyorsrogzito dialog (+200, +500, +1000 Ft)
    }

    public void szamlaloFrissitese() {
        // TODO: elo munkaido kijelzes frissitese
    }
}
