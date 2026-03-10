package com.catalogo.model;

import java.util.List;
public class Libro {
    private String title;
    private List<Autor> authors;
    private List<String> languages;
    private int download_count;

    public String getTitle() {
        return title;
    }

    public List<Autor> getAuthors() {
        return authors;
    }

    public List<String> getLanguages() {
        return languages;
    }

    public int getDownload_count() {
        return download_count;
    }

    @Override
    public String toString() {
        return """
                -------------------------
                Título: %s
                Autor: %s
                Idioma: %s
                Descargas: %d
                -------------------------
                """.formatted(
                title,
                authors.get(0).getName(),
                languages.get(0),
                download_count
        );
    }
}
