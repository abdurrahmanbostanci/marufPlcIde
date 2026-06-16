module com.marufotomasyon.miniplcide {
    requires javafx.controls;
    requires javafx.fxml;
    requires static lombok;


    opens com.marufotomasyon.miniplcide to javafx.fxml;
    exports com.marufotomasyon.miniplcide;
}