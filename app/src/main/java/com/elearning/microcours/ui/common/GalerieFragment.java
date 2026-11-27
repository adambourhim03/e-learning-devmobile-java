package com.elearning.microcours.ui.common;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;

import com.elearning.microcours.MainActivity;
import com.elearning.microcours.R;
import com.elearning.microcours.databinding.FragmentGalerieBinding;
import com.elearning.microcours.domain.model.Role;
import com.google.android.material.button.MaterialButton;

/** Écran de démo (à supprimer plus tard) : un bouton par écran pour tout visiter. */
public class GalerieFragment extends Fragment {

    private FragmentGalerieBinding binding;

    private final String[][] ecrans = {
            {"Mon profil", String.valueOf(R.id.profilFragment)},
            {"Catalogue", String.valueOf(R.id.catalogueFragment)},
            {"Détail du parcours", String.valueOf(R.id.detailParcoursFragment)},
            {"Mes parcours", String.valueOf(R.id.mesParcoursFragment)},
            {"Micro-cours", String.valueOf(R.id.listeMicroCoursFragment)},
            {"Lecture du micro-cours", String.valueOf(R.id.lectureMicroCoursFragment)},
            {"Quiz", String.valueOf(R.id.quizFragment)},
            {"Résultat du quiz", String.valueOf(R.id.quizResultatFragment)},
            {"Historique des tentatives", String.valueOf(R.id.historiqueTentativesFragment)},
            {"Mes badges", String.valueOf(R.id.badgesFragment)},
            {"Mes certificats", String.valueOf(R.id.certificatsFragment)},
            {"Vérifier un certificat", String.valueOf(R.id.verificationCertificatFragment)},
            {"Notifications", String.valueOf(R.id.notificationsFragment)},
            {"Chat du parcours", String.valueOf(R.id.chatFragment)},
            {"Mes parcours (prof)", String.valueOf(R.id.profParcoursFragment)},
            {"Parcours", String.valueOf(R.id.formulaireParcoursFragment)},
            {"Micro-cours du parcours", String.valueOf(R.id.profMicroCoursFragment)},
            {"Micro-cours", String.valueOf(R.id.formulaireMicroCoursFragment)},
            {"Quiz du micro-cours", String.valueOf(R.id.profQuizFragment)},
            {"Question", String.valueOf(R.id.formulaireQuestionFragment)},
            {"Statistiques", String.valueOf(R.id.profStatsFragment)},
            {"Utilisateurs", String.valueOf(R.id.adminUtilisateursFragment)},
            {"Badges", String.valueOf(R.id.adminBadgesFragment)},
            {"Badge", String.valueOf(R.id.formulaireBadgeFragment)},
            {"Tableau de bord", String.valueOf(R.id.adminDashboardFragment)}
    };

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentGalerieBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        NavController nav = NavHostFragment.findNavController(this);
        MainActivity activity = (MainActivity) requireActivity();

        binding.btnRoleEtudiant.setOnClickListener(v -> activity.setRole(Role.ETUDIANT));
        binding.btnRoleProf.setOnClickListener(v -> activity.setRole(Role.PROF));
        binding.btnRoleAdmin.setOnClickListener(v -> activity.setRole(Role.ADMIN));

        // Un bouton généré en Java par écran de la liste
        for (String[] ecran : ecrans) {
            MaterialButton bouton = new MaterialButton(requireContext(), null,
                    com.google.android.material.R.attr.materialButtonOutlinedStyle);
            bouton.setText(ecran[0]);
            int destinationId = Integer.parseInt(ecran[1]);
            bouton.setOnClickListener(v -> nav.navigate(destinationId));
            binding.containerGalerie.addView(bouton);
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
