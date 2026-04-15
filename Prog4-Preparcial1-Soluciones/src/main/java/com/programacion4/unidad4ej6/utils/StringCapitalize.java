package com.programacion4.unidad4ej6.utils;

public class StringCapitalize {
    
    public static String capitalize(String texto) {
            if (texto == null || texto.isEmpty()) {
                return texto;
            }

            texto = texto.toLowerCase();
            return texto.substring(0, 1).toUpperCase() + texto.substring(1);
    }
}
