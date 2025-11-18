module cz.cernysps.javafxp {
    requires javafx.controls;
    requires javafx.fxml;


    opens cz.cernysps.javafxp to javafx.fxml;
    exports cz.cernysps.javafxp;
}