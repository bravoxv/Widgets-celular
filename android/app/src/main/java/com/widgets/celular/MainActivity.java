package com.widgets.celular;

import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WebView.setWebContentsDebuggingEnabled(true);
    }

    @Override
    public void onStart() {
        super.onStart();
        WebView webView = this.getBridge().getWebView();
        WebSettings settings = webView.getSettings();
        
        // Permite la reproducción de sonido sin interacción del usuario (Crucial para alertas)
        settings.setMediaPlaybackRequiresUserGesture(false);
        
        // Habilitar almacenamiento y bases de datos
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        
        // Permitir contenido mixto
        settings.setMixedContentMode(WebSettings.MIXED_CONTENT_ALWAYS_ALLOW);
        
        // Permitir que JS abra ventanas
        settings.setJavaScriptCanOpenWindowsAutomatically(true);

        // Configurar un User Agent de Escritorio permanente a nivel de WebView
        settings.setUserAgentString("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/121.0.0.0 Safari/537.36");
        
        // Otros ajustes de rendimiento
        settings.setJavaScriptEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(true);
    }
}
