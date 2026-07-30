package controllers;

import controllers.interfaces.FilterableUserCollection;
import controllers.utility.*;
import domain.*;
import general.AlertMessage;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ListView;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.text.Text;
import routers.RouteNames;
import routers.Router;
import useCases.CommandFactory;
import useCases.interfaces.Command;

import java.io.IOException;


public class ViewStaffController {
    static final int COLUMN_WIDTH = 120;
    private User user;
    @FXML
    private ListView directReportList;
    @FXML
    private ListView directReportSkillList;
    @FXML
    private Text directReportFirstName, directReportLastName, directReportEmail,
            directReportJobRole, directReportSystemRole, directReportSkillLevel,
            directReportSkillExpiryDate;
    @FXML
    private ChoiceBox filterByRole;
    @FXML
    private ChoiceBox filterBySkill;
    @FXML
    private ChoiceBox filterBySkillLevel;
    @FXML
    private GridPane viewStaffGridPane;

    @FXML
    public void initialize() throws Exception {
        initialiseGridPaneColumnConstraints();
        initialiseFilters();
        try {
            Command getLoggedInUser = CommandFactory.getCommand("GetLoggedInUser");
            this.user = (User) getLoggedInUser.execute();
            Command getAllUserReports = CommandFactory.getCommand("GetAllUserReports");
            Object[] allReports = (Object[]) getAllUserReports.execute(this.user);
            initialiseListFromArray(allReports, directReportList);
            updateFieldValues();
        } catch (Exception e) {
            e.printStackTrace();
            AlertMessage.showMessage(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    @FXML
    private void initialiseFilters() throws Exception {
        Command getAllSkills = CommandFactory.getCommand("GetAllSkills");
        this.filterByRole.setItems(FXCollections.observableArrayList(JobRole.values()));
        this.filterBySkill.setItems(FXCollections.observableArrayList((Object[]) getAllSkills.execute()));
        this.filterBySkillLevel.setItems(FXCollections.observableArrayList(SkillLevel.values()));
    }

    @FXML
    private void clearFilters() throws Exception {
        initialize();
    }

    @FXML
    private void handleApplyFilters(ActionEvent actionEvent) {
        User[] filteredUserList = getFilteredUserList();
        initialiseListFromArray(filteredUserList, directReportList);
        updateFieldValues();
    }

    @FXML
    private User[] getFilteredUserList() {
        FilterDecorator filterByRoleDecorator = new FilterByRoleDecorator((JobRole) filterByRole.getValue());
        FilterDecorator filterBySkillDecorator = new FilterBySkillDecorator((Skill) filterBySkill.getValue());
        FilterDecorator filterBySkillLevelDecorator = new FilterBySkillLevelDecorator((SkillLevel) filterBySkillLevel.getValue());
        FilterableUserCollection userList = new UserListComponent(this.user.getAllReports());

        if (filterByRoleSelected()) {
            filterByRoleDecorator.setComponent(userList);
            userList = filterByRoleDecorator;
        }
        if (filterBySkillSelected()) {
            filterBySkillDecorator.setComponent(userList);
            userList = filterBySkillDecorator;
            if (filterBySkillLevelSelected()) {
                filterBySkillLevelDecorator.setComponent(userList);
                userList = filterBySkillLevelDecorator;
            }
        }
        return userList.getItems();
    }

    @FXML
    private void updateFieldValues() {
        if (noDirectReports()) {
            clearFields();
            return;
        }
        User currentDirectReport = (User) directReportList.getSelectionModel().getSelectedItem();
        directReportFirstName.setText(currentDirectReport.getFirstName());
        directReportLastName.setText(currentDirectReport.getLastName());
        directReportEmail.setText(currentDirectReport.getEmail());
        directReportJobRole.setText(currentDirectReport.getJobRole().toString());
        directReportSystemRole.setText(currentDirectReport.getSystemRole().toString());
        initialiseListFromArray(currentDirectReport.getStaffSkills(), directReportSkillList);
    }

    @FXML
    private void updateSkillFieldValues() {
        if (noDirectReportSkills()) {
            return;
        }
        StaffSkill selectedSkill = (StaffSkill) directReportSkillList.getSelectionModel().getSelectedItem();
        directReportSkillLevel.setText(selectedSkill.getLevel().toString());
        directReportSkillExpiryDate.setText(getSkillExpiryDateText(selectedSkill));
    }

    @FXML
    private void handleEditUser(ActionEvent actionEvent) throws IOException {
        if (noDirectReports()) {
            return;
        }
        Router.changeRouteToEdit(RouteNames.EDIT_USER_DETAILS, actionEvent,
                directReportList.getSelectionModel().getSelectedItem());
    }

    @FXML
    private void handleEditUserSkill(ActionEvent actionEvent) throws IOException {
        if (noDirectReportSkills()) {
            return;
        }
        Router.changeRouteToEdit(RouteNames.EDIT_USER_SKILL, actionEvent,
                directReportSkillList.getSelectionModel().getSelectedItem());
    }

    @FXML
    private void handleAddUserSkill(ActionEvent actionEvent) throws IOException {
        if (noDirectReports()) {
            return;
        }
        Router.changeRouteToEdit(RouteNames.ADD_USER_SKILL, actionEvent,
                directReportList.getSelectionModel().getSelectedItem());
    }

    private boolean noDirectReports() {
        return directReportList.getItems().isEmpty();
    }

    private boolean noDirectReportSkills() {
        return directReportSkillList.getItems().isEmpty();
    }

    private void clearFields() {
        this.directReportFirstName.setText("");
        this.directReportLastName.setText("");
        this.directReportEmail.setText("");
        this.directReportJobRole.setText("");
        initialiseListFromArray(new StaffSkill[0], directReportSkillList);
        this.directReportSkillLevel.setText("");
        this.directReportSkillExpiryDate.setText("");
    }

    private void initialiseGridPaneColumnConstraints() {
        ColumnConstraints column = new ColumnConstraints(COLUMN_WIDTH);
        column.setHgrow(Priority.NEVER);
        if (this.viewStaffGridPane.getColumnConstraints().isEmpty()) {
            for (int i = 0; i < this.viewStaffGridPane.getColumnCount(); i++) {
                this.viewStaffGridPane.getColumnConstraints().add(column);
            }
        }
    }

    private <T> void initialiseListFromArray(T[] itemArray, ListView<T> list) {
        ObservableList<T> items =
                FXCollections.observableArrayList(itemArray);
        list.setItems(items);
        list.getSelectionModel().select(0);
    }

    private String getSkillExpiryDateText(StaffSkill skill) {
        if (skill.getExpiryDate().isPresent()) {
            return skill.getExpiryDate().get().toString();
        } else {
            return "-";
        }
    }

    private boolean filterByRoleSelected() {
        return filterByRole.getValue() != null;
    }

    private boolean filterBySkillSelected() {
        return filterBySkill.getValue() != null;
    }

    private boolean filterBySkillLevelSelected() {
        return filterBySkillLevel.getValue() != null;
    }

}
