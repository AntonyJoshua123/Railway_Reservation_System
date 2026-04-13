package com.railway.util;

import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

@Component
public class PNRGenerator {

    private static final Random RANDOM = new Random();

    public String generate() {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyMMddHHmm"));
        int random = 1000 + RANDOM.nextInt(9000);
        return "PNR" + timestamp + random;
    }
}
