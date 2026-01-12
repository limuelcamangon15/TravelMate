package Project_TMS;

import database.FeedbackManager;
import database.TourManager;
import database.TouristManager;
import database.TransactionManager;
import feedback.Feedback;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.scene.text.TextFlow;
import tour.Tour;
import tourist.Tourist;
import transaction.BookingTransaction;

public class History extends ScrollPane{
    
    List<TourTrackingDisplay> feedbackDisplay = new ArrayList<TourTrackingDisplay>();
    Button[] filterButton = new Button[4];
    
    VBox feedbackPane = new VBox(20);
    HBox filterButtonContainer = new HBox(30);
    
    
    public History(){
        filterButton[0] = Util.createButton("All", 100, Util.setButtonStyle("black", "12px", "rgba(25, 198, 36, 1)", "100px"));
        filterButton[1] = Util.createButton("Cancelled", 100, Util.setButtonStyle("white", "12px", "rgba(255, 255, 255, 0.2)", "100px"));
        filterButton[2] = Util.createButton("Unpaid", 100, Util.setButtonStyle("white", "12px", "rgba(255, 255, 255, 0.2)", "100px"));
        filterButton[3] = Util.createButton("Paid", 100, Util.setButtonStyle("white", "12px", "rgba(255, 255, 255, 0.2)", "100px"));
        
        filterButtonContainer.getChildren().addAll(
            filterButton[0],
            filterButton[1],
            filterButton[2],
            filterButton[3]
        );
                
        feedbackPane.getChildren().add(filterButtonContainer);
                
       refresh();
       
        
        
        setContent(feedbackPane);
        
        TourManager tourManager = new TourManager();
        
        filterButton[0].setOnAction(e->{
            
            refresh();
            changeButtonStyle(0);
            filterButton[0].setStyle(filterButton[1].getStyle()+"-fx-background-color: #d19e11;");
        });
        filterButton[1].setOnAction(e->{
            refresh(1);
            changeButtonStyle(1);
            filterButton[1].setStyle(filterButton[1].getStyle()+"-fx-background-color: #d19e11;");
        });
        filterButton[2].setOnAction(e->{
            refresh(2);
            changeButtonStyle(2);
            filterButton[2].setStyle(filterButton[1].getStyle()+"-fx-background-color: #d19e11;");
        });
        filterButton[3].setOnAction(e->{
            refresh(3);
            changeButtonStyle(3);
            filterButton[3].setStyle(filterButton[1].getStyle()+"-fx-background-color: #d19e11;");
        });
        
    }
    
    public void refresh(){
        
        feedbackPane.setStyle("-fx-background-color: linear-gradient(to right, rgb(0, 0, 30), rgb(0, 0, 100));");
        setStyle("-fx-background-color: linear-gradient(to right, rgb(0, 0, 30), rgb(0, 0, 100));");
        setFitToHeight(true);
        
        setFitToWidth(true);
        
        feedbackPane.setFillWidth(false);
        feedbackPane.setAlignment(Pos.CENTER);
        

        for(int i = 0; i<feedbackDisplay.size(); i++){

            feedbackPane.getChildren().remove(feedbackDisplay.get(i));
        }
        feedbackDisplay.clear();
        
       TransactionManager transactionManager = new TransactionManager();
       TouristManager touristManager = new TouristManager();
       TourManager tourManager = new TourManager();
               
       Tourist tourist = touristManager.findTouristByUsername(Home.username);
       
       List<BookingTransaction> bookings = transactionManager.getTransactionByTouristId(tourist.getTouristID());
       
        for(int i = 0; i<bookings.size(); i++){
            Tour tour = tourManager.getTourById(bookings.get(i).getTourID());
            String tourName = tour.getName();
            String description = tour.getDescription();
            String imgPath = tour.getImagePath();
            String paymentStatus = bookings.get(i).getPaymentStatus();
            String status = bookings.get(i).getStatus();
            Date bookDate = bookings.get(i).getReservationDate();
            double price = bookings.get(i).getTotalBill();
            
            feedbackDisplay.add(new TourTrackingDisplay(status,tourName, description, paymentStatus, bookDate, Util.formatCurrency(price), imgPath, bookings.get(i), tour, this));
            feedbackPane.getChildren().add(feedbackDisplay.get(i));
        }
        if(feedbackDisplay.size()>0)
            feedbackPane.setMargin(feedbackDisplay.get(0), new Insets(20,0,0,0));
        
        feedbackPane.setMargin(filterButtonContainer, new Insets(25,0,0,0));
        
        setFitToHeight(true);
        feedbackPane.setAlignment(Pos.TOP_CENTER);
    }
    
