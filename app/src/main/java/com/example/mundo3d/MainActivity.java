package com.example.mundo3d;

import com.jme3.app.AndroidHarness;
import android.content.pm.ActivityInfo;
import android.os.Bundle;

public class MainActivity extends AndroidHarness {

    public MainActivity() {
        // Ruta completa de tu clase principal
        appClass = "com.example.mundo3d.GameMain";

        // Configuración de pantalla
        eglBitsPerPixel = 24;
        eglAlphaBits = 0;
        eglDepthBits = 16;
        eglSamples = 0;

        exitDialogTitle = "Salir";
        exitDialogMessage = "¿Desea salir del juego?";
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }
}