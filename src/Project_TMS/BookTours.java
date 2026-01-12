package Project_TMS;

import database.TourManager;
import java.util.ArrayList;
import java.util.List;
import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Tooltip;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.scene.text.TextFlow;
import javafx.util.Duration;
import tour.Tour;

public class BookTours {
   
    String darkBlueGradient2 = "-fx-background-color: linear-gradient(to right, rgb(0, 0, 30), rgb(0, 0, 100));";
   
    private ScrollPane toursScrollPane = new ScrollPane();
    private FlowPane toursFlowPane;
    ImageView view;
    String labelStyle = "-fx-font-size: 12px; "
                + "-fx-text-fill: black; "
                + "-fx-font-weight: bold; "
                + "-fx-font-family: Arial; ";  
    
    public ScrollPane getBookToursNode(BorderPane borderPane) {
        toursFlowPane = new FlowPane(Orientation.HORIZONTAL, 120, 60);
        toursFlowPane.setAlignment(Pos.CENTER);

        TourManager tourManager = new TourManager();
        List<Tour> allTours = tourManager.getAllTours();

        TextField searchField = new TextField();
        searchField.setPromptText("Search tours...");
        searchField.setMaxWidth(300);
        searchField.setStyle("-fx-font-size: 14px; -fx-padding: 10px;");

        VBox parentVBox = new VBox(20);
        parentVBox.setStyle(darkBlueGradient2);
        parentVBox.setAlignment(Pos.TOP_CENTER);

        Rectangle spacerTop = new Rectangle();
        spacerTop.setHeight(20);
        Rectangle spacerBottom = new Rectangle();
        spacerBottom.setHeight(50);

        parentVBox.getChildren().addAll(spacerTop, searchField, toursFlowPane, spacerBottom);
        toursScrollPane.setContent(parentVBox);
        toursScrollPane.setFitToWidth(true);
        toursScrollPane.setFitToHeight(true);
        toursScrollPane.setStyle("-fx-background-color: transparent");

        updateTourPreviews(allTours, borderPane);

        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            String hinahanaphanap = newValue.toLowerCase();
            List<Tour> filtered = allTours.stream()
                .filter(t -> t.getName().toLowerCase().contains(hinahanaphanap) || 
                             t.getId().toLowerCase().contains(hinahanaphanap))
                .toList();
            updateTourPreviews(filtered, borderPane);
        });

        return toursScrollPane;
    }
    
    private void updateTourPreviews(List<Tour> tours, BorderPane borderPane) {
        toursFlowPane.getChildren().clear();
        for (Tour t : tours) {
            TourPreviewUser preview = new TourPreviewUser(
                t.getName(),
                t.getDescription(),
                t.getBasePrice(),
                t.getImagePath(),
                t.getId(),
                borderPane,
                this
            );
            toursFlowPane.getChildren().add(preview);
        }
    }


}

class TourPreviewUser extends VBox{
     
