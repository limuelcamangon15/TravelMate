package Project_TMS;


import database.TourManager;
import database.TouristManager;
import database.TransactionManager;
import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.Optional;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DateCell;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Dialog;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import tour.Tour;
import tourist.Tourist;
import transaction.BookingTransaction;

public class BookingForm {
    String darkBlueGradient2 = "-fx-background-color: linear-gradient(to right, rgb(0, 0, 30), rgb(0, 0, 100));";
    private TourManager tourManager = new TourManager();
    private TouristManager touristManager = new TouristManager();
    private TransactionManager transactionManager = new TransactionManager();
    
    public double tourguidePrice = 400.00, mealPrice = 100.00;
    
    String stayl = "-fx-background-color: rgba(255, 255, 255, 0.5);"
            + "-fx-border-radius: 20px;"
            + "-fx-border-weight: 5px;"
            + "-fx-background-radius: 20px;"
            + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 15, 0.5, -3, 3);";
 
    String radiusForConts = "-fx-border-radius: 10px;"
            + "-fx-background-radius: 10px;";
            
        String labelStyle = "-fx-font-size: 11px;"
                + "-fx-text-fill: black;"
                + "-fx-font-weight: bold;"
                + "-fx-font-family: Arial;";
        
        String fieldStyle = "-fx-font-size: 13px;"
                + "-fx-text-fill: black;"
                + "-fx-font-family: Arial;";
    
    public GridPane getBookingFormNode(BorderPane borderPane,BookTours bookTours, String tourID){
        
        Tourist tourist = touristManager.findTouristByUsername(Home.username);
        String touristID = tourist.getTouristID();
        Tour tour = tourManager.getTourById(tourID);
        
        
         ColumnConstraints c1 = new ColumnConstraints();
            c1.setPercentWidth(50);
         ColumnConstraints c2 = new ColumnConstraints();
            c2.setPercentWidth(50);
         RowConstraints r = new RowConstraints();
            r.setPercentHeight(10);
         RowConstraints r1 = new RowConstraints();
            r1.setPercentHeight(100);
         RowConstraints r2 = new RowConstraints();
            r2.setPercentHeight(10);
         GridPane gridCenter = new GridPane(10, 0);
            gridCenter.getColumnConstraints().addAll(c1,c2);
            gridCenter.getRowConstraints().addAll(r,r1,r2);  
            gridCenter.setPadding(new Insets(10,20,80,20));
            gridCenter.setMaxWidth(1200);
            
            
        Label tourNameLabel = new Label(tour.getName());
        tourNameLabel.setStyle(labelStyle+"-fx-text-fill: white; -fx-font-size: 40px;");
        HBox headerContainer = new HBox(tourNameLabel);
            
        //LEFT SIDE HOLDER OF ALL FIELDS CONTAINER
        VBox leftContainer = new VBox();
            leftContainer.setStyle(stayl);
            leftContainer.setSpacing(10);
            leftContainer.setPadding(new Insets(10,10,10,10));
            
            
            //TOP LEFT SIDE
            VBox topBoxLeft = new VBox();
                topBoxLeft.setStyle(stayl+radiusForConts);
                topBoxLeft.setPrefHeight(300);
                
                Label discountLabel = new Label("Tour Promo Discount: "+tour.getDiscountPercentage()+"%" );
                discountLabel.setStyle(stayl+"-fx-border-radius: 10px; -fx-text-fill: #faec23; -fx-border-color: #faec23; -fx-font-weight: bold;");
                discountLabel.setPrefWidth(200);
                discountLabel.setAlignment(Pos.CENTER);

                Label descriptionLabel = new Label("Description:");
                descriptionLabel.setStyle(labelStyle);
                TextArea descriptionArea = new TextArea(tour.getDescription());
                descriptionArea.setEditable(false);
                descriptionArea.setStyle(fieldStyle);
                descriptionArea.setWrapText(true);
                descriptionArea.setPrefRowCount(5);

                topBoxLeft.setPadding(new Insets(15));
                topBoxLeft.setSpacing(10);
                topBoxLeft.getChildren().addAll(discountLabel,descriptionLabel, descriptionArea);

                
            // CENTER LEFT SIDE    
            VBox centerBoxLeft = new VBox(3);
            centerBoxLeft.setStyle(stayl+radiusForConts);
            centerBoxLeft.setPrefHeight(400);
            centerBoxLeft.setPadding(new Insets(20));

            
            Label numTouristLabel = new Label("Number of Tourists (Max: 15):");
            numTouristLabel.setStyle(labelStyle);
            Spinner<Integer> numTouristSpinner = new Spinner<>(1, 15, 1);
            numTouristSpinner.setStyle(fieldStyle); 
            numTouristSpinner.setPrefWidth(150);

            Label tourDurationLabel = new Label("Tour Duration (Max Days: "+ tour.getMaxDuration()+"):");
            tourDurationLabel.setStyle(labelStyle);
            int maxDuration = tour.getMaxDuration(); 
            Spinner<Integer> tourDurationField = new Spinner<>();
            tourDurationField.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, maxDuration, 1));
            tourDurationField.setStyle(fieldStyle);
            tourDurationField.setPrefWidth(150);

            VBox touristsBox = new VBox(5, numTouristLabel, numTouristSpinner);
            VBox durationBox = new VBox(5, tourDurationLabel, tourDurationField);

            HBox topRowBox = new HBox(55, touristsBox, durationBox);
            topRowBox.setAlignment(Pos.CENTER_LEFT);

            Label dateLabel = new Label("Reservation Date:");
            dateLabel.setStyle(labelStyle);

            DatePicker datePicker = new DatePicker();
            datePicker.setStyle(fieldStyle);
            datePicker.setPrefWidth(Double.MAX_VALUE);
            datePicker.setDayCellFactory(picker -> new DateCell() {
            public void updateItem(LocalDate date, boolean empty) {
                super.updateItem(date, empty);
                if (date.isBefore(LocalDate.now())) {
                    setDisable(true);
                    setStyle("-fx-background-color: #cccccc;");
                    }
                }
            });

            Label transportLabel = new Label("Transportation:");
            transportLabel.setStyle(labelStyle);
            ComboBox<String> transportCombo = new ComboBox<>();
            transportCombo.getItems().setAll(tour.getTransportation());
            transportCombo.setStyle(fieldStyle);
            transportCombo.setPrefWidth(Double.MAX_VALUE);
            transportCombo.getSelectionModel().selectedIndexProperty().addListener((obs, oldVal, newVal) -> {
                if (newVal != null && newVal.intValue() >= 0) {
                    double price = tour.getTransportPrices().get(newVal.intValue());
                    transportLabel.setText(String.format("Transportation: ₱%.2f", price));
                } 
                else {
                    transportLabel.setText("Transportation:");
                }
            });

            Label accommodationLabel = new Label("Accommodation:");
            accommodationLabel.setStyle(labelStyle);
            ComboBox<String> accommodationCombo = new ComboBox<>();
            accommodationCombo.getItems().setAll(tour.getAccommodations());
            accommodationCombo.setStyle(fieldStyle);
            accommodationCombo.setPrefWidth(Double.MAX_VALUE);
            accommodationCombo.getSelectionModel().selectedIndexProperty().addListener((obs, oldVal, newVal) -> {
                if (newVal != null && newVal.intValue() >= 0) {
                    double price = tour.getAccommodationPrices().get(newVal.intValue());
                    accommodationLabel.setText(String.format("Accommodation: ₱%.2f", price));
                } 
                else {
                    accommodationLabel.setText("Accommodation:");
                }
            });

            centerBoxLeft.getChildren().addAll(
                topRowBox,
                dateLabel, datePicker,
                transportLabel, transportCombo,
                accommodationLabel, accommodationCombo
            );


                    
                
            //BOTTOM LEFT SIDE
            HBox bottomBoxLeft = new HBox();
            bottomBoxLeft.setPrefHeight(250);
            bottomBoxLeft.setStyle(stayl+radiusForConts);

            Region leftSpacer = new Region();
            Region rightSpacer = new Region();
            HBox.setHgrow(leftSpacer, Priority.ALWAYS);
            HBox.setHgrow(rightSpacer, Priority.ALWAYS);

           VBox addOnsContainer = new VBox();
            addOnsContainer.setPadding(new Insets(15));
            addOnsContainer.setSpacing(10);
            addOnsContainer.setAlignment(Pos.CENTER);

            Label addOnsLabel = new Label("Add-Ons");
            addOnsLabel.setStyle(labelStyle + "-fx-font-size: 18px;");

            CheckBox tourGuideCheck = new CheckBox("Tour Guide");
            tourGuideCheck.setStyle(labelStyle);

            CheckBox mealsCheck = new CheckBox("Meals");
            mealsCheck.setStyle(labelStyle);

            Label tourGuidePriceLabel = new Label();
            tourGuidePriceLabel.setStyle(labelStyle + "-fx-font-size: 11px;");
            Label mealsPriceLabel = new Label();
            mealsPriceLabel.setStyle(labelStyle + "-fx-font-size: 11px;");

            tourGuideCheck.selectedProperty().addListener((obs, wasSelected, isSelected) -> {
                if (isSelected) {
                    tourGuidePriceLabel.setText("Tour Guide Price: "+Util.formatCurrency(tourguidePrice));
                } 
                else {
                    tourGuidePriceLabel.setText("");
                }
            });

            mealsCheck.selectedProperty().addListener((obs, wasSelected, isSelected) -> {
                if (isSelected) {
                    mealsPriceLabel.setText("Meals Price: "+Util.formatCurrency(mealPrice));
                } 
                else {
                    mealsPriceLabel.setText("");
                }
            });

            HBox cbContainer = new HBox(tourGuideCheck, mealsCheck);
            cbContainer.setSpacing(10);
            cbContainer.setAlignment(Pos.CENTER);

            addOnsContainer.getChildren().addAll(
                addOnsLabel,
                tourGuidePriceLabel,
                mealsPriceLabel,
                cbContainer
            );


            bottomBoxLeft.getChildren().addAll(leftSpacer, addOnsContainer, rightSpacer);


            leftContainer.getChildren().addAll(topBoxLeft, centerBoxLeft, bottomBoxLeft);
            
             
            
        //RIGHT SIDE HOLDER OF ALL FIELDS CONTAINER
        VBox rightContainer = new VBox();
            rightContainer.setStyle(stayl);
            rightContainer.setSpacing(10);
            rightContainer.setPadding(new Insets(10,10,10,10));
            
            //TOP RIGHT
            VBox topBoxRight = new VBox();
                topBoxRight.setStyle(stayl+radiusForConts);
                topBoxRight.setPrefHeight(250);

                Label activitiesLabel = new Label("Activities:");
                activitiesLabel.setStyle(labelStyle);
                ComboBox<String> activitiesArea = new ComboBox<>();
                activitiesArea.getItems().setAll(tour.getActivities());
                activitiesArea.setStyle(fieldStyle);
                activitiesArea.setPrefWidth(Double.MAX_VALUE);
                activitiesArea.getSelectionModel().selectFirst();
                
                topBoxRight.setPadding(new Insets(15));
                topBoxRight.setSpacing(10);
                topBoxRight.getChildren().addAll(activitiesLabel, activitiesArea);
                
            //CENTER RIGHT
            VBox centerBoxRight = new VBox();
                centerBoxRight.setStyle(stayl+radiusForConts);
                centerBoxRight.setPrefHeight(350);
                
            Label contactPersonHeading = new Label("Contact Person Details");
            contactPersonHeading.setStyle(labelStyle+"-fx-font-size: 25px;");
            contactPersonHeading.setAlignment(Pos.CENTER_RIGHT);         
            
            Label firstNameLabel = new Label("First Name:");
            firstNameLabel.setStyle(labelStyle);
            TextField firstNameField = new TextField(tourist.getFirstName());
            firstNameField.setStyle(fieldStyle);
            
            Label lastNameLabel = new Label("Last Name:");
            lastNameLabel.setStyle(labelStyle);
            TextField lastNameField = new TextField(tourist.getLastName());
            lastNameField.setStyle(fieldStyle);
            
            Label contactNumberLabel = new Label("Contact Number:");
            contactNumberLabel.setStyle(labelStyle);
            TextField contactNumberField = new TextField(tourist.getPhoneNumber());
            contactNumberField.setStyle(fieldStyle);
            
            Label emailAddressLabel = new Label("Email Address:");
            emailAddressLabel.setStyle(labelStyle);

            TextField emailAddressField = new TextField(tourist.getEmail());
            emailAddressField.setStyle(fieldStyle);

            centerBoxRight.setPadding(new Insets(15));
            centerBoxRight.getChildren().addAll(contactPersonHeading,
                    firstNameLabel, firstNameField, 
                    lastNameLabel, lastNameField, 
                    contactNumberLabel, contactNumberField, 
                    emailAddressLabel, emailAddressField);
                
            //BOTTOM RIGHT
            VBox bottomBoxRight = new VBox();
                bottomBoxRight.setPrefHeight(300);
                bottomBoxRight.setStyle(stayl+radiusForConts);
            
                bottomBoxRight.setPadding(new Insets(15));
                
                Label additionalRequestLabel = new Label("Additional Request");
                additionalRequestLabel.setStyle(labelStyle);

                TextArea additionalRequestArea = new TextArea();
                additionalRequestArea.setStyle(fieldStyle);
                additionalRequestArea.setWrapText(true);
                additionalRequestArea.setPrefRowCount(5);

            bottomBoxRight.getChildren().addAll(additionalRequestLabel, additionalRequestArea);


            rightContainer.getChildren().addAll(topBoxRight, centerBoxRight, bottomBoxRight);
            

             
            HBox buttonContainer = new HBox();
                buttonContainer.setAlignment(Pos.CENTER_RIGHT);
                buttonContainer.setSpacing(15);
                buttonContainer.setScaleX(1.038);
                buttonContainer.setMaxWidth(685);
                buttonContainer.setPadding(new Insets(10,20,10,10));
                
                
            Button confirmButton = Util.createButton("Confirm", 120, Util.setButtonStyle("black", "13px", "rgba(25, 198, 36, 1)", "5px"));
                 
            Button cancelButton = Util.createButton("Cancel", 75, Util.setButtonStyle("white", "13px", "rgba(255, 255, 255, 0.3)", "5px"));

           confirmButton.setOnAction(e -> {
               
                String firstName = firstNameField.getText().trim();
                String lastName = lastNameField.getText().trim();
                String contactNumber = contactNumberField.getText().trim();
                String email = emailAddressField.getText().trim();
                String emailRegex = "^[\\w.-]+@[\\w.-]+\\.\\w{2,}$";
                
                String activity = activitiesArea.getValue();
                String transport = transportCombo.getValue();
                String accommodation = accommodationCombo.getValue();
                String date = datePicker.getValue() != null ? datePicker.getValue().toString() : "";

                StringBuilder errorMsg = new StringBuilder();

                if (firstName.isEmpty()) errorMsg.append("- First Name is required.\n");
                if (lastName.isEmpty()) errorMsg.append("- Last Name is required.\n");
                if (contactNumber.isEmpty()) errorMsg.append("- Contact Number is required.\n");
                if (email.isEmpty()) errorMsg.append("- Email Address is required.\n");
                else if (!email.matches(emailRegex)) errorMsg.append("- Email Address is not valid.\n");

                if (date.isEmpty()) errorMsg.append("- Reservation Date is required.\n");
                LocalDate reservDateForSQL = datePicker.getValue(); 
                
                if (transport == null || transport.isEmpty()) errorMsg.append("- Transportation must be selected.\n");
                if (accommodation == null || accommodation.isEmpty()) errorMsg.append("- Accommodation must be selected.\n");

                if (errorMsg.length() > 0) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Form Incomplete");
                    alert.setHeaderText("Please complete all required fields.");
                    alert.setContentText(errorMsg.toString());
                    alert.showAndWait();
                }
                else {
                    double accommodationPrice = 0;
                    double transportPrice = 0;
                    double tourGuidePrice = 0;
                    double mealsPrice = 0;

                    if (accommodation != null && !accommodation.isEmpty()) {
                        int accommodationIndex = accommodationCombo.getSelectionModel().getSelectedIndex();
                        if (accommodationIndex >= 0) {
                            accommodationPrice = tour.getAccommodationPrices().get(accommodationIndex);
                        }
                    }

                    if (transport != null && !transport.isEmpty()) {
                        int transportIndex = transportCombo.getSelectionModel().getSelectedIndex();
                        if (transportIndex >= 0) {
                            transportPrice = tour.getTransportPrices().get(transportIndex);
                        }
                    }

                    if (tourGuideCheck.isSelected()) {
                        tourGuidePrice = tourguidePrice;
                    }

                    if (mealsCheck.isSelected()) {
                        mealsPrice = mealPrice;
                    }

                    double basePrice = tour.getBasePrice();

                   double subtotal = basePrice + (accommodationPrice * numTouristSpinner.getValue())
                                     + (transportPrice * numTouristSpinner.getValue()) + tourGuidePrice + mealsPrice;
                   
                   double dscount = tour.getDiscountPercentage();
                   
                   double discountRate = dscount / 100.0;
                   double discountAmount = subtotal * discountRate;

                double totalPrice = subtotal - discountAmount;


                    
                    showUserFilledDetails(
                        borderPane,
                        tourNameLabel.getText(),
                        tour.getDescription(),
                        activity,
                        firstName,
                        lastName,
                        contactNumber,
                        email,
                        tourDurationField.getValue(),
                        numTouristSpinner.getValue(),
                        date,
                        transport,
                        accommodation,
                        tourGuideCheck.isSelected(),
                        mealsCheck.isSelected(),
                        additionalRequestArea.getText(),
                        accommodationPrice,
                        transportPrice,
                        tourGuidePrice,
                        mealsPrice, 
                        totalPrice,
                        discountAmount,dscount, touristID, tourID, reservDateForSQL
                    );
                }
            });

            
            confirmButton.setOnMouseEntered(e -> confirmButton.setStyle(Util.setButtonStyle("black", "13px", "rgba(119, 231, 126, 1)", "5px")));
            confirmButton.setOnMouseExited(e -> confirmButton.setStyle(Util.setButtonStyle("black", "13px", "rgba(25, 198, 36, 1)", "5px")));
            
            cancelButton.setOnAction(e ->{
                Home.borderPane.setCenter(bookTours.getBookToursNode(Home.borderPane));
            });
            cancelButton.setOnMouseEntered(e -> cancelButton.setStyle(Util.setButtonStyle("black", "13px", "rgba(255, 255, 255, 0.7)", "5px")));
            cancelButton.setOnMouseExited(e -> cancelButton.setStyle(Util.setButtonStyle("white", "13px", "rgba(255, 255, 255, 0.3)", "5px")));
            
            
            buttonContainer.getChildren().addAll(cancelButton, confirmButton);
            
            
            gridCenter.add(headerContainer, 0, 0);
            gridCenter.add(leftContainer, 0, 1);
            gridCenter.add(rightContainer, 1, 1);
            gridCenter.add(buttonContainer,1,2);
        
        return gridCenter;
    }
    
    
    

    private void showUserFilledDetails(BorderPane borderPane,
        String destination, String descript, String activity,
        String firstName, String lastName, String contact, String email,
        int duration, int touristCount, String reservationDate,
        String transport, String accommodation,
        boolean tourGuide, boolean meals,
        String additionalRequest,double accommodationPrice,
        double transportPrice,
        double tourGuidePrice,
        double mealsPrice, double totalBill, double discountAmount, double dscount, String touristID, String tourID, LocalDate reservDateForSQL
    ) {
        
        String stayl = "-fx-background-color: rgba(255, 255, 255, 0.5);"
                + "-fx-border-radius: 20px;"
                + "-fx-border-weight: 5px;"
                + "-fx-background-radius: 20px;"
                + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 15, 0.5, -3, 3);";

        String radiusForConts = "-fx-border-radius: 10px;"
                + "-fx-background-radius: 10px;";
    
    
        Date rd = (reservDateForSQL != null) ? Date.valueOf(reservDateForSQL) : null;
        
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Confirm Tour Booking");
        dialog.setHeaderText("Please review the entered details below:");
        dialog.getDialogPane().setMaxHeight(600);
        dialog.getDialogPane().setMaxWidth(500); 

        ScrollPane scroll = new ScrollPane();
        scroll.setFitToHeight(true);
        scroll.setFitToWidth(true);

        VBox mainVBox = new VBox(15);
        mainVBox.setStyle(stayl+radiusForConts);
        mainVBox.setPadding(new Insets(20));

        Label tourDetailsLabel = new Label("Tour Details");
        tourDetailsLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 17px; -fx-text-fill: darkblue;");
        HBox tourTypeBox = createFieldRow("Tour Name:", destination);
                
        Label tourDestLabel= new Label("Description:");
        tourDestLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px; -fx-text-fill: darkblue;");
        TextArea tourDestBox = new TextArea(descript);
        tourDestBox.setEditable(false);
        tourDestBox.setWrapText(true);
        tourDestBox.setPrefHeight(50);
        tourDestBox.setStyle(stayl);

        HBox itineraryArea = createFieldRow("Itinerary Activity:", activity);

        Label contactLabel = new Label("Contact Person Details");
        contactLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px; -fx-text-fill: darkblue;");
        HBox fnameBox = createFieldRow("First Name:", firstName);
        HBox lnameBox = createFieldRow("Last Name:", lastName);
        HBox contactBox = createFieldRow("Contact No:", contact);
        HBox emailBox = createFieldRow("Email Address:", email);

        HBox durationBox = createFieldRow("Tour Duration (days):", ""+duration);
        HBox touristsBox = createFieldRow("Number of Tourists:", ""+touristCount);
        HBox dateBox = createFieldRow("Reservation Date:", reservationDate);
        HBox transportBox = createFieldRow("Transportation:", transport != null ? transport : "Not selected");
        HBox accomBox = createFieldRow("Accommodation:", accommodation != null ? accommodation : "Not selected");

        Label addOnsLabel = new Label("Add-Ons");
        addOnsLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px; -fx-text-fill: darkblue;");
        HBox addOnBox = new HBox(20);
        addOnBox.getChildren().addAll(
            new Label("Tour Guide: " + (tourGuide ? "Yes" : "No")),
            new Label("Meals: " + (meals ? "Yes" : "No"))
        );
        addOnBox.setStyle("-fx-text-fill: white;");

        Label reqLabel = new Label("Additional Request:");
        reqLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px; -fx-text-fill: darkblue;");
        TextArea reqArea = new TextArea(additionalRequest);
        reqArea.setEditable(false);
        reqArea.setWrapText(true);
        reqArea.setPrefHeight(80);
        reqArea.setStyle("-fx-control-inner-background: #f0f0f0;");
        
        Label costSummaryLabel = new Label("Cost Summary");
        costSummaryLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        HBox accomPriceBox = createFieldRow("Accommodation Price:", Util.formatCurrency(accommodationPrice));
        HBox transportPriceBox = createFieldRow("Transportation Price:", "" + Util.formatCurrency(transportPrice));
        HBox tourGuidePriceBox = createFieldRow("Tour Guide Price:", ""+ (tourGuidePrice > 0 ? Util.formatCurrency(tourGuidePrice) : "Not Selected"));
        HBox mealsPriceBox = createFieldRow("Meals Price:", ""+ (mealsPrice > 0 ? Util.formatCurrency(mealsPrice) : "Not Selected"));
        HBox discountBox = createFieldRow("Discount ("+dscount+"%):", Util.formatCurrency(discountAmount));
        HBox totalPriceBox = createFieldRow("Total Price:", ""+ Util.formatCurrency(totalBill));

        mainVBox.getChildren().addAll(
            tourDetailsLabel, tourTypeBox, tourDestLabel,tourDestBox,itineraryArea,
            contactLabel, fnameBox, lnameBox, contactBox, emailBox,
            durationBox, touristsBox, dateBox, transportBox, accomBox,
            addOnsLabel, addOnBox,
            reqLabel, reqArea,costSummaryLabel, accomPriceBox, transportPriceBox, tourGuidePriceBox, mealsPriceBox, discountBox,totalPriceBox
        );

        scroll.setContent(mainVBox);
        dialog.getDialogPane().setContent(scroll);

        ButtonType confirmButton = new ButtonType("Confirm", ButtonBar.ButtonData.OK_DONE);
        ButtonType cancelButton = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);
        dialog.getDialogPane().getButtonTypes().addAll(confirmButton, cancelButton);

        dialog.showAndWait().ifPresent(response -> {
            if (response == confirmButton) {
                
                BookingTransaction thisTransaction = new BookingTransaction(transactionManager.generateTransactionID(), tourID, touristID,
                              firstName, lastName,
                              contact, email,
                              destination, duration, touristCount,
                              accommodation, transport,
                              rd, totalBill,
                              "Unpaid", new Timestamp(System.currentTimeMillis()), null,"Pending");
                              
               if(transactionManager.addTransaction(thisTransaction)){                 
                  proceedToPayment(borderPane, thisTransaction, discountAmount, dscount, accommodationPrice, transportPrice, tourGuidePrice, mealsPrice, totalBill);
               }
            } 
            else {
                
            }
        });
    }


    private HBox createFieldRow(String labelText, String valueText) {
        Label label = new Label(labelText);
        label.setPrefWidth(150);
        label.setStyle("-fx-font-weight: bold; -fx-text-fill: black;");
        Label value = new Label(valueText);
        value.setStyle("-fx-font-weight: bold; -fx-text-fill: black;");
        HBox row = new HBox(10, label, value);
        
        return row;
    }
      
    private void proceedToPayment(BorderPane borderPane, BookingTransaction thisTransaction, double discountAmount, double dscount, double accommodationPrice, double transportPrice,double tourGuidePrice,double mealsPrice, double totalBill) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Payment Option");
        alert.setHeaderText("Choose Payment Option");
        alert.setContentText("Would you like to pay now or pay later?");

        ButtonType payNowButton = new ButtonType("Pay Now", ButtonBar.ButtonData.YES);
        ButtonType payLaterButton = new ButtonType("Pay Later", ButtonBar.ButtonData.NO);

        alert.getButtonTypes().setAll(payNowButton, payLaterButton);

        Stage stage = (Stage) alert.getDialogPane().getScene().getWindow();
        stage.setOnCloseRequest(event -> event.consume());

        DialogPane dialogPane = alert.getDialogPane();
        dialogPane.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
            if (event.getCode() == KeyCode.ESCAPE) {
                event.consume();
            }
        });

        Optional<ButtonType> result = alert.showAndWait();

        if (result.isPresent()) {
            if (result.get() == payNowButton) {
                PaymentBillings pay = new PaymentBillings();     
                borderPane.setCenter(pay.getPaymentBillingsNode(borderPane, thisTransaction, discountAmount, dscount,accommodationPrice, transportPrice, tourGuidePrice, mealsPrice, totalBill));
                    
            }
            else if (result.get() == payLaterButton) {
                borderPane.setCenter(new BookTours().getBookToursNode(borderPane));

            }
        }
    }

}