package org.example;

import modeles.CurrentWeather;
import okhttp3.*;
import java.io.IOException;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.JSONValue;
import utilities.API;
import utilities.Alert;


public class MainCode {
    Fenetre fenetre;
    private CurrentWeather currentWeather;

    private static final String GENERIC_ERROR_MESSAGE = "Une erreur est survenue. Veuillez réessayer.";
    private static final String INTERNET_CONNECTIVITY_ERROR_MESSAGE = "Une erreur est survenue. Veuillez " +
                                                                 "vérifier que vous êtes connecté à internet.";
    public MainCode(Fenetre fenetre) {
        this.fenetre = fenetre;
        //fenetre.displayTemperarure();
        //fenetre.displayTime();

        OkHttpClient client = new OkHttpClient();

        // Construction de la requête en utilisant le builder de Request
        Request request = new Request.Builder()
                .url(API.getURL())
                .build();

        // Envoi de la requête asynchrone avec la méthode enqueue() de OkHttpClient
        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                // Cette méthode sera appelée si la requête a échoué, par exemple si l'URL est invalide
                Alert.error("Erreur", INTERNET_CONNECTIVITY_ERROR_MESSAGE, fenetre);
            }

            @Override
            // Cette méthode sera appelée si la requête a réussi, même si la réponse indique une erreur HTTP
            public void onResponse(Call call, Response response){
                // Si la réponse HTTP indique un code de réussite (200-299), on affiche le corps de la réponse
                try {
                    if (response.isSuccessful()) {

                        //Donnée JSON récupérées sous forme de string
                        String responseBody = response.body().string();

                        //Instance contenant les informations sur la météo actuelle
                        currentWeather = getCurrentWeatherDetails(responseBody);

                        // afficher les résultats dans la console
                        System.out.println("Temperature: " + currentWeather.getTemperature());
                        System.out.println("Humidite: " + currentWeather.getHumidite());
                        System.out.println("Pression Atmospherique: " + currentWeather.getPressionAtmospherique());
                        System.out.println("Condition Meteo: " + currentWeather.getConditionMeteo());
                        System.out.println("Description Meteo: " + currentWeather.getDescriptionMeteo());
                        System.out.println("Vitesse Vent: " + currentWeather.getVitesseVent());
                        System.out.println("Direction Vent: " + currentWeather.getDirectionVent());
                        System.out.println("Couverture Nuageuse: " + currentWeather.getCouvertureNuageuse());
                        System.out.println("Visibilite: " + currentWeather.getVisibilite());
                        System.out.println("Heure de levee: " + currentWeather.getHeureLevee());
                        System.out.println("Heure de coucher: " + currentWeather.getHeureCoucher());
                        System.out.println("Fuseau Horaire: " + currentWeather.getTimezone());
                        System.out.println("Heure locale: " + currentWeather.getTime());
                        System.out.println("Nom de Ville: " + currentWeather.getNomVille());

                        //Affichage des informations dans la fenêtre d'information
                        /*fenetre.displayTemperarure(currentWeather.getTemperature());*/
                    } else {
                        // Si la réponse HTTP indique un code d'erreur (autre que 200-299), on affiche un message d'erreur
                        Alert.error("Erreur", GENERIC_ERROR_MESSAGE, fenetre);
                    }
                } catch (IOException e){
                    Alert.error("Erreur", GENERIC_ERROR_MESSAGE, fenetre);
                }
            }
        });
    }

    private CurrentWeather getCurrentWeatherDetails(String responseBody) {
        //Classe contenant les informations concernant la météo actuelle
        CurrentWeather currentWeather = new CurrentWeather();

        //Objet contenant les informations JSON
        JSONObject myObject = (JSONObject) JSONValue.parse(responseBody);

        // condition, la description, et une icône.
        JSONArray weather = (JSONArray) myObject.get("weather");
        JSONObject weatherInfo = (JSONObject) weather.get(0);

        //Informations sur la température, la pression atmosphérique et l'humidité.
        JSONObject main = (JSONObject) myObject.get("main");

        JSONObject wind = (JSONObject) myObject.get("wind"); //Informations sur le vent

        JSONObject clouds = (JSONObject) myObject.get("clouds"); //Informations sur les nuages

        JSONObject sys = (JSONObject) myObject.get("sys"); //Informations sur le lever et le coucher du soleil


        currentWeather.setTemperature((double) main.get("temp"));
        currentWeather.setHumidite(Double.parseDouble(main.get("humidity") +""));
        currentWeather.setPressionAtmospherique(Double.parseDouble(main.get("pressure") + ""));
        currentWeather.setConditionMeteo((String) weatherInfo.get("main"));
        currentWeather.setDescriptionMeteo((String) weatherInfo.get("description"));
        currentWeather.setVitesseVent((double) wind.get("speed"));
        currentWeather.setDirectionVent(Double.parseDouble(wind.get("deg") + ""));
        currentWeather.setCouvertureNuageuse(Double.parseDouble(clouds.get("all") + ""));
        currentWeather.setVisibilite(Double.parseDouble(myObject.get("visibility") + ""));
        currentWeather.setHeureLevee((long) sys.get("sunrise"));
        currentWeather.setHeureCoucher((long) sys.get("sunset"));
        currentWeather.setTimezone(myObject.get("timezone") + "");
       // currentWeather.setTimestamp((long) myObject.get("dt"));
        currentWeather.setDt((long) myObject.get("dt"));
        currentWeather.setNomVille((String) myObject.get("name"));

        fenetre.displayTemperature(currentWeather.getTemperature());
        fenetre.displayWeather(currentWeather.getConditionMeteo());
        fenetre.displayWindSpeed(currentWeather.getVitesseVent());
        fenetre.displayHumidity(currentWeather.getHumidite());
        fenetre.displayCloudiness(currentWeather.getCouvertureNuageuse());
        fenetre.displaySunrise(currentWeather.getHeureLevee());
        fenetre.displaySunset(currentWeather.getHeureCoucher());
        fenetre.displayLocalTime(currentWeather.getTime());
        fenetre.displayCityName(currentWeather.getNomVille());
        fenetre.validate(); //Mise à jour affichant les informations


        return currentWeather;
    }

    public static void main(String[] args){
         Fenetre fenetre = new Fenetre();
        fenetre.setVisible(true); // Afficher la fenêtre
        MainCode mainCode = new MainCode(fenetre);
    }
}
