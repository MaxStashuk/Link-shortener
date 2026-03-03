package pl.edu.pja.tpo10.services;

import org.springframework.stereotype.Service;

@Service
public class RandomStringGenerator {
    public static String generate(){
        StringBuilder generatedString = new StringBuilder(10);
        for(int i = 0; i<10; i++){
            boolean toUpper = Math.random() > 0.5;
            char toAdd = (toUpper ? 'A' : 'a');
            toAdd += (char)((int)(Math.random()*26));
            generatedString.append(toAdd);
        }
        return generatedString.toString();
    }
}
