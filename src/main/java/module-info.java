module br.com.ingagamerretro.ingagamerretro {
    requires javafx.controls;
    requires javafx.fxml;


    opens br.com.ingagamerretro.ingagamerretro to javafx.fxml;
    exports br.com.ingagamerretro.ingagamerretro;
}