    String stayl = "-fx-background-color: rgba(255, 255, 255, 0.5);"
            + "-fx-border-radius: 20px;"
            + "-fx-border-weight: 5px;"
            + "-fx-background-radius: 20px;"
            + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 15, 0.5, -3, 3);";
 
    String radiusForConts = "-fx-border-radius: 10px;"
            + "-fx-background-radius: 10px;";

    String labelStyle = "-fx-font-size: 12px; "
                + "-fx-text-fill: black; "
                + "-fx-font-weight: bold; "
                + "-fx-font-family: Arial; ";  
    
    BookTours bookTours;
    
    public TourPreviewUser(String tourName, String tourDescription, double tourPrice, String tourImage, String tourID, BorderPane borderPane, BookTours bookTours) {
        this.bookTours = bookTours;
        VBox bottom = new VBox(5);
                VBox picture = new VBox(0);//palitan siguro image pag meron na
                HBox bottomPart = new HBox();
                HBox buttonContainer = new HBox();
                
                Label priceLabel = Util.createLabel(Util.formatCurrency(tourPrice), 13.5, "white","bold");
                
                Button bookButton = Util.createButton("Book", 100, Util.setButtonStyle("black", "16px", "rgba(25, 198, 36, 1)", "10px", "none"));
                
                
                buttonContainer.setPrefHeight(20);
                buttonContainer.getChildren().addAll(bookButton);
                
                buttonContainer.setStyle("-fx-background-color:black; -fx-background-radius: 10px");
                
                
                bottomPart.getChildren().addAll(buttonContainer, priceLabel);
                bottomPart.setMargin(buttonContainer, new Insets(7,0,0,10));
                bottomPart.setMargin(priceLabel, new Insets(20,0,0,20));
                
                Label header = Util.createLabel(tourName, 13.5, "white","bold");
                Label description = Util.createLabel("Tour ID:"+tourID, 12.5, "white","normal");
                
                Tooltip tooltip = new Tooltip("Click to view full details");
                tooltip.setStyle(
                    "-fx-background-color: rgba(40, 40, 40, 0.9); " +
                    "-fx-text-fill: white; " +
                    "-fx-padding: 10px; " +
                    "-fx-font-size: 12px; " +
                    "-fx-background-radius: 5px; " +
                    "-fx-border-radius: 5px;"
                );
                tooltip.setShowDelay(Duration.millis(300));
                tooltip.setHideDelay(Duration.millis(100));
                tooltip.setShowDuration(Duration.seconds(10));

                Tooltip.install(this, tooltip);
                
                bottom.getChildren().addAll(header, description, bottomPart);
                bottom.setStyle("-fx-background-color: black;"
                        + "-fx-background-radius: 10px;");
                picture.setStyle("-fx-background-color: black;"
                        + "-fx-background-radius: 20px;"
                        + "-fx-background-image: url('"+tourImage+"');"
                        + "-fx-background-size: cover;");
                
                bottom.setMargin(header, new Insets(10,0,0,13));
                bottom.setMargin(description, new Insets(3,0,0,13));
                
                bottom.setPrefSize(210, 110);
                picture.setPrefSize(210, 170);

                //actual container
                //tourPreviews[i][j] = new VBox();
                setCursor(Cursor.HAND);
                setFillWidth(false);
                setSpacing(7);
                setAlignment(Pos.CENTER);
                setMinSize(220, 300);
                setStyle( stayl);
                getChildren().addAll(picture, bottom);

                //int a=i,b=j;
                setOnMouseEntered(e -> highlightOnHover(header, description, priceLabel, this, true));
                setOnMouseExited(e -> highlightOnHover(header, description, priceLabel, this, false));
                
                bookButton.setOnAction(e -> proceedBooking(borderPane,tourID));
                bookButton.setOnMouseEntered(e -> bookButton.setStyle(bookButton.getStyle()+"-fx-background-color: rgba(119, 231, 126, 1);"));
                bookButton.setOnMouseExited(e -> bookButton.setStyle(bookButton.getStyle()+"-fx-background-color: rgba(25, 198, 36, 1);"));
                
                setOnMouseClicked(e -> {
                    Dialog<Void> dialog = showTourDetails(tourName, tourDescription, Util.formatCurrency(tourPrice), borderPane, tourID);
                    dialog.showAndWait();
                });
    }
    
        private void highlightOnHover(Label header, Label description, Label priceLabel, VBox tourPreview, boolean highlight) {
            ScaleTransition scale = new ScaleTransition(Duration.millis(100), tourPreview);
            scale.setFromX(1);
            scale.setToX(highlight ? 1.1 : 1);
            scale.setFromY(1);
            scale.setToY(highlight ? 1.1 : 1);
            scale.play();

            if(highlight){
                header.setStyle(header.getStyle()+"-fx-text-fill: yellow;");
                description.setStyle(description.getStyle()+"-fx-text-fill: lightgray;");
                priceLabel.setStyle(priceLabel.getStyle()+"-fx-text-fill: gold;");
                tourPreview.setStyle("-fx-background-color: #f5f1b3; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 15, 0.5, -3, 3); -fx-border-weight: 10px; -fx-border-radius: 10px; -fx-background-radius: 10px; -fx-text-fill: #faec23; -fx-border-color: #faec23; -fx-font-weight: bold;");          
            }
            else{
                header.setStyle(header.getStyle()+"-fx-text-fill: white;");
                description.setStyle(description.getStyle()+"-fx-text-fill: white;");
                priceLabel.setStyle(priceLabel.getStyle()+"-fx-text-fill: white;");
                tourPreview.setStyle(stayl);
            }
        }
    
        private void proceedBooking(BorderPane borderPane,String tourID){
            BookingForm booking = new BookingForm();
                borderPane.setCenter(booking.getBookingFormNode(borderPane, bookTours, tourID));
        }

        private Dialog<Void> showTourDetails(String titleText, String descriptionText, String priceText, BorderPane borderPane, String tourID) {
            Dialog<Void> dialog = new Dialog<>();
            dialog.setTitle("Tour Details");
            dialog.getDialogPane().setStyle(stayl+radiusForConts+"-fx-background-color: #5e615f;");

            ButtonType closeType = new ButtonType("Close", ButtonBar.ButtonData.CANCEL_CLOSE);
            ButtonType bookNowType = new ButtonType("Book Now", ButtonBar.ButtonData.OK_DONE);

            dialog.getDialogPane().getButtonTypes().addAll( closeType,bookNowType);

            Button bookNowButton = (Button) dialog.getDialogPane().lookupButton(bookNowType);
            bookNowButton.setDefaultButton(true);
            bookNowButton.setCursor(Cursor.HAND);
            bookNowButton.setStyle(Util.setButtonStyle("black", "14px", "rgba(25, 198, 36, 1)", "5px", "none"));
            bookNowButton.setOnMouseEntered(e -> bookNowButton.setStyle(bookNowButton.getStyle()+"-fx-background-color: rgba(119, 231, 126, 1);"));
            bookNowButton.setOnMouseExited(e -> bookNowButton.setStyle(bookNowButton.getStyle()+"-fx-background-color: rgba(25, 198, 36, 1);"));

            Button closeButton = (Button) dialog.getDialogPane().lookupButton(closeType);
            closeButton.setDefaultButton(false);
            closeButton.setStyle(Util.setButtonStyle("white", "13px", "rgba(255, 255, 255, 0.3)", "5px"));
            closeButton.setOnMouseEntered(e -> closeButton.setStyle(closeButton.getStyle()+"-fx-text-fill: black; -fx-background-color: rgba(255, 255, 255, 0.7);"));
            closeButton.setOnMouseExited(e -> closeButton.setStyle(closeButton.getStyle()+"-fx-text-fill: white; -fx-background-color: rgba(255, 255, 255, 0.3);"));

            VBox content = new VBox(50);
            content.setStyle(stayl);
            content.setPadding(new Insets(20));
            content.setAlignment(Pos.CENTER_LEFT);
            
            Tour t = new TourManager().getTourById(tourID);
            List<String> tourTrans = t.getTransportation();
            List<String> tourAccomm = t.getAccommodations();
                 
            
            Label title = new Label("Tour ID: "+ tourID +" | " + titleText);
            title.setStyle(labelStyle+"-fx-font-size: 18px;");
            
            Label discount = new Label("Tour Promo Discount: " + t.getDiscountPercentage()+"%");
            discount.setStyle(labelStyle+"-fx-font-size: 14px;");
            
            String transpoText = String.join("\n          • ", tourTrans);
            Label transportations = new Label("Available Transportations: \n          • " + transpoText);
            transportations.setStyle(labelStyle+"-fx-font-size: 14px;");
            
            String accommoText = String.join("\n          • ", tourAccomm);
            Label accommodations = new Label("Available Accommodations: \n          • " + accommoText);
            accommodations.setStyle(labelStyle+"-fx-font-size: 14px;");
            
            Label maxDur = new Label("Maximum Tour Duration: " + t.getMaxDuration()+" Days");
            maxDur.setStyle(labelStyle+"-fx-font-size: 14px;");

            Label descpLabel = new Label("Description:");
            descpLabel.setStyle(labelStyle);

            Text descriptionTextNode = new Text(descriptionText);
            descriptionTextNode.setStyle("-fx-font-size: 14px;");

            TextFlow descriptionFlow = new TextFlow(descriptionTextNode);
            descriptionFlow.setTextAlignment(TextAlignment.JUSTIFY);
            descriptionFlow.setPrefWidth(500);
            descriptionFlow.setStyle("-fx-background-color: transparent;");

            VBox descriptionContainer = new VBox(10, discount,transportations,accommodations,maxDur,descpLabel, descriptionFlow);

            Label price = new Label("Base Price: "+priceText);
            price.setStyle(labelStyle+"-fx-font-size: 18px;");

            HBox priceContainer = new HBox(price);
            priceContainer.setAlignment(Pos.CENTER_RIGHT);

            dialog.setResultConverter(button -> {
                if (button == bookNowType) {
                    proceedBooking(borderPane,tourID);
                }
                return null;
            });

            content.getChildren().addAll(title, descriptionContainer, priceContainer);

            dialog.getDialogPane().setContent(content);
            dialog.setResizable(false);
            dialog.getDialogPane().setMinWidth(600);

            return dialog;
        }
    
}