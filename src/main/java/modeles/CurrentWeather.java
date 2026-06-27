package modeles;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/**
 * Represente l'etat meteorologique courant renvoye par l'API et expose
 * les donnees sous une forme prete a l'affichage.
 */
public class CurrentWeather {
    String conditionMeteo;
    String descriptionMeteo;
    double temperature;
    double humidite;
    double pressionAtmospherique;
    double vitesseVent;
    double directionVent;
    double couvertureNuageuse;
    double visibilite;
    long heureLevee;
    long heureCoucher;
    String timezone;
    long timestamp;
    long dt;
    String nomVille;

    public String getConditionMeteo() {
        return conditionMeteo;
    }

    public void setConditionMeteo(String conditionMeteo) {
        this.conditionMeteo = conditionMeteo;
    }

    public String getDescriptionMeteo() {
        return descriptionMeteo;
    }

    public void setDescriptionMeteo(String descriptionMeteo) {
        this.descriptionMeteo = descriptionMeteo;
    }

    public double getTemperature() {
        // L'API renvoie la temperature en Kelvin : conversion en Celsius.
        return Math.round(temperature - 273.15);
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public double getHumidite() {
        return humidite;
    }

    public void setHumidite(double humidite) {
        this.humidite = humidite;
    }

    public double getPressionAtmospherique() {
        return pressionAtmospherique;
    }

    public void setPressionAtmospherique(double pressionAtmospherique) {
        this.pressionAtmospherique = pressionAtmospherique;
    }

    public double getVitesseVent() {
        return vitesseVent;
    }

    public void setVitesseVent(double vitesseVent) {
        this.vitesseVent = vitesseVent;
    }

    public double getDirectionVent() {
        return directionVent;
    }

    public void setDirectionVent(double directionVent) {
        this.directionVent = directionVent;
    }

    public double getCouvertureNuageuse() {
        return couvertureNuageuse;
    }

    public void setCouvertureNuageuse(double couvertureNuageuse) {
        this.couvertureNuageuse = couvertureNuageuse;
    }

    public double getVisibilite() {
        return visibilite;
    }

    public void setVisibilite(double visibilite) {
        this.visibilite = visibilite;
    }

    public String getHeureLevee() {
        return unixToRealTime(this.heureLevee);
    }

    public void setHeureLevee(long heureLevee) {
        this.heureLevee = heureLevee;
    }

    public String getHeureCoucher() {
        return unixToRealTime(this.heureCoucher);
    }

    public void setHeureCoucher(long heureCoucher) {
        this.heureCoucher = heureCoucher;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public void setDt(long dt) {
        this.dt = dt;
    }

    public String getNomVille() {
        return nomVille;
    }

    public void setNomVille(String nomVille) {
        this.nomVille = nomVille;
    }

    /**
     * Convertit un horodatage Unix (en secondes) en heure lisible "HH:mm".
     */
    public String unixToRealTime(long unixTime) {
        // Conversion des secondes en millisecondes.
        Date date = new Date(unixTime * 1000L);
        // Formatage de l'heure en respectant le fuseau horaire fourni.
        SimpleDateFormat jdf = new SimpleDateFormat("HH:mm");
        if (this.timezone != null) {
            jdf.setTimeZone(TimeZone.getTimeZone(this.timezone));
        }
        return jdf.format(date);
    }

    public String getTime() {
        return unixToRealTime(this.dt);
    }
}
