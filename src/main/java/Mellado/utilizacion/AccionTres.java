package Mellado.utilizacion;


import framework.Accion;

public class AccionTres implements Accion {
    @Override
    public void ejecutar() {
        System.out.println("Ejecutando AccionTres...");
    }

    @Override
    public String nombreItemMenu() {
        return "AccionTres";
    }

    @Override
    public String descripcionItemMenu() {
        return "Testeando Framework...";
    }
}