    public void refresh(int sortingIndex){
        /*
        0 all
        1 cancelled
        2 unpaid
        3 paid
        */
        feedbackPane.setStyle("-fx-background-color: linear-gradient(to right, rgb(0, 0, 30), rgb(0, 0, 100));");
        setStyle("-fx-background-color: linear-gradient(to right, rgb(0, 0, 30), rgb(0, 0, 100));");
        setFitToHeight(true);
        
        setFitToWidth(true);
        
        feedbackPane.setFillWidth(false);
        feedbackPane.setAlignment(Pos.CENTER);
        

        for(int i = 0; i<feedbackDisplay.size(); i++){

            feedbackPane.getChildren().remove(feedbackDisplay.get(i));
        }
        feedbackDisplay.clear();
        
       TransactionManager transactionManager = new TransactionManager();
       TouristManager touristManager = new TouristManager();
       TourManager tourManager = new TourManager();
               
       Tourist tourist = touristManager.findTouristByUsername(Home.username);
       
       List<BookingTransaction> bookings = transactionManager.getTransactionByTouristId(tourist.getTouristID());
       
        for(int i = 0; i<bookings.size(); i++){
            
            Tour tour = tourManager.getTourById(bookings.get(i).getTourID());
            String tourName = tour.getName();
            String description = tour.getDescription();
            String imgPath = tour.getImagePath();
            String paymentStatus = bookings.get(i).getPaymentStatus();
            String status = bookings.get(i).getStatus();
            Date bookDate = bookings.get(i).getReservationDate();
            double price = bookings.get(i).getTotalBill();
            
            feedbackDisplay.add(new TourTrackingDisplay(status,tourName, description, paymentStatus, bookDate, Util.formatCurrency(price), imgPath, bookings.get(i), tour, this));
            
            if(sortingIndex == 1){
                if(bookings.get(i).getStatus().equalsIgnoreCase("Cancelled"))
                {
                    
                    feedbackPane.getChildren().add(feedbackDisplay.get(i));
                }
            }
            else if(sortingIndex == 2){
                if(bookings.get(i).getPaymentStatus().equalsIgnoreCase("Unpaid")&&bookings.get(i).getStatus().equalsIgnoreCase("Pending"))
                {
                    feedbackPane.getChildren().add(feedbackDisplay.get(i));
                }
            }
            else if(sortingIndex == 3){
                if(bookings.get(i).getPaymentStatus().equalsIgnoreCase("Paid")&&bookings.get(i).getStatus().equalsIgnoreCase("Pending"))
                {
                    feedbackPane.getChildren().add(feedbackDisplay.get(i));
                }
            }
            
        }
        if(feedbackDisplay.size()>0)
            feedbackPane.setMargin(feedbackDisplay.get(0), new Insets(20,0,0,0));
        
        feedbackPane.setMargin(filterButtonContainer, new Insets(25,0,0,0));
        
        setFitToHeight(true);
        feedbackPane.setAlignment(Pos.TOP_CENTER);
    }
    
        private void changeButtonStyle(int index){
            for(int i=0; i<filterButton.length; i++){
                if(i == index)
                    filterButton[i].setStyle(Util.setButtonStyle("black", "12px", "rgba(25, 198, 36, 1)", "100px"));
                else
                    filterButton[i].setStyle(Util.setButtonStyle("white", "12px", "rgba(255, 255, 255, 0.2)", "100px"));
            }
        
        }
    
}

class TourTrackingDisplay extends HBox{

