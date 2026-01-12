package Project_TMS;

import database.TourManager;
import database.TouristManager;
import database.TransactionManager;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import tour.Tour;
import transaction.BookingTransaction;

public class PaymentBillings {
    boolean flag = false;
    String paymentMethodSelected;
    private final TourManager tourManager = new TourManager();
    private final TouristManager touristManager = new TouristManager();
    private final TransactionManager transactionManager = new TransactionManager();

    private TextField paymentField, accountNumberField;
    private ComboBox<String> paymentMethodCB;
    private Button processBtn;
    String darkBlueGradient2 = "-fx-background-color: linear-gradient(to right, rgb(0, 0, 30), rgb(0, 0, 100));";

     String stayl = "-fx-background-color: rgba(255, 255, 255, 0.5);"
            + "-fx-border-radius: 20px;"
            + "-fx-border-weight: 5px;"
            + "-fx-background-radius: 20px;"
            + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 15, 0.5, -3, 3);";
 
    String radiusForConts = "-fx-border-radius: 10px;"
            + "-fx-background-radius: 10px;";
    
    public VBox getPaymentBillingsNode(BorderPane borderPane, BookingTransaction thisTransaction, double discountAmount,
                                       double dscount, double accommodationPrice, double transportPrice, double tourGuidePrice,
                                       double mealsPrice, double totalBill) {

        Tour thisTour = tourManager.getTourById(thisTransaction.getTourID());
        String labelStyle = "-fx-font-size: 12px; -fx-text-fill: black; -fx-font-weight: bold; -fx-font-family: Arial;";

        VBox parentVBox = new VBox(35);
        parentVBox.setStyle(darkBlueGradient2);
        parentVBox.setPrefWidth(1000);

        Label header = new Label("Payment and Billings");
        header.setFont(Font.font("Arial", FontWeight.BOLD, 40));
        header.setTextFill(Color.WHITE);
        header.setPadding(new Insets(0, 0, 0, 30));

        HBox mainContainer = new HBox(20);
        mainContainer.setPadding(new Insets(20));
        mainContainer.setStyle(stayl+radiusForConts);
        mainContainer.setPrefHeight(450);
        mainContainer.setAlignment(Pos.CENTER);

        //left payment
        HBox leftBox = buildPaymentOverview(labelStyle, thisTour, discountAmount, dscount, accommodationPrice, transportPrice, tourGuidePrice, mealsPrice);

        //paymendsadasdasdas
        VBox rightBox = buildRightSection(labelStyle, thisTransaction);

        mainContainer.getChildren().addAll(leftBox, rightBox);
        parentVBox.getChildren().addAll(header, mainContainer);

        return parentVBox;
    }
    
        public VBox getPaymentBillingsNode(ScrollPane borderPane, BookingTransaction thisTransaction, double discountAmount,
                                       double dscount, double accommodationPrice, double transportPrice, double tourGuidePrice,
                                       double mealsPrice, double totalBill) {

        Tour thisTour = tourManager.getTourById(thisTransaction.getTourID());
        String labelStyle = "-fx-font-size: 12px; -fx-text-fill: black; -fx-font-weight: bold; -fx-font-family: Arial;";

        VBox parentVBox = new VBox(35);
        parentVBox.setStyle(darkBlueGradient2);
        parentVBox.setPrefWidth(1000);

        Label header = new Label("Payment and Billings");
        header.setFont(Font.font("Arial", FontWeight.BOLD, 40));
        header.setTextFill(Color.WHITE);
        header.setPadding(new Insets(0, 0, 0, 30));

        HBox mainContainer = new HBox(20);
        mainContainer.setPadding(new Insets(20));
        mainContainer.setStyle("-fx-background-color: #1a1a1a;");
        mainContainer.setPrefHeight(450);
        mainContainer.setAlignment(Pos.CENTER);

        //left payment
        HBox leftBox = buildPaymentOverview(labelStyle, thisTour, discountAmount, dscount, accommodationPrice, transportPrice, tourGuidePrice, mealsPrice);

        //paymendsadasdasdas
        VBox rightBox = buildRightSection(labelStyle, thisTransaction);

        mainContainer.getChildren().addAll(leftBox, rightBox);
        parentVBox.getChildren().addAll(header, mainContainer);

        return parentVBox;
    }
        
        public VBox getPaymentBillingsNodeSimpler(ScrollPane borderPane, BookingTransaction thisTransaction, Tour tour/*, double discountAmount,
                                       double dscount, double accommodationPrice, double transportPrice, double tourGuidePrice,
                                       double mealsPrice, double totalBill*/) {

            double transportPrice = 0;
            double accommodationPrice = 0;

            int len = tour.getAccommodationPrices().size();
            int len1 = tour.getTransportPrices().size();
            //int len2 = bookings.get().size();
            int len3 = tour.getAccommodationPrices().size();
            int len4 = tour.getAccommodationPrices().size();

            for(int i=0; i<len; i++){
                accommodationPrice += tour.getAccommodationPrices().get(i);
            }
            for(int i=0; i<len1; i++){
                transportPrice = tour.getTransportPrices().get(i);
            }
            
            
            
        Tour thisTour = tourManager.getTourById(thisTransaction.getTourID());
        String labelStyle = "-fx-font-size: 12px; -fx-text-fill: black; -fx-font-weight: bold; -fx-font-family: Arial;";

        VBox parentVBox = new VBox(35);
        parentVBox.setStyle(darkBlueGradient2);
        parentVBox.setPrefWidth(1000);

        Label header = new Label("Payment and Billings");
        header.setFont(Font.font("Arial", FontWeight.BOLD, 40));
        header.setTextFill(Color.WHITE);
        header.setPadding(new Insets(0, 0, 0, 30));

        HBox mainContainer = new HBox(20);
        mainContainer.setPadding(new Insets(20));
        mainContainer.setStyle("-fx-background-color: #1a1a1a;");
        mainContainer.setPrefHeight(450);
        mainContainer.setAlignment(Pos.CENTER);

        //left payment
        HBox leftBox = buildPaymentOverview(labelStyle, thisTour, tour.getTotalPrice(), accommodationPrice, transportPrice, thisTransaction);

        //paymendsadasdasdas
        VBox rightBox = buildRightSection(labelStyle, thisTransaction);

        mainContainer.getChildren().addAll(leftBox, rightBox);
        parentVBox.getChildren().addAll(header, mainContainer);

        return parentVBox;
    }

    private HBox buildPaymentOverview(String labelStyle, Tour tour, double discountAmount, double dscount,double accommodation, double transport, double guide, double meals) {
        HBox box = new HBox();
        box.setPadding(new Insets(20));
        box.setPrefWidth(500);
        box.setStyle("-fx-background-color: #f4dede; -fx-background-radius: 12px;");

        VBox categories = new VBox(15);
        categories.setMinWidth(300);
        VBox values = new VBox(15);
        values.setMinWidth(200);
        values.setAlignment(Pos.TOP_RIGHT);

        String[] labels = {"Payment Overview", "Tour Package/Itineraries", "Transportation", "Accommodation", "Tour Guide", "Meals","Discount ("+dscount+"%)"};
        String[] amounts = {"", Util.formatCurrency(tour.getBasePrice()),
                Util.formatCurrency(transport), Util.formatCurrency(accommodation),
                Util.formatCurrency(guide), Util.formatCurrency(meals), String.valueOf(discountAmount)};

        for (int i = 0; i < labels.length; i++) {
            Label lbl = new Label(labels[i]);
            lbl.setStyle(labelStyle + (i == 0 ? "-fx-font-size: 23px;" : "-fx-font-size: 18px;"));
            if (i == 0) {
                lbl.setPadding(new Insets(15, 0, 20, 0));
            }
            categories.getChildren().add(lbl);

            Label val = new Label(amounts[i]);
            val.setStyle(labelStyle + (i == 0 ? "-fx-font-size: 23px;" : "-fx-font-size: 18px;"));
            if (i == 0) {
                val.setPadding(new Insets(15, 0, 20, 0));
            }
            values.getChildren().add(val);
        }

        box.getChildren().addAll(categories, values);
        return box;
    }
    
    /////wag burahin///
    private HBox buildPaymentOverview(String labelStyle, Tour tour, double totalPrice ,double accommodation, double transport, BookingTransaction transaction) {
        HBox box = new HBox();
        box.setPadding(new Insets(20));
        box.setPrefWidth(500);
        box.setStyle("-fx-background-color: #f4dede; -fx-background-radius: 12px;");

        VBox categories = new VBox(15);
        categories.setMinWidth(300);
        VBox values = new VBox(15);
        values.setMinWidth(200);
        values.setAlignment(Pos.TOP_RIGHT);

        String[] labels = {"Payment Overview", "Tour Package/Itineraries", "Transportation", "Accommodation", "Others"};
        String[] amounts = {"", Util.formatCurrency(tour.getBasePrice()),
                Util.formatCurrency(transport), Util.formatCurrency(accommodation),
                Util.formatCurrency(transaction.getTotalBill()-(tour.getBasePrice()+transport+accommodation)), /*Util.formatCurrency(meals), String.valueOf(discountAmount)*/};

        for (int i = 0; i < labels.length; i++) {
            Label lbl = new Label(labels[i]);
            lbl.setStyle(labelStyle + (i == 0 ? "-fx-font-size: 23px;" : "-fx-font-size: 18px;"));
            if (i == 0) {
                lbl.setPadding(new Insets(15, 0, 20, 0));
            }
            categories.getChildren().add(lbl);

            Label val = new Label(amounts[i]);
            val.setStyle(labelStyle + (i == 0 ? "-fx-font-size: 23px;" : "-fx-font-size: 18px;"));
            if (i == 0) {
                val.setPadding(new Insets(15, 0, 20, 0));
            }
            values.getChildren().add(val);
        }

        box.getChildren().addAll(categories, values);
        return box;
    }

    private VBox buildRightSection(String labelStyle, BookingTransaction transaction) {
        VBox rightBox = new VBox(20);
        rightBox.setPadding(new Insets(20));
        rightBox.setPrefWidth(350);
        rightBox.setStyle("-fx-background-color: black; -fx-background-radius: 12;");

        Label title = new Label("Total Bill");
        title.setTextFill(Color.WHITE);
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        //dur tourist count
        GridPane infoGrid = new GridPane();
        infoGrid.setVgap(15);
        infoGrid.setHgap(10);

        Label durationLabel = new Label("Duration:");
        durationLabel.setStyle(labelStyle + "-fx-text-fill: white; -fx-font-weight: normal;");
        Label durationValue = new Label(String.valueOf(transaction.getDuration()));
        durationValue.setStyle(labelStyle + "-fx-text-fill: white;");

        Label touristsLabel = new Label("No. of Tourists:");
        touristsLabel.setStyle(labelStyle + "-fx-text-fill: white; -fx-font-weight: normal;");
        Label touristsValue = new Label(String.valueOf(transaction.getNumOfTourists()));
        touristsValue.setStyle(labelStyle + "-fx-text-fill: white;");

        infoGrid.add(durationLabel, 0, 0);
        infoGrid.add(durationValue, 1, 0);
        infoGrid.add(touristsLabel, 0, 1);
        infoGrid.add(touristsValue, 1, 1);

        //total amountbox
        VBox amountBox = new VBox(10);
        amountBox.setPadding(new Insets(20));
        amountBox.setStyle("-fx-background-color: #4b4b4b; -fx-background-radius: 10;");

        Label totalLabel = new Label("Total Amount Due:");
        totalLabel.setTextFill(Color.WHITE);
        totalLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 14));

        Label amount = new Label(Util.formatCurrency(transaction.getTotalBill()));
        amount.setTextFill(Color.WHITE);
        amount.setFont(Font.font("Arial", FontWeight.BOLD, 24));

        amountBox.getChildren().addAll(totalLabel, amount);

        //payment form
        VBox paymentForm = buildPaymentForm(labelStyle, transaction);

        //buttons
        HBox buttonBox = new HBox(20);
        buttonBox.setPadding(new Insets(10));
        buttonBox.setAlignment(Pos.CENTER_RIGHT);

        Button cancelBtn = new Button("Cancel");
        cancelBtn.setPrefWidth(100);
        cancelBtn.setStyle("-fx-background-color: #777; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8;");

        processBtn = new Button("Process Payment");
        processBtn.setPrefWidth(150);
        processBtn.setStyle("-fx-background-color: green; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8;");

        //events
        cancelBtn.setOnAction(e -> confirmPayLater(transaction));
        processBtn.setOnAction(e -> processPayment(transaction));

        buttonBox.getChildren().addAll(cancelBtn, processBtn);
        rightBox.getChildren().addAll(title, infoGrid, amountBox, paymentForm, buttonBox);
        return rightBox;
    }

    private VBox buildPaymentForm(String labelStyle, BookingTransaction transaction) {
        VBox formContainer = new VBox(10);
        formContainer.setPadding(new Insets(10, 20, 20, 20));
        formContainer.setStyle("-fx-background-color: #333333; -fx-border-radius: 15px;");

        Label methodLabel = new Label("Mode of Payment:");
        methodLabel.setStyle(labelStyle + "-fx-text-fill: white;");

        ObservableList<String> methods = FXCollections.observableArrayList("GCash", "Credit Card", "Cash");
        paymentMethodCB = new ComboBox<>(methods);
        paymentMethodCB.setPrefWidth(300);
        paymentMethodCB.setPromptText("Select Payment Method");

        VBox methodBox = new VBox(5, methodLabel, paymentMethodCB);

        accountNumberField = new TextField();
        accountNumberField.setPromptText("Enter Account Number");
        accountNumberField.setVisible(false);

        paymentField = new TextField();
        paymentField.setPromptText("Enter Payment Here");
        paymentField.setVisible(false);
        paymentField.setTextFormatter(new TextFormatter<>(change ->
                change.getControlNewText().matches("\\d*(\\.\\d{0,2})?") ? change : null
        ));

        // Event Listeners
        paymentMethodCB.setOnAction(e -> updateFieldVisibility());
        accountNumberField.textProperty().addListener((obs, oldVal, newVal) -> validatePaymentFields(transaction));
        paymentField.textProperty().addListener((obs, oldVal, newVal) -> validatePaymentFields(transaction));

        HBox methodWrapper = new HBox(30, methodBox);
        methodWrapper.setAlignment(Pos.CENTER_LEFT);
        formContainer.getChildren().addAll(methodWrapper, accountNumberField, paymentField);
       
       return formContainer;
    }

    private void updateFieldVisibility() {
        String selected = paymentMethodCB.getValue();
        boolean needsAccount = selected != null && (selected.equals("GCash") || selected.equals("Credit Card"));

        accountNumberField.setVisible(needsAccount);
        if (!needsAccount) {
            accountNumberField.clear();
        }
        
        paymentMethodSelected = selected;
        paymentField.setVisible(true);
    }

    private void validatePaymentFields(BookingTransaction transaction) {
        String selected = paymentMethodCB.getValue();
        boolean needsAccount = selected != null && (selected.equals("GCash") || selected.equals("Credit Card"));

        boolean validAccount = !needsAccount || !accountNumberField.getText().trim().isEmpty();
        boolean validPayment = false;

        try {
            double entered = Double.parseDouble(paymentField.getText().trim());
            validPayment = entered >= transaction.getTotalBill();
            paymentField.setStyle(validPayment ? "" : "-fx-border-color: red;");
        }
        catch (NumberFormatException e) {
            paymentField.setStyle("-fx-border-color: red;");
        }

        flag = validAccount && validPayment;
    }
    
    private void confirmPayLater(BookingTransaction transaction) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirm Pay Later");
        alert.setHeaderText("Are you sure you want to cancel payment and proceed to pay later?");
        alert.setContentText("Your booking will be marked as unpaid, and you can complete the payment later.");

        alert.showAndWait().ifPresent(response -> {
            if (response.getButtonData().isDefaultButton()) {
                Util.showAlert("Payment Cancelled", "Your booking has been saved. You can pay it later.", Alert.AlertType.INFORMATION);
                //Home.borderPane.setCenter(new BookTours().getBookToursNode(Home.borderPane));
                Login.home.tours();
                Login.home.changeButtonStyle(1);
            }
        });
    }


    private void processPayment(BookingTransaction transaction) {
        validatePaymentFields(transaction);

        if (!flag) {
            Util.showAlert("Validation Error", "Please ensure all payment details are filled out correctly.", Alert.AlertType.WARNING);
            return;
        }

        try {
            double amountPaid = Double.parseDouble(paymentField.getText().trim());
            double total = transaction.getTotalBill();

            if (amountPaid < total) {
                Util.showAlert("Incomplete Payment", "Payment must cover the total bill.", Alert.AlertType.WARNING);
            } 
            else {
                double change = amountPaid - total;

                transaction.setPaymentMethod(paymentMethodCB.getValue());
                transaction.setPaymentStatus("Paid");
                
                transactionManager.updateTransaction(transaction.getTransactionID(), transaction.getPaymentMethod(), transaction.getPaymentStatus());

                Util.showAlert("Payment Successful",
                    "Thank you for booking, payment successful!\nChange: " + Util.formatCurrency(change),
                    Alert.AlertType.INFORMATION
                );

                //Home.borderPane.setCenter(new BookTours().getBookToursNode(Home.borderPane));
                Login.home.tours();
                Login.home.changeButtonStyle(1);
            }

        } 
        catch (NumberFormatException e) {
            Util.showAlert("Invalid Input", "Please enter a valid payment amount.", Alert.AlertType.ERROR);
        }
    }
}
