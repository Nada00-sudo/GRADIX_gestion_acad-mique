package com.example.miniprojetgestionacademique.controller;

import com.example.miniprojetgestionacademique.dao.impDossierAdministratif;
import com.example.miniprojetgestionacademique.model.dossieradministratif;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.sql.SQLException;
import java.time.LocalDate;

public class DossierAdministratifController {

    @FXML
    private TextField eleveIdField;

    @FXML
    private TextField numeroInscriptionField;

    @FXML
    private DatePicker dateCreationPicker;

    @FXML
    private Button btnCreate;

    @FXML
    private Button btnUpdate;

    private impDossierAdministratif dossierService;
    private dossieradministratif dossierActuel;

    @FXML
    public void initialize() {
        try {
            dossierService = new impDossierAdministratif();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Par défaut : aucun bouton visible
        btnCreate.setVisible(false);
        btnUpdate.setVisible(false);
    }

    @FXML
    private void rechercherDossier() {
        try {
            Integer eleveId = Integer.parseInt(eleveIdField.getText());

            dossierActuel = dossierService.getById(eleveId);

            if (dossierActuel == null) {
                // Dossier n'existe pas
                numeroInscriptionField.clear();
                dateCreationPicker.setValue(null);

                btnCreate.setVisible(true);
                btnUpdate.setVisible(false);
            } else {
                // Dossier existe
                numeroInscriptionField.setText(
                        String.valueOf(dossierActuel.getNumeroInscription())
                );
                dateCreationPicker.setValue(
                        dossierActuel.getDateCreation()
                );

                btnCreate.setVisible(false);
                btnUpdate.setVisible(true);
            }

        } catch (NumberFormatException e) {
            showAlert("Erreur", "Veuillez entrer un ID élève valide.");
        } catch (SQLException e) {
            showAlert("Erreur BD", e.getMessage());
        }
    }

    @FXML
    private void creerDossier() {
        try {
            dossieradministratif d = new dossieradministratif();
            d.setEleveId(Integer.parseInt(eleveIdField.getText()));
            d.setNumeroInscription(
                    Integer.parseInt(numeroInscriptionField.getText())
            );
            d.setDateCreation(LocalDate.now());

            dossierService.create(d);

            showAlert("Succès", "Dossier créé avec succès.");
            rechercherDossier();

        } catch (SQLException e) {
            showAlert("Erreur BD", e.getMessage());
        }
    }

    @FXML
    private void modifierDossier() {
        try {
            dossierActuel.setNumeroInscription(
                    Integer.parseInt(numeroInscriptionField.getText())
            );
            dossierActuel.setDateCreation(dateCreationPicker.getValue());

            dossierService.update(dossierActuel);

            showAlert("Succès", "Dossier modifié avec succès.");

        } catch (SQLException e) {
            showAlert("Erreur BD", e.getMessage());
        }
    }

    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.show();
    }
}