    public TourTrackingDisplay(String status,String tourName, String tourDescription, String paymentStatus, Date bookDate, 
            String price, String imagePath, BookingTransaction bookings, Tour tour, History historyPane) {
        setFillHeight(false);
        setAlignment(Pos.CENTER_LEFT);
        setSpacing(20);
        setPrefSize(900, 155);
        
        
        Pane imagePane = new Pane();
        VBox infoPane = new VBox(0);
        VBox detailsPane = new VBox(); 
        VBox descriptionPane = new VBox();
        HBox pricePane = new HBox();
        pricePane.setPadding(new Insets(5,10,10,0));
        pricePane.setAlignment(Pos.CENTER_RIGHT);
        BorderPane descriptionNpricePane = new BorderPane();
        descriptionNpricePane.setStyle("-fx-background-color: black; -fx-background-radius: 10px;");
        descriptionNpricePane.setTop(descriptionPane);
        descriptionNpricePane.setBottom(pricePane);
        
        Label tourLabel = new Label(tourName);
        Label descriptionLabel = new Label(tourDescription);
        Label priceLabel = new Label(price);
        Label statusLabel = new Label("Status: "+paymentStatus);
        Label bookDateLabel = new Label("Book Date: "+bookDate);
       
        //buttons
        Button feedbackButton = Util.createButton("Leave a Feedback", 130, Util.setButtonStyle("white", "10px", "rgba(1, 17, 6, 0.77)", "10px", "none"));
        Button payButton = Util.createButton("Pay", 120, Util.setButtonStyle("black", "11px", "#1DF700", "10px"));
        Button cancelButton = Util.createButton("Cancel", 120, Util.setButtonStyle("black", "11px", "#EE2F32", "10px"));
        payButton.setPrefHeight(30);
        cancelButton.setPrefHeight(30);
        feedbackButton.setPrefHeight(15);
        
        feedbackButton.setOnAction(e ->{ 
            Dialog <Void> comsec = showFeedbackArea(bookings, tour);
            comsec.showAndWait();
                });
        
        HBox buttonContainer = new HBox();
        int marginOffset = 0;
        buttonContainer.getChildren().add(cancelButton);
        buttonContainer.getChildren().add(payButton);
        if(paymentStatus.equalsIgnoreCase("Paid")){
             payButton.setDisable(true);
        }
           
            
        buttonContainer.setPrefHeight(50);
        buttonContainer.setSpacing(7);   
        
        detailsPane.setFillWidth(false);
        detailsPane.setAlignment(Pos.CENTER);
        
        infoPane.setPrefSize(500, 120);
        detailsPane.setPrefSize(450, 110);
        descriptionPane.setPrefSize(466, 40);
        imagePane.setPrefSize(400, 115);
        
        tourLabel.setPrefWidth(230);
        bookDateLabel.setPrefWidth(150);
        statusLabel.setPrefWidth(270);
        
        String labelStyle = "-fx-text-fill: black;"
                 + "-fx-font-size: 12px;"
                + "-fx-font-weight: 800;"
                + "-fx-font-family: Arial;";
        
        tourLabel.setStyle(labelStyle); 
        descriptionLabel.setStyle("-fx-text-fill: white;"
                 + "-fx-font-size: 10px;"
                + "-fx-font-weight: 800");
        statusLabel.setStyle(labelStyle);
        bookDateLabel.setStyle(labelStyle);
        priceLabel.setStyle(labelStyle+"-fx-font-weight: bold; -fx-text-fill: green; -fx-font-size: 16px;");
        
        
        detailsPane.setStyle("-fx-background-color: rgba(29,247,0, 0.42);"
                + "-fx-background-radius: 10px;");
        imagePane.setStyle("-fx-background-color: black;"
                        + "-fx-background-image: url('"+imagePath+"');"
                        + "-fx-background-radius: 20px;"
                        + "-fx-border-radius: 20px;"
                        + "-fx-background-size: cover;");
        
        setStyle("-fx-background-color: #D9D9D9;"
                + "-fx-background-radius: 10px");
        
        
        descriptionPane.getChildren().add(descriptionLabel);
        pricePane.getChildren().add(priceLabel);
        descriptionPane.setMargin(descriptionLabel, new Insets(5,0,0,5));
        
        HBox bottom = new HBox();
        HBox feedbackNdateContainer = new HBox(feedbackButton,bookDateLabel);
        feedbackNdateContainer.setSpacing(7);
        
        HBox top = new HBox();
        top.setPadding(new Insets(2,5,2,5));
        bottom.setPadding(new Insets(10,0,0,0));
        bottom.setAlignment(Pos.CENTER_RIGHT);
        
        top.getChildren().addAll(tourLabel, feedbackNdateContainer);
        
        bottom.getChildren().addAll(statusLabel, buttonContainer);
        
        detailsPane.getChildren().addAll(top,descriptionNpricePane);
        
        infoPane.getChildren().addAll(detailsPane, bottom);
        
        getChildren().add(imagePane);
        getChildren().add(infoPane);
        
        setMargin(imagePane, new Insets(0,0,0,10));
        setMargin(infoPane, new Insets(0,10,0,0));
        
        if(status.equalsIgnoreCase("Cancelled"))
        {
            payButton.setStyle(Util.setButtonStyle("black", "14px", "gray", "10px", "none"));
            cancelButton.setStyle(Util.setButtonStyle("black", "14px", "gray", "10px", "none"));
            feedbackButton.setDisable(true);
            payButton.setDisable(true);
            cancelButton.setDisable(true);
            
            descriptionNpricePane.setStyle("-fx-background-color: darkgray; -fx-background-radius: 10px;");
            setStyle("-fx-background-color: gray;"
                + "-fx-background-radius: 10px");
            detailsPane.setStyle("-fx-background-color: lightgray;"
                + "-fx-background-radius: 10px;");
        }
        
        payButton.setOnAction(e->{
            PaymentBillings pay = new PaymentBillings();
            historyPane.setContent(pay.getPaymentBillingsNodeSimpler(historyPane, bookings, tour)); 
        });
        
        cancelButton.setOnAction(e -> {
            TransactionManager transactionManager = new TransactionManager();
            TourManager tourManager = new TourManager();

            String transactionId = bookings.getTransactionID();

            Alert alert = new Alert(Alert.AlertType.WARNING,
                "Are you sure you want to cancel \"" + tourName + "\"?",
                ButtonType.YES, ButtonType.NO);
            alert.showAndWait();

            if (alert.getResult() == ButtonType.YES) {
                boolean isCancelled = transactionManager.cancelTransaction(transactionId);
                Alert alertConfirm = new Alert(Alert.AlertType.CONFIRMATION);

                if (isCancelled) {
                    String message;
                    if (bookings.getPaymentStatus().equalsIgnoreCase("Unpaid")) {
                        message = "Tour " + transactionId + " cancelled.";
                    } else {
                        double refund = bookings.getTotalBill();
                        message = "Tour " + transactionId + " cancelled.\n\nRefunded: " + Util.formatCurrency(refund);
                    }

                    alertConfirm.setContentText(message);
                    alertConfirm.show();
                    historyPane.refresh();
                } else {
                    alertConfirm.setAlertType(Alert.AlertType.WARNING);
                    alertConfirm.setContentText("There was an error during cancellation.");
                    alertConfirm.show();
                }
            }
        });


    }
    
