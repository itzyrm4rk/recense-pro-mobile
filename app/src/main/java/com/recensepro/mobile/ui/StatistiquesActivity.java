package com.recensepro.mobile.ui;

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
import com.recensepro.mobile.adapter.StatistiqueRegionAdapter;
import com.recensepro.mobile.model.RegionCountResponse;
import com.recensepro.mobile.network.ApiErrorUtils;
import com.recensepro.mobile.network.ApiService;
import com.recensepro.mobile.network.RetrofitClient;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Travail personnel #1 : Statistiques par région sur les 10 régions du Cameroun.
 */
public class StatistiquesActivity extends AppCompatActivity {

    private static final String[] REGIONS_CAMEROUN = {
            "Adamaoua", "Centre", "Est", "Extrême-Nord", "Littoral",
            "Nord", "Nord-Ouest", "Ouest", "Sud", "Sud-Ouest"
    };

    private ProgressBar progress;
    private TextView tvTotal;
    private StatistiqueRegionAdapter adapter;
    private final ApiService api = RetrofitClient.getApi();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_statistiques);

        progress = findViewById(R.id.progressStats);
        tvTotal = findViewById(R.id.tvTotalRecenses);

        RecyclerView rv = findViewById(R.id.rvStatistiques);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new StatistiqueRegionAdapter();
        rv.setAdapter(adapter);

        findViewById(R.id.btnActualiserStats).setOnClickListener(v -> chargerStatistiques());
        chargerStatistiques();
    }

    private void chargerStatistiques() {
        progress.setVisibility(View.VISIBLE);
        tvTotal.setText(getString(R.string.format_total_recenses, 0));

        List<RegionCountResponse> resultats = new ArrayList<>();
        for (String region : REGIONS_CAMEROUN) {
            resultats.add(new RegionCountResponse(region, 0));
        }

        AtomicInteger restant = new AtomicInteger(REGIONS_CAMEROUN.length);
        AtomicLong totalGlobal = new AtomicLong(0);

        for (int i = 0; i < REGIONS_CAMEROUN.length; i++) {
            final int index = i;
            final String region = REGIONS_CAMEROUN[i];
            api.compterParRegion(region).enqueue(new Callback<RegionCountResponse>() {
                @Override
                public void onResponse(@NonNull Call<RegionCountResponse> call,
                                       @NonNull Response<RegionCountResponse> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        RegionCountResponse item = response.body();
                        resultats.set(index, item);
                        totalGlobal.addAndGet(item.getNombrePersonnes());
                    } else {
                        Toast.makeText(StatistiquesActivity.this,
                                ApiErrorUtils.message(response), Toast.LENGTH_SHORT).show();
                    }
                    terminerRequete(restant, totalGlobal, resultats);
                }

                @Override
                public void onFailure(@NonNull Call<RegionCountResponse> call, @NonNull Throwable t) {
                    Toast.makeText(StatistiquesActivity.this,
                            getString(R.string.erreur_serveur_injoignable, t.getMessage()),
                            Toast.LENGTH_SHORT).show();
                    terminerRequete(restant, totalGlobal, resultats);
                }
            });
        }
    }

    private void terminerRequete(AtomicInteger restant, AtomicLong totalGlobal,
                                 List<RegionCountResponse> resultats) {
        if (restant.decrementAndGet() == 0) {
            progress.setVisibility(View.GONE);
            adapter.setStatistiques(resultats);
            tvTotal.setText(getString(R.string.format_total_recenses, totalGlobal.get()));
        }
    }
}
