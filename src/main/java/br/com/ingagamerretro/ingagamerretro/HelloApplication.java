
package br.com.ingagamerretro.ingagamerretro;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(
                HelloApplication.class.getResource("hello-view.fxml")
        );

        // Define explicitamente o carregador de classes da aplicação
        fxmlLoader.setClassLoader(HelloApplication.class.getClassLoader());

        Scene scene = new Scene(fxmlLoader.load(), 1100, 700);

        stage.setTitle("Ingá Gamer Retro");
        stage.setMinWidth(900);
        stage.setMinHeight(600);
        stage.setScene(scene);
        stage.show();
    }
}
