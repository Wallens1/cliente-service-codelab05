package com.denkitronik.clienteservice;

/**
 * Desambigua {@code MediaType} para tests que importan con comodín
 * {@code org.junit.jupiter.api.*} y {@code org.springframework.http.*}
 * (JUnit 5.12+ añadió org.junit.jupiter.api.MediaType y el nombre queda ambiguo).
 * Una clase del mismo paquete tiene prioridad sobre los imports con comodín.
 */
public class MediaType extends org.springframework.http.MediaType {
    public MediaType(String type, String subtype) {
        super(type, subtype);
    }
}
