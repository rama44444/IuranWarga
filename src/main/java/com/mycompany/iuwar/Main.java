package com.mycompany.iuwar;

import com.mycompany.iuwar.controller.WargaController;
import com.mycompany.iuwar.model.WargaModel;
import com.mycompany.iuwar.view.WargaView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    private static final String JUDUL_APLIKASI = "IUWAR - Iuran Warga";
    private static final double LEBAR_JENDELA = 760;
    private static final double TINGGI_JENDELA = 620;

    @Override
    public void start(Stage stage) {
        WargaModel model = new WargaModel();
        WargaView view = new WargaView();
        new WargaController(model, view);

        stage.setTitle(JUDUL_APLIKASI);
        stage.setScene(new Scene(view.getRoot(), LEBAR_JENDELA, TINGGI_JENDELA));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}