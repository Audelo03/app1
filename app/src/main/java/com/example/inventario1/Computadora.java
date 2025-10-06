package com.example.inventario1;

public class Computadora {
    private int id;
    private String marca;
    private String procesador;
    private int memoria;
    private int cantidad;
    private boolean grafica;
    private String pantalla;

    public Computadora(int id, String marca, String procesador, int memoria, int cantidad, boolean grafica, String pantalla) {
        this.id = id;
        this.marca = marca;
        this.procesador = procesador;
        this.memoria = memoria;
        this.cantidad = cantidad;
        this.grafica = grafica;
        this.pantalla = pantalla;
    }

    public int getId() { return id; }
    public String getMarca() { return marca; }
    public String getProcesador() { return procesador; }
    public int getMemoria() { return memoria; }
    public int getCantidad() { return cantidad; }
    public boolean isGrafica() { return grafica; }
    public String getPantalla() { return pantalla; }

    @Override
    public String toString() {
        return "ID: " + id +
                "\nMarca: " + marca +
                "\nProcesador: " + procesador +
                "\nMemoria RAM: " + memoria + " GB" +
                "\nCantidad: " + cantidad +
                "\nGráfica: " + (grafica ? "Sí" : "No") +
                "\nPantalla: " + pantalla + " pulgadas";
    }
}
