package com.joyfe.curiosityshop.dto;

import com.joyfe.curiosityshop.model.Genre;

// El cuerpo JSON de la petición para dar de alta un libro.
// Jackson crea el record con su constructor: cada campo JSON va al componente del mismo nombre.
public record BookRequest(String isbn, String title, String author, Genre genre, int copies) {
}
