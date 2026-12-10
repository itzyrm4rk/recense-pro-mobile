package com.recensepro.mobile.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.recensepro.mobile.R;
import com.recensepro.mobile.adapter.PersonneAdapter;
import com.recensepro.mobile.model.Personne;
import com.recensepro.mobile.network.ApiErrorUtils;
import com.recensepro.mobile.network.ApiService;
import com.recensepro.mobile.network.RetrofitClient;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Bonus : liste des personnes recensées dans une localisation précise.
 */
public class LocalisationPersonnesActivity extends AppCompatActivity {

    public static final String EXTRA_LOCALISATION_ID = "localisation_id";
    public static final String EXTRA_LOCALISATION_LABEL = "localisation_label";

    private ProgressBar progress;
    private TextView tvVide;
    private PersonneAdapter adapter;
    private long localisationId;
    private final ApiService api = RetrofitClient.getApi();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_localisation_personnes);

        localisationId = getIntent().getLongExtra(EXTRA_LOCALISATION_ID, -1);
        String label = getIntent().getStringExtra(EXTRA_LOCALISATION_LABEL);

        TextView tvSousTitre = findViewById(R.id.tvSousTitreLocalisation);
        if (label != null) {
            tvSousTitre.setText(label);
        }

        progress = findViewById(R.id.progressLocPersonnes);
        tvVide = findViewById(R.id.tvVideLocPersonnes);

        RecyclerView rv = findViewById(R.id.rvLocPersonnes);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new PersonneAdapter(personne -> {
            Intent intent = new Intent(this, PersonneDetailActivity.class);
            intent.putExtra(PersonneDetailActivity.EXTRA_ID, personne.getId());
            startActivity(intent);
        });
        rv.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        charger();
    }

    private void charger() {
        progress.setVisibility(View.VISIBLE);
        api.getPersonnesParLocalisation(localisationId).enqueue(new Callback<List<Personne>>() {
            @Override
            public void onResponse(@NonNull Call<List<Personne>> call,
                                   @NonNull Response<List<Personne>> response) {
                progress.setVisibility(View.GONE);
                if (response.isSuccessful() && response.body() != null) {
                    List<Personne> personnes = response.body();
                    adapter.setPersonnes(personnes);
                    tvVide.setVisibility(personnes.isEmpty() ? View.VISIBLE : View.GONE);
                } else {
                    Toast.makeText(LocalisationPersonnesActivity.this,
                            ApiErrorUtils.message(response), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(@NonNull Call<List<Personne>> call, @NonNull Throwable t) {
                progress.setVisibility(View.GONE);
                Toast.makeText(LocalisationPersonnesActivity.this,
                        getString(R.string.erreur_serveur_injoignable, t.getMessage()),
                        Toast.LENGTH_LONG).show();
            }
        });
    }
}
