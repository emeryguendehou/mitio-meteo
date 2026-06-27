# MitiO

Application de bureau Java (Swing) qui affiche la meteo en temps reel d'une ville a partir de l'API OpenWeatherMap.

## Fonctionnalites

- Recuperation des conditions meteorologiques courantes via l'API OpenWeatherMap.
- Affichage dans une fenetre Swing : temperature, condition meteo, vitesse du vent, humidite, couverture nuageuse, heures de lever et de coucher du soleil, heure locale et nom de la ville.
- Fond de fenetre adapte au moment de la journee (matin, apres-midi, soir, nuit).
- Detail complet egalement imprime dans la console.
- Gestion des erreurs reseau et des reponses invalides via des boites de dialogue.
- Configuration externalisee : aucune cle d'API n'est codee en dur dans le code source.

## Fonctionnement

1. La ville et la cle d'API sont lues depuis la configuration (`Config`).
2. `API` construit l'URL de requete OpenWeatherMap.
3. `MainCode` envoie une requete HTTP asynchrone avec OkHttp.
4. La reponse JSON est analysee (json-simple) et convertie en objet `CurrentWeather`.
5. La fenetre `Fenetre` est mise a jour avec les valeurs obtenues.

## Perimetre

Ce depot correspond a une application fonctionnelle de demonstration. Elle interroge la meteo courante (endpoint `weather`) et affiche le resultat. Elle ne comporte pas de previsions sur plusieurs jours, de selection interactive de ville depuis l'interface, ni de persistance des donnees ; la ville est definie via la configuration.

## Prerequis

- JDK 11 ou superieur.
- Une cle d'API OpenWeatherMap (gratuite) : https://openweathermap.org/api

Le wrapper Gradle est inclus : il n'est pas necessaire d'installer Gradle separement.

## Installation et configuration

1. Cloner le depot, puis se placer dans le dossier du projet.
2. Copier le fichier d'exemple de configuration :

   ```bash
   cp config.properties.example config.properties
   ```

3. Ouvrir `config.properties` et renseigner votre cle :

   ```properties
   OPENWEATHER_API_KEY=votre_cle_api_ici
   OPENWEATHER_CITY=Paris
   ```

   La cle peut aussi etre fournie via une variable d'environnement `OPENWEATHER_API_KEY` (prioritaire sur le fichier).

## Lancement

```bash
# Linux / macOS
./gradlew run

# Windows
gradlew.bat run
```

## Pile technique

- Java (Swing)
- Gradle (wrapper inclus)
- OkHttp 4.9.1 (requetes HTTP)
- json-simple 1.1.1 (analyse JSON)
- API OpenWeatherMap

## Licence

Distribue sous licence MIT. Voir le fichier [LICENSE](LICENSE).
