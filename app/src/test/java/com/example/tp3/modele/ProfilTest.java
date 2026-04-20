package com.example.tp3.modele;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class ProfilTest {

    Profil profil = new Profil(67, 165, 35, 0);

    @Test
    public void testGetImg() {
        float img = (float) 32.2;
        assertEquals(img, profil.getImg(), 0.1);
    }

    @Test
    public void testGetMessage() {
        String message = "Trop élevé";
        assertEquals(message, profil.getMessage());
    }
}