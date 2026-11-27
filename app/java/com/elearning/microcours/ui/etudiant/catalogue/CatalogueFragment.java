package com.elearning.microcours.ui.etudiant.catalogue;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.elearning.microcours.databinding.FragmentCatalogueBinding;

/** Écran « Catalogue » : pour l'instant uniquement l'interface (pas de logique). */
public class CatalogueFragment extends Fragment {

    private FragmentCatalogueBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentCatalogueBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null; // évite les fuites mémoire
    }
}
