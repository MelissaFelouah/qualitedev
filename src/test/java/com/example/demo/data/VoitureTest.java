package com.example.demo.data;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class VoitureTest {

    @Test
    void creerVoitureAvecConstructeur(){
    Voiture v = new Voiture("Toyota", 20000);

    assertEquals("Toyota", v.getMarque());
    assertEquals(20000, v.getPrix());
}

    @Test
    void creerVoitureAvecSetters(){
        Voiture v = new Voiture();
        v.setMarque("Honda");
        v.setPrix(25000);

        assertEquals("Honda", v.getMarque());
        assertEquals(25000, v.getPrix());
}
@Test
void testToString(){
    Voiture v = new Voiture("Tesla", 50000);
    v.setId(10);

    String attendu = "Car{marque='Tesla', prix=50000, id=10}";

    assertEquals(attendu, v.toString());
}
}
