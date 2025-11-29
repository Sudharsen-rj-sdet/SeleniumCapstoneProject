package Utility;

import java.util.Random;

public class randomgenerator {

    public static String generateRandomEmail() {
        Random random = new Random();
        int number = random.nextInt(9000) + 1000;
        return "user" + number + "@gmail.com";
    }
}
