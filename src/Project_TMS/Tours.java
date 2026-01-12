package Project_TMS;

import database.TourManager;
import java.util.ArrayList;
import java.util.List;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;
import tour.Tour;

public class Tours {
    
    private ScrollPane toursScrollPane = new ScrollPane();
    private FlowPane toursFlowPane;
    ImageView view;
    
    public ScrollPane getToursNode(BorderPane borderpane) {
        
        List<Project_TMS.TourPreviews> tourPreviews = new ArrayList<>();
        TourManager tourManager = new TourManager();
        List<Tour> allTours;
        
        toursFlowPane = new FlowPane(Orientation.HORIZONTAL,120, 60);
        toursFlowPane.setAlignment(Pos.CENTER_LEFT);
        
        allTours = tourManager.getAllTours();
        
        for(int i=0; i < allTours.size(); i++){
            String tourName = allTours.get(i).getName();
            String tourDescription = allTours.get(i).getDescription();
            double tourPrice = allTours.get(i).getBasePrice();
            String tourID = allTours.get(i).getId();
            String tourImage = allTours.get(i).getImagePath();
            
            tourPreviews.add(new TourPreviews(tourName, tourDescription, tourPrice, tourID, tourImage, tourManager, this));
            toursFlowPane.getChildren().add(tourPreviews.get(i));
        }
        toursFlowPane.setStyle("-fx-background-color: #393232");
        toursScrollPane.setStyle("-fx-background-color: #393232");
        toursScrollPane.setFitToWidth(true);
        
        HBox spacerTop = new HBox(addBTN(borderpane));
        spacerTop.setAlignment(Pos.CENTER_RIGHT);
        Rectangle spacerBottom = new Rectangle();
            spacerTop.setMinHeight(100);
            spacerTop.setPadding(new Insets(0,0,0,20));
            spacerBottom.setHeight(50);
        
        VBox parentVBox = new VBox();
        parentVBox.setStyle("-fx-background-color: #393232");     
        parentVBox.getChildren().addAll(spacerTop,toursFlowPane,spacerBottom);
        toursScrollPane.setContent(parentVBox);
        toursScrollPane.setFitToWidth(true);
        toursScrollPane.setFitToHeight(true);
        parentVBox.setMargin(toursFlowPane, new Insets(0,40,0,40));
        
        return toursScrollPane;
    }
    
    
        private Button addBTN(BorderPane borderPane){
            Button addTourButton = Util.createButton("Add Tour", 150, Util.setButtonStyle("black", "16px", "green", "20px"));
            
            addTourButton.setOnAction(e -> {
                new AddTour().getAddTourDialog(this);
            });

            return addTourButton;
    }

}

class TourPreviews extends VBox{
    
    TourPreviews(String name, String description, double price, String tourID, String tourImage, TourManager tourManager, Tours tours){
        
        Insets btnInsets = new Insets(5,7,5,7);
        Button  tempButtonDel = Util.createButton("", 120, Util.setButtonStyle("black", "16px", "#C30F0F", "10px", "none"));
        Button  tempButtonUpdate = Util.createButton("", 120, Util.setButtonStyle("black", "16px", "#5B8328", "10px", "none"));
        ImageView view;
        
        String deleteBtnStyle = tempButtonDel.getStyle()+"-fx-background-image: url('/images/deleteIcon.png');"
            + "-fx-background-size: 15 15;"
            + "-fx-background-repeat: no-repeat;"
                + "-fx-background-position: center;";
        String updateBtnStyle = tempButtonUpdate.getStyle()+"-fx-background-image: url('/images/updateIcon.png');"
            + "-fx-background-size: 15 15;"
            + "-fx-background-repeat: no-repeat;"
            + "-fx-background-position: center;";
        
         VBox bottom = new VBox(5);
                VBox picture = new VBox(0);
                HBox bottomPart = new HBox();
                HBox buttonContainer = new HBox();
                String priceString = Double.toString(price);
                Label priceLabel = Util.createLabel("₱"+priceString, 13.5, "black","bold");
                
                Button deleteButton = Util.createButton("", 120, Util.setButtonStyle("black", "16px", "#C30F0F", "10px", "none"));
                Button updateButton = Util.createButton("", 120, Util.setButtonStyle("black", "16px", "#5B8328", "10px", "none"));
                deleteButton.setPrefSize(35, 1);
                updateButton.setPrefSize(35, 1);
                deleteButton.setStyle(deleteBtnStyle);
                updateButton.setStyle(updateBtnStyle);
                
                buttonContainer.setPrefHeight(20);
                buttonContainer.getChildren().addAll(deleteButton, updateButton);
                
                buttonContainer.setMargin(deleteButton, btnInsets);
                buttonContainer.setMargin(updateButton, btnInsets);
                buttonContainer.setStyle("-fx-background-color:black; -fx-background-radius: 10px");
                
                
                bottomPart.getChildren().addAll(buttonContainer, priceLabel);
                bottomPart.setMargin(buttonContainer, new Insets(7,0,0,10));
                bottomPart.setMargin(priceLabel, new Insets(20,0,0,20));
                
                Label header = Util.createLabel(name, 13.5, "black","bold");
                Label descriptionLabel = Util.createLabel("Tour ID:"+tourID, 12.5, "black","normal");
                
                
                bottom.getChildren().addAll(header, descriptionLabel, bottomPart);
                bottom.setStyle("-fx-background-color: #EFF70096;"
                        + "-fx-background-radius: 10px;");
                picture.setStyle("-fx-background-color: black;"
                        + "-fx-background-radius: 20px;"
                        + "-fx-background-image: url('"+tourImage+"');"
                        + "-fx-background-size: cover;");
                
                bottom.setMargin(header, new Insets(10,0,0,13));
                bottom.setMargin(descriptionLabel, new Insets(3,0,0,13));
                
                bottom.setPrefSize(210, 110);
                picture.setPrefSize(210, 170);

                setSpacing(2);
                setFillWidth(false);
                setSpacing(7);
                setAlignment(Pos.CENTER);
                setMinSize(220, 300);
                setStyle("-fx-background-color: white; -fx-background-radius: 10px; -fx-border-color: transparent;");
                getChildren().addAll(picture, bottom);
                
                deleteButton.setOnAction(e->{
                    Alert alert = new Alert(Alert.AlertType.WARNING, "Are you sure you want to delete tour "+tourID, ButtonType.YES, ButtonType.NO);
                    Alert alertConfirm = new Alert(Alert.AlertType.CONFIRMATION, "Tour "+tourID+" Deleted", ButtonType.OK);
                    alert.showAndWait();
                    if(alert.getResult() == ButtonType.YES)
                        if(tourManager.deleteTour(tourID))
                        {
                            alertConfirm.show();
                            tours.getToursNode(AdminHome.borderPane);
                        }
                        else
                        {
                            alertConfirm.setAlertType(Alert.AlertType.WARNING);
                            alertConfirm.setContentText("There was an error during deletion.");
                            alertConfirm.show();
                        }
                            
                           
                });
                updateButton.setOnAction(e->{
                    new UpdateTour().getUpdateTourDialog(tours, tourID);
                });
        
    }
    
}