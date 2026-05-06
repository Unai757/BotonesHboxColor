package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage stage) {
        //Creamos los tres botones
        Button button = new Button("Boton 1");
        Button button2 = new Button("Boton 2");
        Button button3 = new Button("Boton 3");
        //Creamos el hbox con el boton 1 y el boton 2 para ponerlos en horizontal,despues les damos color y tamaño usando css
        HBox hbox = new HBox(button, button2);
        button.setStyle("-fx-background-color: #ff0000;-fx-pref-width: 150px;");
        button2.setStyle("-fx-background-color: blue");
        button3.setStyle("-fx-background-color: green");
        //Aquí cambiamos el tamaño de los botones usando una opcion java
        button2.setPrefWidth(100);
        //Creamos vBox para meter el hbox y el boton 3 para ponerlos en vertical
        VBox vBox=new VBox(hbox,button3);
        Scene scene = new Scene(vBox, 300, 200);
        stage.setTitle("BotonesConColores");
        stage.setScene(scene);
        stage.show();
    }

}
