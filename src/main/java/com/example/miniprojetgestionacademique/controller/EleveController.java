package com.example.miniprojetgestionacademique.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.example.miniprojetgestionacademique.dao.impEleve;
import com.example.miniprojetgestionacademique.dao.impDossierAdministratif;
import com.example.miniprojetgestionacademique.model.eleve;
import com.example.miniprojetgestionacademique.model.filiere;
import com.example.miniprojetgestionacademique.model.cours;
import com.example.miniprojetgestionacademique.model.dossieradministratif;
public class EleveController {

    // ===== TABLE =====
    @FXML
    private TableView<eleve> tableEleve;

    @FXML
    private TableColumn<eleve, Integer> colId;

    @FXML
    private TableColumn<eleve, String> colMatricule;

    @FXML
    private TableColumn<eleve, String> colNom;

    @FXML
    private TableColumn<eleve, String> colPrenom;

    @FXML
    private TableColumn<eleve, String> colEmail;

    @FXML
    private TableColumn<eleve, Integer> colFiliere;

    @FXML
    private TableColumn<eleve, Void> colAction;
    @FXML
    private TableColumn<eleve, Integer> colDossierNum;
    @FXML
    private TableColumn<eleve, LocalDate> colDossierDate;
    private impDossierAdministratif dossService ;

    // ===== FORM =====
    @FXML
    private TextField idField;
    @FXML
    private TextField matriculeField;
    @FXML
    private TextField nomField;
    @FXML
    private TextField prenomField;
    @FXML
    private TextField emailField;
    @FXML
    private TextField filiereIdField;
    @FXML
    private ListView<cours> coursFillListView;
   


    private impEleve eleveService = new impEleve();

    private eleve selectedEleve = null;
    @FXML
    private TextField eleveIdField;
    List<Integer> listIDCours = new ArrayList<>();
    // ===== INITIALISATION =====
    @FXML
    public void initialize() {

        // Liaison colonnes ↔ attributs Eleve
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colMatricule.setCellValueFactory(new PropertyValueFactory<>("matricule"));
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colPrenom.setCellValueFactory(new PropertyValueFactory<>("prenom"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colFiliere.setCellValueFactory(new PropertyValueFactory<>("filiereId"));
        colDossierNum.setCellValueFactory(new PropertyValueFactory<>("filiereId"));
        colDossierDate.setCellValueFactory(new PropertyValueFactory<>("filiereId"));
        
        // Bouton DELETE
        colAction.setCellFactory(param -> new TableCell<>() {

            private final Button btn = new Button("Delete");

            {
                btn.setStyle("""
                    -fx-background-color: red;
                    -fx-text-fill: white;
                    -fx-font-weight: bold;
                    -fx-background-radius: 20;
                    -fx-cursor: hand;
                """);

                btn.setOnAction(event -> {
                    eleve e = getTableView().getItems().get(getIndex());
                    deleteEleve(e.getId());
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : btn);
            }
        });
       // Charger les données
             loadEleves();
        // Sélection ligne → formulaire
        tableEleve.getSelectionModel()
        .selectedItemProperty()
        .addListener((obs, oldSel, newSel) -> {

            if (newSel == null) {
                
                coursFillListView.setItems(FXCollections.observableArrayList());
                return;
            }

            selectedEleve = newSel;

            //  Remplir les champs
            matriculeField.setText(newSel.getMatricule());
            nomField.setText(newSel.getNom());
            prenomField.setText(newSel.getPrenom());
            emailField.setText(newSel.getEmail());
            filiereIdField.setText(String.valueOf(newSel.getFiliereId()));
            eleveIdField.setText(String.valueOf(newSel.getId()));

            // Charger les cours automatiquement
            chargerCoursPourEleve();
            
            coursFillListView.getSelectionModel()
    .setSelectionMode(SelectionMode.MULTIPLE);

            
            
            
        });
        
    
        
        
        
        
        
    }
    @FXML
    private void AffecterCouesEtu(){
        try{
            
            ObservableList<cours> selection =
    coursFillListView.getSelectionModel().getSelectedItems();

List<cours> element = new ArrayList<>(selection);

            
            for (cours i:element){
                
                listIDCours.add(i.getId());
            }
            System.out.println("here!!!! "+ listIDCours);
eleveService.inscription_cours(Integer.parseInt(eleveIdField.getText()),listIDCours);
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
alert.setTitle("Succès");
alert.setHeaderText(null);
alert.setContentText("Cours affecté à l'etudiant avec succès");
alert.show();
        }catch(SQLException e) {
            e.printStackTrace();
        }
        
    }
    private void chargerCoursPourEleve() {
try{if (eleveIdField.getText() == null || eleveIdField.getText().isEmpty()) {
        System.out.println("Aucun élève sélectionné → liste de cours non chargée (normal)");
        return;
    }

    List<cours> coursList =
        eleveService.get_cours_selon_filiere(
            Integer.parseInt(eleveIdField.getText())
        );

    if (coursList == null || coursList.isEmpty()) {
        System.out.println("Aucun cours pour cet élève (normal)");
        coursFillListView.setItems(FXCollections.observableArrayList());
        return;
    }

    coursFillListView.setItems(
        FXCollections.observableArrayList(coursList)
    );}catch (SQLException e) {
            e.printStackTrace();
        }
    
}

    // ===== LOAD =====
    private void loadEleves() {
        try {
            List<eleve> eleves = eleveService.getAll();
            List<dossieradministratif> doss = new ArrayList<>();
            dossService=new impDossierAdministratif();
            for(eleve e:eleves){
                doss.add(dossService.getById(e.getId()));
            }
            
            ObservableList<eleve> data = FXCollections.observableArrayList(eleves);
            tableEleve.setItems(data);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ===== SEARCH =====
    @FXML
    public void searchById() {
        try {
            Integer id = Integer.parseInt(idField.getText());
            eleve e = eleveService.getById(id);

            if (e != null) {
                tableEleve.setItems(FXCollections.observableArrayList(e));
            } else {
                tableEleve.getItems().clear();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ===== CREATE =====
    @FXML
    public void createEleve() {
        try {
            eleve e = new eleve();
            e.setMatricule(matriculeField.getText());
            e.setNom(nomField.getText());
            e.setPrenom(prenomField.getText());
            e.setEmail(emailField.getText());
            e.setFiliereId(Integer.parseInt(filiereIdField.getText()));

            eleveService.create(e);

            loadEleves();
            clearForm();

            System.out.println("Étudiant créé avec succès");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ===== UPDATE =====
    @FXML
    public void updateEleve() {
        if (selectedEleve == null) {
            System.out.println("Veuillez sélectionner un étudiant");
            return;
        }

        try {
            selectedEleve.setMatricule(matriculeField.getText());
            selectedEleve.setNom(nomField.getText());
            selectedEleve.setPrenom(prenomField.getText());
            selectedEleve.setEmail(emailField.getText());
            selectedEleve.setFiliereId(Integer.parseInt(filiereIdField.getText()));

            eleveService.update(selectedEleve);

            tableEleve.refresh();
            clearForm();

            System.out.println("Étudiant modifié avec succès");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ===== DELETE =====
    private void deleteEleve(Integer id) {
        try {
            eleveService.delete(id);
            tableEleve.getItems().removeIf(e -> e.getId() == id);
            System.out.println("Étudiant supprimé avec succès");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ===== CLEAR FORM =====
    private void clearForm() {
        matriculeField.clear();
        nomField.clear();
        prenomField.clear();
        emailField.clear();
        filiereIdField.clear();
        selectedEleve = null;
    }
}
