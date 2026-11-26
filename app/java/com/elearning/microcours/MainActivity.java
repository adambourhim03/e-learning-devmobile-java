package com.elearning.microcours;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.elearning.microcours.databinding.ActivityMainBinding;
import com.elearning.microcours.domain.model.Role;

import java.util.HashSet;
import java.util.Set;

/** Activity unique : héberge la barre du haut, le NavHost et la barre de navigation du bas. */
public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private NavController navController;
    private AppBarConfiguration appBarConfiguration;
    private final Set<Integer> topLevelDestinations = new HashSet<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        setSupportActionBar(binding.toolbar);

        NavHostFragment host = (NavHostFragment) getSupportFragmentManager().findFragmentById(R.id.nav_host);
        navController = host.getNavController();

        // Un clic sur la barre du bas navigue vers la destination dont l'id = id du menu
        binding.bottomNav.setOnItemSelectedListener(item -> NavigationUI.onNavDestinationSelected(item, navController));

        // On cache la barre du bas sur Login / Register, et on coche l'onglet courant
        navController.addOnDestinationChangedListener((controller, destination, arguments) -> {
            boolean ecranAuth = destination.getId() == R.id.loginFragment || destination.getId() == R.id.registerFragment;
            binding.bottomNav.setVisibility(ecranAuth ? View.GONE : View.VISIBLE);
            MenuItem item = binding.bottomNav.getMenu().findItem(destination.getId());
            if (item != null) item.setChecked(true);
        });

        setRole(Role.ETUDIANT);
    }

    /** Change le menu du bas selon le rôle (appelée par Login / Galerie pour l'instant). */
    public void setRole(Role role) {
        int menuRes;
        switch (role) {
            case PROF:  menuRes = R.menu.bottom_nav_prof;  break;
            case ADMIN: menuRes = R.menu.bottom_nav_admin; break;
            default:    menuRes = R.menu.bottom_nav_etudiant;
        }
        Menu menu = binding.bottomNav.getMenu();
        menu.clear();
        binding.bottomNav.inflateMenu(menuRes);

        topLevelDestinations.clear();
        for (int i = 0; i < menu.size(); i++) topLevelDestinations.add(menu.getItem(i).getItemId());
        topLevelDestinations.add(R.id.loginFragment);

        appBarConfiguration = new AppBarConfiguration.Builder(topLevelDestinations).build();
        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);
    }

    @Override
    public boolean onSupportNavigateUp() {
        return NavigationUI.navigateUp(navController, appBarConfiguration) || super.onSupportNavigateUp();
    }
}
