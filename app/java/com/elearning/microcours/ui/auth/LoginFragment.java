package com.elearning.microcours.ui.auth;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.NavOptions;
import androidx.navigation.fragment.NavHostFragment;

import com.elearning.microcours.MainActivity;
import com.elearning.microcours.R;
import com.elearning.microcours.databinding.FragmentLoginBinding;
import com.elearning.microcours.domain.model.Role;

public class LoginFragment extends Fragment {

    private FragmentLoginBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentLoginBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        NavController nav = NavHostFragment.findNavController(this);

        // TEMPORAIRE : la vraie authentification (Room + PBKDF2) viendra à l'étape 4.
        binding.btnConnexion.setOnClickListener(v -> {
            ((MainActivity) requireActivity()).setRole(Role.ETUDIANT);
            // popUpTo : on retire Login de la pile pour que « Retour » ne revienne pas à la connexion
            NavOptions options = new NavOptions.Builder().setPopUpTo(R.id.loginFragment, true).build();
            nav.navigate(R.id.catalogueFragment, null, options);
        });
        binding.btnCreerCompte.setOnClickListener(v -> nav.navigate(R.id.registerFragment));
        binding.btnGalerie.setOnClickListener(v -> nav.navigate(R.id.galerieFragment));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
