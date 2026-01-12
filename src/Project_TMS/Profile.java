package Project_TMS;

import database.TouristManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;
import javafx.stage.FileChooser;
import tourist.Tourist;

import java.io.*;
import java.nio.file.*;
import javafx.scene.Cursor;
import javafx.util.Duration;

public class Profile extends HBox {
    String stayl = "-fx-background-color: rgba(255, 255, 255, 0.5);"
            + "-fx-border-radius: 20px;"
            + "-fx-border-weight: 5px;"
            + "-fx-background-radius: 20px;"
            + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 15, 0.5, -3, 3);";
    
    String labelStyle = "-fx-font-size: 12px;"
                + "-fx-text-fill: black;"
                + "-fx-font-weight: bold;"
                + "-fx-font-family: Arial;";
    
    String darkBlueGradient2 = "-fx-background-color: linear-gradient(to right, rgb(0, 0, 30), rgb(0, 0, 100));";
    
    private TouristManager touristManager = new TouristManager();

    private ImageView profileImageView;

    public Profile(Tourist tourist) {
        setPadding(new Insets(30));
        setSpacing(30);
        setAlignment(Pos.CENTER);
        setStyle(darkBlueGradient2);

        VBox leftBox = new VBox(10);
        leftBox.setAlignment(Pos.CENTER);
        leftBox.setPrefWidth(400);
        leftBox.setStyle(stayl+" -fx-padding: 30;");

        profileImageView = new ImageView(new Image(tourist.getProfilePicture()));
        profileImageView.setFitWidth(120);
        profileImageView.setFitHeight(120);
        profileImageView.setPreserveRatio(true);

        Circle clip = new Circle(60, 60, 60);
        profileImageView.setClip(clip);
        profileImageView.setOnMouseClicked(e -> uploadNewProfilePic(tourist));
        Tooltip tooltip = new Tooltip("Click to change profile picture");
        tooltip.setStyle(
            "-fx-background-color: rgba(40, 40, 40, 0.9); " +
            "-fx-text-fill: white; " +
            "-fx-padding: 10px; " +
            "-fx-font-size: 14px; " +
            "-fx-background-radius: 5px; " +
            "-fx-border-radius: 5px;"
        );
        tooltip.setShowDelay(Duration.millis(300));
        tooltip.setHideDelay(Duration.millis(100));
        tooltip.setShowDuration(Duration.seconds(10));

        Tooltip.install(profileImageView, tooltip);

        Label nameLabel = new Label(tourist.getFullName().toUpperCase());
        nameLabel.setStyle(labelStyle+"-fx-font-size: 18px;");
        Label roleLabel = new Label("Tourist ID: "+tourist.getTouristID());
        roleLabel.setStyle(stayl+"-fx-text-fill: linear-gradient(to right, rgb(0, 0, 30), rgb(0, 0, 100)); -fx-border-color: #faec23; -fx-font-weight: bold;");
        roleLabel.setPrefWidth(150);
        roleLabel.setAlignment(Pos.CENTER);

        Label descLabel = new Label("Welcome to your profile. You can view your booking stats here.");
        descLabel.setTextFill(Color.DARKGRAY);
        descLabel.setWrapText(true);
        descLabel.setTextAlignment(TextAlignment.CENTER);
        descLabel.setMaxWidth(300);

        VBox statsBox = new VBox(10);
        statsBox.setAlignment(Pos.CENTER);

        String touristID = tourist.getTouristID();
        
        int totalBookings = touristManager.getTotalBookings(touristID);
        int paidBookings = touristManager.getPaidBookings(touristID);
        int unpaidBookings = touristManager.getUnpaidBookings(touristID);
        String recentBooking = touristManager.getMostRecentBookingDate(touristID);
        
        HBox rowHolder = new HBox(20, createStatBox(String.valueOf(totalBookings), "Tours Booked", 100 ),createStatBox(String.valueOf(paidBookings), "Paid Bookings", 100), createStatBox(String.valueOf(unpaidBookings), "Unpaid Bookings", 100));
        
        statsBox.getChildren().addAll(
            rowHolder,
            createStatBox(recentBooking, "Recent Booking", 200)
        );

        leftBox.getChildren().addAll(profileImageView, nameLabel, roleLabel, descLabel, statsBox);

        VBox rightBox = new VBox(20);
        rightBox.setAlignment(Pos.TOP_LEFT);
        rightBox.setPrefWidth(400);
        rightBox.setStyle(stayl+" -fx-padding: 30;");

        rightBox.getChildren().add(createEditableDetailsForm(tourist));

        this.getChildren().addAll(leftBox, rightBox);
    }

    private VBox createStatBox(String value, String label, int width) {
        VBox box = new VBox(5);
        box.setAlignment(Pos.CENTER);
        box.setPrefWidth(width);
        box.setStyle("-fx-background-color: #fafafa; -fx-padding: 15; -fx-background-radius: 10px; -fx-border-radius: 10px; -fx-border-color: #ddd;");

        Label valLabel = new Label(value);
        valLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        valLabel.setTextFill(Color.BLACK);

        Label nameLabel = new Label(label);
        nameLabel.setFont(Font.font("Arial", 12));
        nameLabel.setTextFill(Color.GRAY);
        nameLabel.setWrapText(true);
        nameLabel.setTextAlignment(TextAlignment.CENTER);

        box.getChildren().addAll(valLabel, nameLabel);
        return box;
    }

    private Label createInfoLabel(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("Arial", 14));
        label.setTextFill(Color.DARKGRAY);
        return label;
    }

    
    //nauupload to sa src/profiles need lang na-clean and build then run ulit yung program
    private void uploadNewProfilePic(Tourist tourist) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Choose Profile Picture");
        fileChooser.getExtensionFilters().addAll(
            new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg")
        );

        File selectedFile = fileChooser.showOpenDialog(this.getScene().getWindow());

        if (selectedFile != null) {
            try {
                Path destinationDir = Paths.get("src", "profiles");
                Files.createDirectories(destinationDir);

                Path destinationPath = destinationDir.resolve(selectedFile.getName());
                Files.copy(selectedFile.toPath(), destinationPath, StandardCopyOption.REPLACE_EXISTING);

                File copiedFile = destinationPath.toFile();
                profileImageView.setImage(new Image(copiedFile.toURI().toString()));
                
                tourist.setProfilePicture("profiles/"+selectedFile.getName());
                touristManager.updateTourist(tourist,tourist.getTouristID());
                
            }
            catch (IOException e) {
                System.err.println("Failed to copy or load image: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    
 private VBox createEditableDetailsForm(Tourist tourist) {
    VBox formSection = new VBox(10);
    formSection.setAlignment(Pos.TOP_LEFT);
    formSection.setStyle("-fx-padding: 10;");

    Label title = new Label("Tourist Details");
    title.setStyle(labelStyle+"-fx-text-fill: #faec23; -fx-font-size: 18px;");
    
    Label emailLabel = new Label("Email:");
        emailLabel.setStyle(labelStyle);
    Label phoneNumLabel = new Label("Phone Number:");
        phoneNumLabel.setStyle(labelStyle);
    Label birthdayLabel = new Label("Birthday:");
        birthdayLabel.setStyle(labelStyle);
    Label usernameLabel = new Label("Username:");
        usernameLabel.setStyle(labelStyle);
      
    Label newpassLabel = new Label("New Password:");
        newpassLabel.setStyle(labelStyle);
    newpassLabel.setVisible(false);
    Label confnewpassLabel = new Label("Confirm New Password:");
        confnewpassLabel.setStyle(labelStyle);
    confnewpassLabel.setVisible(false);

    TextField emailField = new TextField(tourist.getEmail());
    emailField.setEditable(false);

    TextField phoneField = new TextField(tourist.getPhoneNumber());
    phoneField.setEditable(false);

    TextField usernameField = new TextField(tourist.getUsername());
    usernameField.setEditable(false);
    usernameField.setDisable(true);

    DatePicker birthdayPicker = new DatePicker(tourist.getBirthday());
    birthdayPicker.setOnMouseClicked(event -> {
    if (birthdayPicker.isDisabled()) {
        event.consume();
        }
    });

    birthdayPicker.getEditor().setDisable(true);
    birthdayPicker.getEditor().setOpacity(1);
    birthdayPicker.setDisable(true);              

    PasswordField newPasswordField = new PasswordField();
    newPasswordField.setPromptText("New Password");
    newPasswordField.setVisible(false);

    PasswordField confirmPasswordField = new PasswordField();
    confirmPasswordField.setPromptText("Confirm New Password");
    confirmPasswordField.setVisible(false);

    ToggleGroup genderGroup = new ToggleGroup();
    RadioButton maleRadio = new RadioButton("Male");
    RadioButton femaleRadio = new RadioButton("Female");
    maleRadio.setToggleGroup(genderGroup);
    femaleRadio.setToggleGroup(genderGroup);
    maleRadio.setDisable(true);
    femaleRadio.setDisable(true);

    if ("Male".equalsIgnoreCase(tourist.getGender())) {
        maleRadio.setSelected(true);
    }
    else {
        femaleRadio.setSelected(true);
    }

    HBox genderBox = new HBox(10, new Label("Gender:"), maleRadio, femaleRadio);
    genderBox.setAlignment(Pos.CENTER_LEFT);

    Label errorLabel = new Label();
    errorLabel.setStyle("-fx-text-fill: #dc3545; -fx-font-weight: bold;");
    errorLabel.setVisible(false);

    Button toggleEditBtn = new Button("Update your details?");
    toggleEditBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #32017a; -fx-underline: true; -fx-cursor: hand;");
    Button saveButton = Util.createButton("Save Update", 120, Util.setButtonStyle("black", "10px", "rgba(25, 198, 36, 1)", "5px"));
    saveButton.setVisible(false);
    saveButton.setCursor(Cursor.HAND);

    toggleEditBtn.setOnAction(e -> {
        boolean editable = !emailField.isEditable();
        emailField.setEditable(editable);
        phoneField.setEditable(editable);
        maleRadio.setDisable(!editable);
        femaleRadio.setDisable(!editable);
        newPasswordField.setVisible(editable);
        confirmPasswordField.setVisible(editable);
        saveButton.setVisible(editable);
        
        newpassLabel.setVisible(editable);
        confnewpassLabel.setVisible(editable);
    });

    saveButton.setOnMouseEntered(e -> saveButton.setStyle(saveButton.getStyle()+"-fx-background-color: rgba(119, 231, 126, 1);"));
    saveButton.setOnMouseExited(e -> saveButton.setStyle(saveButton.getStyle()+"-fx-background-color: rgba(25, 198, 36, 1);"));

    saveButton.setOnAction(e -> {
        errorLabel.setVisible(false);
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();
        String gender = maleRadio.isSelected() ? "Male" : "Female";
        String newPass = newPasswordField.getText();
        String confirmPass = confirmPasswordField.getText();

        if (!newPass.isEmpty() && !newPass.matches("^(?=.*[A-Za-z])(?=.*\\d).{6,}$")) {
            errorLabel.setText("Password must be at least 6 characters, include letters and numbers.");
            errorLabel.setVisible(true);
            return;
        }
 
        if (!newPass.isEmpty() && !newPass.equals(confirmPass)) {
            errorLabel.setText("Passwords do not match.");
            errorLabel.setVisible(true);
            return;
        }

        if (email.isEmpty() || phone.isEmpty()) {
            errorLabel.setText("Email and phone cannot be empty.");
            errorLabel.setVisible(true);
            return;
        }

        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$")) {
            errorLabel.setText("Invalid email format.");
            errorLabel.setVisible(true);
            return;
        }

        if (!phone.matches("^\\d{10,11}$")) {
            errorLabel.setText("Invalid phone number.");
            errorLabel.setVisible(true);
            return;
        }

        tourist.setEmail(email);
        tourist.setPhoneNumber(phone);
        tourist.setGender(gender);
        if (!newPass.isEmpty()) {
            tourist.setPassword(newPass);
        }

        touristManager.updateTourist(tourist);
        Util.showAlert("Update Successful", "Profile details updated successfully.", Alert.AlertType.INFORMATION);
    });

    formSection.getChildren().addAll(
        title,
        toggleEditBtn,
        emailLabel, emailField,
        phoneNumLabel, phoneField,
        usernameLabel, usernameField,
        birthdayLabel, birthdayPicker,
        genderBox,
        newpassLabel, newPasswordField,
        confnewpassLabel, confirmPasswordField,
        errorLabel,
        saveButton
    );

    return formSection;
}



}
