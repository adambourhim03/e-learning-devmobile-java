package com.elearning.microcours.ui.prof.microcours;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.elearning.microcours.databinding.FragmentFormulaireMicroCoursBinding;

/** Écran « Micro-cours » : pour l'instant uniquement l'interface (pas de logique). */
public class FormulaireMicroCoursFragment extends Fragment {

    private FragmentFormulaireMicroCoursBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentFormulaireMicroCoursBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null; // évite les fuites mémoire
    }
}
