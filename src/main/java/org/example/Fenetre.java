package org.example;
import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.time.LocalTime;
import javax.swing.border.EmptyBorder;
import javax.swing.ImageIcon;

public class Fenetre extends JFrame {
    private BufferedImage backgroundImage;
    private JLabel temperatureLabel;
    private JLabel weatherLabel;
    private JLabel windLabel;
    private JLabel weatherIconLabel;
    private JLabel humidityLabel;
    private JLabel cloudinessLabel;
    private JLabel sunriseLabel;
    private JLabel sunsetLabel;
    private JLabel localTimeLabel;
    private JLabel cityNameLabel;

    public Fenetre() {
        super("MitiO"); // Titre de la fenêtre
        setSize(500, 500); // Taille de la fenêtre en pixels
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Fermer la fenêtre lorsque l'utilisateur clique sur la croix

        String moment;
        LocalTime maintenant = LocalTime.now();

        // Choix de l'image à afficher dans le fond de la fenêtre
        if (maintenant.isAfter(LocalTime.of(20, 0)) || maintenant.isBefore(LocalTime.of(6, 0))) {
            moment = "/night.png"; // Nuit
        } else if (maintenant.isAfter(LocalTime.of(18, 0))) {
            moment = "/evening.png"; // Soir
        } else if (maintenant.isAfter(LocalTime.of(12, 0))) {
            moment = "/afternoon.png"; // Après-midi
        } else {
            moment = "/morning.png"; // Matin
        }

        // Charger l'image de fond
        try {
            backgroundImage = ImageIO.read(getClass().getResourceAsStream(moment));
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Créer un panneau pour dessiner l'image de fond
        JPanel backgroundPanel = new JPanel() {
            @Override
            public void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
        };

        // Utiliser une disposition en boîte verticale pour organiser les composants
        BoxLayout layout = new BoxLayout(backgroundPanel, BoxLayout.Y_AXIS);
        backgroundPanel.setLayout(layout);

        // Créer un panneau pour regrouper les informations météorologiques
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BorderLayout());
        infoPanel.setOpaque(false);
        infoPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Créer des étiquettes pour afficher les informations météorologiques
        temperatureLabel = new JLabel();
        temperatureLabel.setFont(new Font("Arial", Font.BOLD, 30));
        temperatureLabel.setForeground(Color.WHITE);
        temperatureLabel.setHorizontalAlignment(SwingConstants.CENTER);
        infoPanel.add(temperatureLabel, BorderLayout.NORTH);

        JPanel weatherDetailsPanel = new JPanel();
        weatherDetailsPanel.setOpaque(false);
        weatherDetailsPanel.setLayout(new GridLayout(2, 1, 10, 10));

        weatherLabel = new JLabel();
        weatherLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        weatherLabel.setForeground(Color.WHITE);
        weatherDetailsPanel.add(weatherLabel);

        windLabel = new JLabel();
        windLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        windLabel.setForeground(Color.WHITE);
        weatherDetailsPanel.add(windLabel);

        // Créer des étiquettes pour afficher les informations supplémentaires
        humidityLabel = new JLabel();
        humidityLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        humidityLabel.setForeground(Color.WHITE);
        weatherDetailsPanel.add(humidityLabel);

        cloudinessLabel = new JLabel();
        cloudinessLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        cloudinessLabel.setForeground(Color.WHITE);
        weatherDetailsPanel.add(cloudinessLabel);

        sunriseLabel = new JLabel();
        sunriseLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        sunriseLabel.setForeground(Color.WHITE);
        weatherDetailsPanel.add(sunriseLabel);

        sunsetLabel = new JLabel();
        sunsetLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        sunsetLabel.setForeground(Color.WHITE);
        weatherDetailsPanel.add(sunsetLabel);

        localTimeLabel = new JLabel();
        localTimeLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        localTimeLabel.setForeground(Color.WHITE);
        weatherDetailsPanel.add(localTimeLabel);

        cityNameLabel = new JLabel();
        cityNameLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        cityNameLabel.setForeground(Color.WHITE);
        weatherDetailsPanel.add(cityNameLabel);

        infoPanel.add(weatherDetailsPanel, BorderLayout.CENTER);

        // Ajouter le panneau d'informations à la fenêtre
        backgroundPanel.add(infoPanel);

        // Créer une étiquette pour afficher l'icône météo
        weatherIconLabel = new JLabel();
        // Ajouter le panneau de fond à la fenêtre
        setContentPane(backgroundPanel);
    }

    // Méthode pour afficher la température dans l'étiquette appropriée
    public void displayTemperature(double temperature) {
        temperatureLabel.setText(String.format("Temp\u00E9rature: %.1f\u00B0", temperature));
    }

    // Méthode pour afficher la description météo dans l'étiquette appropriée
    public void displayWeather(String weather) {
        weatherLabel.setText("M\u00E9t\u00E9o: " + weather);
    }

    // Méthode pour afficher la vitesse du vent dans l'étiquette appropriée
    public void displayWindSpeed(double windSpeed) {
        windLabel.setText("Vitesse du vent: " + windSpeed + " km/h");
    }

    // Méthode pour afficher l'icône météo correspondante
    public void displayWeatherIcon(String iconPath) {
        ImageIcon icon = new ImageIcon(getClass().getResource(iconPath));
        weatherIconLabel.setIcon(icon);
    }

    // Méthode pour afficher l'humidité dans l'étiquette appropriée
    public void displayHumidity(double humidity) {
        humidityLabel.setText("Humidit\u00E9: " + humidity + "%");
    }

    // Méthode pour afficher la couverture nuageuse dans l'étiquette appropriée
    public void displayCloudiness(double cloudiness) {
        cloudinessLabel.setText("Couverture nuageuse: " + cloudiness + "%");
    }

    // Méthode pour afficher l'heure de lever du soleil dans l'étiquette appropriée
    public void displaySunrise(String sunriseTime) {
        sunriseLabel.setText("Heure de lever du soleil: " + sunriseTime);
    }

    // Méthode pour afficher l'heure de coucher du soleil dans l'étiquette appropriée
    public void displaySunset(String sunsetTime) {
        sunsetLabel.setText("Heure de coucher du soleil: " + sunsetTime);
    }

    // Méthode pour afficher l'heure locale dans l'étiquette appropriée
    public void displayLocalTime(String localTime) {
        localTimeLabel.setText("Heure locale: " + localTime);
    }

    // Méthode pour afficher le nom de la ville dans l'étiquette appropriée
    public void displayCityName(String cityName) {
        cityNameLabel.setText("Nom de ville: " + cityName);
    }
}
