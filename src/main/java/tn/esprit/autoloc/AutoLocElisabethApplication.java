package tn.esprit.autoloc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
// Pas de paramètres parce que pas d'intervention humaine
public class AutoLocElisabethApplication {

    public static void main(String[] args) {
        SpringApplication.run(AutoLocElisabethApplication.class, args);
    }

}