     private Dialog<Void> showFeedbackArea(
             BookingTransaction bookingTransaction,
             Tour tour
     ) {
            
            String labelStyle = "-fx-font-size: 12px; "
                + "-fx-text-fill: white; "
                + "-fx-font-weight: bold; "
                + "-fx-font-family: Arial; "; 
            
            Dialog<Void> dialog = new Dialog<>();
            dialog.setTitle("Feedback");
            dialog.getDialogPane().setStyle("-fx-background-color: linear-gradient(to right, rgb(0, 0, 30), rgb(0, 0, 100));");

            ButtonType closeType = new ButtonType("Close", ButtonBar.ButtonData.CANCEL_CLOSE);
            ButtonType sendType = new ButtonType("Send", ButtonBar.ButtonData.OK_DONE);

            dialog.getDialogPane().getButtonTypes().addAll( closeType,sendType);

            Button sendButton = (Button) dialog.getDialogPane().lookupButton(sendType);
            sendButton.setDefaultButton(true);
            sendButton.setCursor(Cursor.HAND);
            sendButton.setStyle(Util.setButtonStyle("black", "14px", "rgba(25, 198, 36, 1)", "5px", "none"));
            sendButton.setOnMouseEntered(e -> sendButton.setStyle(sendButton.getStyle()+"-fx-background-color: rgba(119, 231, 126, 1);"));
            sendButton.setOnMouseExited(e -> sendButton.setStyle(sendButton.getStyle()+"-fx-background-color: rgba(25, 198, 36, 1);"));

            Button closeButton = (Button) dialog.getDialogPane().lookupButton(closeType);
            closeButton.setDefaultButton(false);
            closeButton.setStyle(Util.setButtonStyle("white", "13px", "rgba(255, 255, 255, 0.3)", "5px"));
            closeButton.setOnMouseEntered(e -> closeButton.setStyle(closeButton.getStyle()+"-fx-text-fill: black; -fx-background-color: rgba(255, 255, 255, 0.7);"));
            closeButton.setOnMouseExited(e -> closeButton.setStyle(closeButton.getStyle()+"-fx-text-fill: white; -fx-background-color: rgba(255, 255, 255, 0.3);"));

            VBox content = new VBox(10);
            content.setStyle("-fx-background-color: linear-gradient(to right, rgb(0, 0, 30), rgb(0, 0, 100));");
            content.setPadding(new Insets(20));
            content.setAlignment(Pos.CENTER_LEFT);

            Label title = new Label("Feedback for: "+tour.getId()+" | " + tour.getName());
            title.setStyle(labelStyle+"-fx-text-fill: #faec23; -fx-font-size: 18px;");

            Label descpLabel = new Label("Got feedback? Drop it below and help us get better!");
            descpLabel.setStyle(labelStyle+"-fx-font-weight: normal;");

            TextArea commentArea = new TextArea();
            commentArea.setStyle("-fx-font-size: 14px;");
            commentArea.setPrefHeight(200);
            commentArea.setWrapText(true);

            VBox descriptionContainer = new VBox(10, descpLabel, commentArea);

            dialog.setResultConverter(button -> {
                if (button == sendType) {
                 
                }
                return null;
            });

            content.getChildren().addAll(title, descriptionContainer);

            dialog.getDialogPane().setContent(content);
            dialog.setResizable(false);
            dialog.getDialogPane().setMinWidth(600);

            sendButton.setOnAction(e->{
                
                Alert empty = new Alert(Alert.AlertType.WARNING, "", ButtonType.OK);
                
                if(commentArea.getText().isBlank()) {
                    empty.setHeaderText("Feedback Is Empty");
                   empty.setContentText("Kindly provide your feedback and press Send to continue.\nYour opinion matters to us.");

                    empty.showAndWait();
                }
                else{
                    FeedbackManager feedbackManager = new FeedbackManager();
                    TouristManager touristManager = new TouristManager();
                    Tourist tourist = touristManager.getTouristByID(bookingTransaction.getTouristID());

                    if(feedbackManager.addTransaction(new Feedback(
                            feedbackManager.generateFeedbackID(),
                            tour.getId(),
                            tourist.getTouristID(),
                            bookingTransaction.getTransactionID(),
                            tourist.getFullName(),
                            commentArea.getText(),
                            tourist.getPhoneNumber(),
                            tourist.getEmail(),
                            Timestamp.valueOf(LocalDateTime.now())
                    ))){
                        Util.showAlert("Thank You!", "Your feedback was sent successfully.\nWe truly appreciate your time and support!", Alert.AlertType.INFORMATION);

                    }
                    else{
                        Util.showAlert("Feedback Send Failed", "There was an error while trying to send your feedback. Please try again.", Alert.AlertType.ERROR);
                    }
                }

            });
            return dialog;
        }
    
}