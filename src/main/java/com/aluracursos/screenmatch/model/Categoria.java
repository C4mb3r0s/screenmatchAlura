package com.aluracursos.screenmatch.model;

public enum Categoria {
    ACCION("Action", "Acción"),
    ROMANCE("Romance", "Romance"),
    COMEDIA("Comedy", "Comedia"),
    DRAMA("Drama", "Drama"),
    CRIMEN("Crime", "Crimen");

    private String categoriaOmdb;
    private String categoriaEspañol;

    Categoria (String categoriaOmdb, String categoriaEspañol){
        this.categoriaOmdb = categoriaOmdb;
        this.categoriaEspañol = categoriaEspañol;
    }

    // verifica que lo que retorno la api es texto, de lo contrario si no tiene nada coloca que no
    // encontro la categoria
    public static Categoria fromString(String text){
        for (Categoria categoria : Categoria.values()){
            if (categoria.categoriaOmdb.equalsIgnoreCase(text)){
                return categoria;
            }
        }
        throw new IllegalArgumentException("Ninguna categoria encontrada" + text);
    }

    // verifica que lo que retorno la api es texto, de lo contrario si no tiene nada coloca que no
    // encontro la categoria
    public static Categoria fromEspanol(String text){
        for (Categoria categoria : Categoria.values()){
            if (categoria.categoriaEspañol.equalsIgnoreCase(text)){
                return categoria;
            }
        }
        throw new IllegalArgumentException("Ninguna categoria encontrada" + text);
    }
}