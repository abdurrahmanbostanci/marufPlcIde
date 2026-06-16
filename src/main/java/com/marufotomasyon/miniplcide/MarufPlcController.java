package com.marufotomasyon.miniplcide;

import com.marufotomasyon.miniplcide.model.project.Project;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class MarufPlcController {
    @FXML
    private Label lblProjectName;

    @FXML
    protected void onNewProjectClicked() {
        Project project = new Project("İsimsizProje");

        lblProjectName.setText(project.getName());
    }

    @FXML
    protected void onCloseClicked() {
        lblProjectName.setText("Aktif proje yok!");
    }
}
