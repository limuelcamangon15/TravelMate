package Project_TMS;

import database.FeedbackManager;
import database.TourManager;
import database.TouristManager;
import feedback.Feedback;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import static javafx.scene.layout.VBox.setMargin;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import tour.Tour;
import tourist.Tourist;

public class FeedbacksUser extends ScrollPane{
    
    String stayl = "-fx-background-color: rgba(255, 255, 255, 0.5);"
            + "-fx-border-radius: 20px;"
            + "-fx-border-weight: 5px;"
            + "-fx-background-radius: 20px;"
            + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 15, 0.5, -3, 3);";
 
    String radiusForConts = "-fx-border-radius: 10px;"
            + "-fx-background-radius: 10px;"
            + "-fx-background-color: rgba(255, 255, 255, 0.9);";
    
    
    List<FeedbackDisplayUser> feedbackDisplay = new ArrayList<FeedbackDisplayUser>();
    VBox feedbackPane = new VBox(20);
    FeedbackManager feedbackManager = new FeedbackManager();
    List<Feedback> allFeedbacks = new ArrayList<Feedback>();
    ComboBox<String> sortBy = new ComboBox<String>();
    String sort = "ASC";
    
    public FeedbacksUser(){
        sortBy.getItems().addAll("Ascending","Descending");
        sortBy.getSelectionModel().select(0);
        
        setFitToHeight(true);
        feedbackPane.setStyle("-fx-background-color: linear-gradient(to right, rgb(0, 0, 30), rgb(0, 0, 100));");
        setStyle("-fx-background-color: linear-gradient(to right, rgb(0, 0, 30), rgb(0, 0, 100));");
        
        setFitToWidth(true);
        feedbackPane.setFillWidth(false);
        feedbackPane.setAlignment(Pos.TOP_CENTER);

        FeedbackManager feedbackManager = new FeedbackManager();
        List<Feedback> allFeedbacks = new ArrayList<Feedback>();
        HBox sortContainer= new HBox();
        
        sortContainer.setAlignment(Pos.CENTER_RIGHT);
        sortContainer.getChildren().add(sortBy);
        sortContainer.setMargin(sortBy, new Insets(20,0,-40,790));
        
        feedbackPane.getChildren().add(sortContainer);
        
        
        refresh("ASC");
        
        setContent(feedbackPane);
        sortBy.setOnAction(e->{
            if(sortBy.getValue().equalsIgnoreCase("Ascending")){
                refresh("ASC");
            }
            else if(sortBy.getValue().equalsIgnoreCase("Descending")){
                refresh("DESC");
            }
        });
    }
    
    public void refresh(String sort){
        
        for(int i = 0; i < feedbackDisplay.size(); i++){
            feedbackPane.getChildren().remove(feedbackDisplay.get(i));
        }
        feedbackDisplay.clear();
        
        TouristManager tourist = new TouristManager();
        Tourist currentTourist = tourist.findTouristByUsername(Home.username);
        allFeedbacks = feedbackManager.getFeedbacksByTouristID(sort, currentTourist.getTouristID());
        
        for(int i = 0; i < allFeedbacks.size(); i++){
            feedbackDisplay.add(new FeedbackDisplayUser(allFeedbacks.get(i).getTourID() ,allFeedbacks.get(i).getTouristName(), allFeedbacks.get(i).getComment(), allFeedbacks.get(i).getFeedbackID(), allFeedbacks.get(i).getDateAdded(), this));
            feedbackPane.getChildren().add(feedbackDisplay.get(i));
        }
        
        if(feedbackDisplay.size()>0)
            feedbackPane.setMargin(feedbackDisplay.get(0), new Insets(50,0,0,0));
    }

}

 class FeedbackDisplayUser extends VBox {
     
    private TourManager tourManager = new TourManager();

    public FeedbackDisplayUser(String tourId, String name, String comment, String feedbackID, Timestamp dateAdded, FeedbacksUser feedbackPane) {

        setStyle(
            "-fx-background-color: rgba(255,255,255,0.8);" +
            "-fx-border-color: #e0e0e0;" +
            "-fx-border-width: 1px;" +
            "-fx-background-radius: 12px;" +
            "-fx-border-radius: 12px;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.08), 8, 0.1, 0, 2);"
        );
        setPrefSize(900, 135);
        setPadding(new Insets(15));
        setSpacing(10);
        setAlignment(Pos.TOP_LEFT);

        Tour tour = tourManager.getTourById(tourId);
        
        Label nameLabel = new Label("Feedback for: " + tour.getName());
        nameLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        nameLabel.setStyle("-fx-text-fill: #333333;");

        Label commentLabel = new Label(comment);
        commentLabel.setFont(Font.font("Arial", 13));
        commentLabel.setWrapText(true);
        commentLabel.setStyle("-fx-text-fill: #444444;");

        Label dateAddedLabel = new Label(dateAdded.toString());
        dateAddedLabel.setFont(Font.font("Arial", 12));
        dateAddedLabel.setStyle("-fx-text-fill: #777777;");

        Button deleteButton = new Button("Delete");
        deleteButton.setStyle(
            "-fx-background-color: #ff4d4f;" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 8px;" +
            "-fx-font-weight: bold;" +
            "-fx-cursor: hand;"
        );
        deleteButton.setPrefSize(100, 30);
        deleteButton.setCursor(Cursor.HAND);

        deleteButton.setOnMouseEntered(e -> deleteButton.setStyle(
            "-fx-background-color: #ff7875;" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 8px;" +
            "-fx-font-weight: bold;" +
            "-fx-cursor: hand;"
        ));

        deleteButton.setOnMouseExited(e -> deleteButton.setStyle(
            "-fx-background-color: #ff4d4f;" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 8px;" +
            "-fx-font-weight: bold;" +
            "-fx-cursor: hand;"
        ));

        VBox commentPane = new VBox();
        commentPane.setStyle(
            "-fx-background-color: #f9f9f9;" +
            "-fx-border-color: #dcdcdc;" +
            "-fx-border-width: 1px;" +
            "-fx-background-radius: 10px;" +
            "-fx-border-radius: 10px;"
        );
        commentPane.setSpacing(10);
        commentPane.setPadding(new Insets(10));
        commentPane.setPrefSize(860, 80);
        commentPane.setAlignment(Pos.TOP_LEFT);
        
            HBox hbox = new HBox(deleteButton);
            hbox.setAlignment(Pos.CENTER_RIGHT);
        
        commentPane.getChildren().addAll(commentLabel, hbox);

        getChildren().addAll(nameLabel, commentPane, dateAddedLabel);

        deleteButton.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Are you sure you want to delete Feedback " + feedbackID, ButtonType.YES, ButtonType.NO);
            alert.showAndWait();

            if (alert.getResult() == ButtonType.YES) {
                FeedbackManager feedbackManager = new FeedbackManager();
                if (feedbackManager.deleteFeedback(feedbackID)) {
                    Alert confirm = new Alert(Alert.AlertType.INFORMATION, "Feedback " + feedbackID + " deleted.", ButtonType.OK);
                    confirm.show();
                    feedbackPane.refresh("ASC");
                }
                else {
                    Alert error = new Alert(Alert.AlertType.ERROR, "There was an error during deletion.", ButtonType.OK);
                    error.show();
                }
            }
        });
    }
}