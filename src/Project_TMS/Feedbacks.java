package Project_TMS;

import database.FeedbackManager;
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

public class Feedbacks extends ScrollPane{
    
    //Feedbacks
    //ScrollPane scroll = new ScrollPane();
    List<FeedbackDisplay> feedbackDisplay = new ArrayList<FeedbackDisplay>();
    VBox feedbackPane = new VBox(20);
    FeedbackManager feedbackManager = new FeedbackManager();
    List<Feedback> allFeedbacks = new ArrayList<Feedback>();
    ComboBox<String> sortBy = new ComboBox<String>();
    String sort = "ASC";
    
    public Feedbacks(){
        sortBy.getItems().addAll("Ascending","Descending");
        sortBy.getSelectionModel().select(0);
        
        setFitToHeight(true);
        feedbackPane.setStyle("-fx-background-color: #393232");
        setStyle("-fx-background-color: #393232");
        
        setFitToWidth(true);
        feedbackPane.setFillWidth(false);
        feedbackPane.setAlignment(Pos.TOP_CENTER);
        //DAGDAG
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
            }else if(sortBy.getValue().equalsIgnoreCase("Descending")){
                refresh("DESC");
            }
        });
    }
    
    public void refresh(String sort){
        
        for(int i = 0; i<feedbackDisplay.size(); i++)
        {
            feedbackPane.getChildren().remove(feedbackDisplay.get(i));
        }
        feedbackDisplay.clear();
        allFeedbacks = feedbackManager.getAllFeedbacks(sort);
        
        for(int i = 0; i<allFeedbacks.size(); i++)
        {
            feedbackDisplay.add(new FeedbackDisplay(allFeedbacks.get(i).getTouristName(), allFeedbacks.get(i).getComment(), allFeedbacks.get(i).getFeedbackID(), allFeedbacks.get(i).getDateAdded(), this));
            feedbackPane.getChildren().add(feedbackDisplay.get(i));
        }
        if(feedbackDisplay.size()>0)
            feedbackPane.setMargin(feedbackDisplay.get(0), new Insets(50,0,0,0));
    }
    //DAGDAG
}

class FeedbackDisplay extends VBox{

    
    public FeedbackDisplay(String name, String comment, String feedbackID, Timestamp dateAdded ,Feedbacks feedbackPane) {
        Label nameLabel = new Label(name);
        Label commentLabel = new Label(comment);
        
        //DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        //String fomattedDate = formatter.format(dateAdded);
        Label dateAddedLabel = new Label(dateAdded.toString());
        VBox commentPane = new VBox();
        Button deleteButton = new Button("Delete");
        
        setFillWidth(false);
        setAlignment(Pos.TOP_CENTER);
        
        setStyle("-fx-background-color: #D9D9D9;"
                + "-fx-background-radius: 10px");
        setPrefSize(900, 135);
        commentPane.setPrefSize(860, 80);
        commentPane.setStyle("-fx-background-color: #A9A7A7;"
                + "-fx-background-radius: 10px");
        
        deleteButton.setStyle("-fx-background-color: rgba(247, 0, 4, 0.5);"
                + "-fx-background-radius: 10px;"
                + "/*-fx-background-radius: 10px;"
                + "-fx-border-style: solid;"
                + "-fx-border-color: #A9A7A7;"
                + "-fx-border-size: 10px;*/");
        deleteButton.setPrefSize(120, 20);
        deleteButton.setCursor(Cursor.CLOSED_HAND);
        
        commentPane.getChildren().add(commentLabel);
        commentPane.getChildren().add(deleteButton);
        //t r b l
        setMargin(deleteButton, new Insets(60,0,0,740));
        commentPane.setMargin(deleteButton, new Insets(40,0,0,740));
        
        setMargin(nameLabel, new Insets(0,690,0,0));
        setMargin(commentLabel, new Insets(10,0,0,10));
        
        nameLabel.setStyle("-fx-font-size: 15px;"
                + "-fx-font-weight: 800");
        commentLabel.setStyle("-fx-font-size: 13px;"
                + "-fx-font-weight: 800");
        
        getChildren().add(nameLabel);
        getChildren().add(commentPane);
        getChildren().add(dateAddedLabel);
        
        deleteButton.setOnAction(e->{
                Alert alert = new Alert(Alert.AlertType.WARNING, "Are you sure you want to delete Feedback "+feedbackID, ButtonType.YES, ButtonType.NO);
                Alert alertConfirm = new Alert(Alert.AlertType.CONFIRMATION, "Tour "+feedbackID+" Deleted", ButtonType.OK);
                alert.showAndWait();
                FeedbackManager feedbackManager = new FeedbackManager();
                if(alert.getResult() == ButtonType.YES)
                    if(feedbackManager.deleteFeedback(feedbackID))
                    {
                        alertConfirm.show();
                        //tours.getToursNode(AdminHome.borderPane);
                        feedbackPane.refresh("ASC");
                    }
                    else
                    {
                        alertConfirm.setAlertType(Alert.AlertType.WARNING);
                        alertConfirm.setContentText("There was an error during deletion.");
                        alertConfirm.show();
                    }
                            
                       //if(tourManager.deleteTourById(tourID))
        });
        
    }
    
}