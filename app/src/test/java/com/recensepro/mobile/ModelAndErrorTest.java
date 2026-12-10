package com.recensepro.mobile;

import com.google.gson.Gson;
import com.recensepro.mobile.model.ErrorResponse;
import com.recensepro.mobile.model.Localisation;
import com.recensepro.mobile.model.Personne;
import com.recensepro.mobile.model.RegionCountResponse;
import com.recensepro.mobile.network.ApiErrorUtils;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

public class ModelAndErrorTest {

    private final Gson gson = new Gson();

    @Test
    public void localisation_ShouldParseBothIdAndLocalisationId() {
        String jsonWithId = "{\"id\": 3, \"region\": \"Sud\", \"departement\": \"Mvila\", \"arrondissement\": \"Ebolowa 1er\", \"quartier\": \"Nko'ovos\"}";
        Localisation loc1 = gson.fromJson(jsonWithId, Localisation.class);
        assertEquals(Long.valueOf(3L), loc1.getLocalisationId());
        assertEquals("Nko'ovos - Ebolowa 1er (Sud)", loc1.toString());

        String jsonWithLocId = "{\"localisationId\": 7, \"region\": \"Centre\", \"departement\": \"Mfoundi\", \"arrondissement\": \"Yaoundé 3e\", \"quartier\": \"Efoulan\"}";
        Localisation loc2 = gson.fromJson(jsonWithLocId, Localisation.class);
        assertEquals(Long.valueOf(7L), loc2.getLocalisationId());
    }

    @Test
    public void personne_ShouldComputeNomComplet() {
        String json = "{\"id\":1,\"numeroCni\":\"112233445\",\"nom\":\"MBALLA\",\"prenom\":\"Jean Pierre\",\"age\":28}";
        Personne p = gson.fromJson(json, Personne.class);
        assertEquals("MBALLA Jean Pierre", p.getNomComplet());
        assertEquals(28, p.getAge());
    }

    @Test
    public void regionCountResponse_ShouldDeserialize() {
        String json = "{\"region\":\"Sud\",\"nombrePersonnes\":4}";
        RegionCountResponse res = gson.fromJson(json, RegionCountResponse.class);
        assertEquals("Sud", res.getRegion());
        assertEquals(4L, res.getNombrePersonnes());
    }

    @Test
    public void apiErrorUtils_ShouldFormatFieldErrors() {
        String errJson = "{\"status\":400,\"message\":\"Données invalides\",\"errors\":{\"telephone\":\"Le téléphone doit contenir 9 chiffres\"}}";
        ErrorResponse err = gson.fromJson(errJson, ErrorResponse.class);
        assertNotNull(err);
        String msg = ApiErrorUtils.formatMessage(err, 400);
        assertEquals("Données invalides\n• Le téléphone doit contenir 9 chiffres", msg);
    }
}
