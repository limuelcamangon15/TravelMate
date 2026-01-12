package Project_TMS;

import database.TouristManager;
import java.util.Optional;
import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.*;
import javafx.stage.Stage;
import javafx.util.Duration;
import tourist.Tourist;

public class Home {
    public static String username;
    String darkBlueGradient2 = "-fx-background-color: linear-gradient(to right, rgb(0, 0, 30), rgb(0, 0, 100));";

    public Home(String username){
        this.username = username;
    }
    
    private TouristManager touristManager = new TouristManager();
    
    String borderpaneStyle = "-fx-background-color: rgba(82, 89, 68, 1);";
    
    String centerStyle = "-fx-background-image: url('/images/homebg.jpg');"
            + "-fx-background-size: cover;"
            + "-fx-background-repeat: no-repeat;"
            + "-fx-background-position: center;";
    
    String adminBorderpaneStyle = ""
            + "-fx-background-color: #393232;";
    
    String gridStyle = "-fx-background-color: rgba(255, 240, 240, 0.25);";
    
    String settingsStyle = "-fx-background-image: url('/images/gear.png');"
            + "-fx-background-size: contain;"
            + "-fx-background-repeat: no-repeat;"
            + "-fx-background-position: center;";
    
    String logoutStyle = "-fx-font-size: 13px;"
                + "-fx-text-fill: white;"
                + "-fx-background-color: firebrick;"
                + "-fx-font-weight: bold;"
                + "-fx-font-family: Arial;"
                + "-fx-border-radius: 5px;"
                + "-fx-background-radius: 5px;"
                + "-fx-padding: 5 0 5 0;";
    
    String labelStyle = "-fx-font-size: 35px; "
                + "-fx-text-fill: white; "
                + "-fx-font-weight: bold; "
                + "-fx-font-family: Serif;";
    
    //DAGDAG
    private Button[] navBarButtons = new Button[5];
    //DAGDAG
    public static BorderPane borderPane;
    private BorderPane centerPane;
    FadeTransition ft = new FadeTransition(Duration.millis(100), centerPane);
    
    public Scene getHomeScene(Stage primaryStage){
        
        borderPane = new BorderPane();
            borderPane.setStyle(darkBlueGradient2);
            
        VBox left = new VBox();
            left.setStyle("-fx-background-color: transparent;");
            left.setPrefWidth(50);
        VBox right = new VBox();
            right.setStyle("-fx-background-color: transparent;");
            right.setPrefWidth(50);
        VBox bottom = new VBox();
            bottom.setStyle("-fx-background-color: transparent;");
            bottom.setPrefHeight(200);
        VBox innerContainer = new VBox();
                innerContainer.setStyle("-fx-background-color: transparent;");
                innerContainer.setPadding(new Insets(10, 10, 0, 10));
                innerContainer.setSpacing(10);
                innerContainer.setAlignment(Pos.CENTER);  
            
        centerPane = new BorderPane();
            centerPane.setStyle(centerStyle);
            centerPane.setPadding(new Insets(10, 10, 0, 10));
  
            centerPane.setLeft(left);
            centerPane.setRight(right);
            centerPane.setBottom(bottom);
            centerPane.setCenter(innerContainer);
            
        Label label = new Label("Start your journey with TravelMate");
            label.setStyle(labelStyle);
            
        Button startnowButton = Util.createButton("Start now", 130, Util.setButtonStyle("black", "18px", "rgba(239, 247, 0, 1)", "8px"));          
                startnowButton.setOnAction(e -> switchTabs(borderPane, 1));
            innerContainer.getChildren().addAll(label, startnowButton);
 
            
        HBox navContainer = new HBox();
            navContainer.setPadding(new Insets(10, 10, 10, 50));
            navContainer.setSpacing(40);
            navContainer.setStyle("-fx-background-color: transparent;");
            
        HBox settingsContainer = new HBox();
            settingsContainer.setStyle("-fx-background-color: transparent;");
            settingsContainer.setAlignment(Pos.CENTER_RIGHT);
           
        ColumnConstraints col1 = new ColumnConstraints();
        //BAGO
            col1.setPercentWidth(90);
            //BAGO
        ColumnConstraints col2 = new ColumnConstraints();
        //BAGO
            col2.setPercentWidth(10);
            //BAGO
        RowConstraints row1 = new RowConstraints();
            row1.setPercentHeight(100);
            
        GridPane grid = new GridPane();
            grid.setStyle(gridStyle);
            grid.setPrefHeight(50);       
            grid.getColumnConstraints().addAll(col1, col2);
            grid.getRowConstraints().add(row1);
            grid.add(navContainer,0,0);
            grid.add(settingsContainer,1,0);
        
            navBarButtons[0] = Util.createButton("Home", 120, Util.setButtonStyle("black", "16px", "white", "10px", "none"));
            navBarButtons[1] = Util.createButton("Book Tour", 120, Util.setButtonStyle("white", "16px", "transparent", "10px", "none"));
            navBarButtons[2] = Util.createButton("Bookings", 120, Util.setButtonStyle("white", "16px", "transparent", "10px", "none"));
            navBarButtons[3] = Util.createButton("Feedbacks", 130, Util.setButtonStyle("white", "16px", "transparent", "10px", "none"));
            navBarButtons[4] = Util.createButton("Profile", 120, Util.setButtonStyle("white", "16px", "transparent", "10px", "none"));

        navContainer.getChildren().addAll(navBarButtons[0], navBarButtons[1], navBarButtons[2], navBarButtons[3], navBarButtons[4]);

        for(int i = 0; i < navBarButtons.length; i++){
            
            int counter = i;       
            navBarButtons[i].setOnAction(e->{
            
                switchTabs(borderPane, counter);

                navBarButtons[counter].setStyle(navBarButtons[counter].getStyle()+"-fx-background-color: white;");
                ScaleTransition scale = new ScaleTransition(Duration.millis(100), navBarButtons[counter]);
                    scale.setFromX(1);
                    scale.setFromY(1);
                    scale.setToX(1.1);
                    scale.setToY(1.1);
                    scale.setCycleCount(1);
                    scale.setAutoReverse(true);
                    scale.play();           
            });
        }


        MenuBar menuBar = new MenuBar();
        menuBar.setStyle("-fx-background-color: transparent;");
        Menu settings = new Menu("      ");
             settings.setStyle(settingsStyle);
             MenuItem about = new MenuItem("About");
             MenuItem help = new MenuItem("Help");
             MenuItem logout = new MenuItem("    Logout   ");
                logout.setStyle(logoutStyle);
                logout.setOnAction(e -> logOut(primaryStage));

                setupMenuActions(about, help);
                
        settings.getItems().addAll(about, help, new SeparatorMenuItem(), logout);

        menuBar.getMenus().addAll(settings);

        settingsContainer.getChildren().add(menuBar);

        borderPane.setTop(grid);
        borderPane.setCenter(centerPane);
            
        Scene scene = new Scene(borderPane,1000,700);
        
        return scene;
    }
    
    public void switchTabs(BorderPane borderPane, int index){
        ft.setFromValue(0);
        ft.setToValue(1);
        ft.setCycleCount(1);
        
        if(index == 0){
            //home
            ft.setNode(centerPane);
            ft.play();
            borderPane.setLeft(null);
            borderPane.setRight(null);
            borderPane.setBottom(null);
            borderPane.setCenter(centerPane);
        }
        else if(index == 1){
            //tours
            BookTours tours = new BookTours();
            
            ft.setNode(tours.getBookToursNode(borderPane));
            ft.play();
            borderPane.setLeft(null);
            borderPane.setRight(null);
            borderPane.setBottom(null);
            borderPane.setCenter(tours.getBookToursNode(borderPane));        
        }
        else if(index == 2){
            //history
          
            ft.setNode( new History());
            ft.play();
            borderPane.setLeft(null);
            borderPane.setRight(null);
            borderPane.setBottom(null);
            borderPane.setCenter( new History());       
            
        }
        else if(index == 3){
            //Feedbacks
            ft.setNode( new History());
            ft.play();
            borderPane.setLeft(null);
            borderPane.setRight(null);
            borderPane.setBottom(null);
            borderPane.setCenter( new FeedbacksUser()); 
            //
        }
        else if(index == 4){
            //account/profile
            
            Tourist tourist = touristManager.findTouristByUsername(username);
            ft.setNode(new Profile(tourist));
            ft.play();
            borderPane.setLeft(null);
            borderPane.setRight(null);
            borderPane.setBottom(null);
            borderPane.setCenter( new Profile(tourist)); 
        }
        changeButtonStyle(index);
    }
    
    public void tours(){
         //tours
            BookTours tours = new BookTours();
            
            ft.setNode(tours.getBookToursNode(borderPane));
            ft.play();
            borderPane.setLeft(null);
            borderPane.setRight(null);
            borderPane.setBottom(null);
            borderPane.setCenter(tours.getBookToursNode(borderPane));   
    }
    
    //para mawala yung selected ng iba
    public void changeButtonStyle(int index){
        for(int i = 0; i<navBarButtons.length; i++){
            if(i == index)
                navBarButtons[i].setStyle(Util.setButtonStyle("black", "16px", "white", "10px", "none"));
            else
                navBarButtons[i].setStyle(Util.setButtonStyle("white", "16px", "transparent", "10px", "none"));
        }
    }
    
    private void logOut(Stage primaryStage){

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
            confirm.setHeaderText("Are you sure you want to log out?");
            confirm.setContentText("Press OK to confirm.");
            confirm.setTitle("Logout Confirmation");
            confirm.initOwner(primaryStage);

        Optional<ButtonType> choice = confirm.showAndWait();
            if(choice.isPresent() && choice.get() == ButtonType.OK){
                Login login = new Login();
                Util.addScene(primaryStage, login.getLoginScene(primaryStage));
            }
            else{  

            }

    }   
    
    private void setupMenuActions(MenuItem about, MenuItem help) {
        about.setOnAction(e -> {
            Alert aboutDialog = new Alert(Alert.AlertType.INFORMATION);
            aboutDialog.setTitle("About");
            aboutDialog.setHeaderText("About TravelMate");
            aboutDialog.setContentText(
                "TravelMate is a tourism management system where users can:\n" +
                "• Book tours\n" +
                "• View booking history\n" +
                "• Leave feedback\n" +
                "• Manage profile details\n\n" +
                "Designed to make your travel planning easier and more convenient.\n\n" +
                "All rights reserved © TravelMate."
            );
            aboutDialog.showAndWait();
        });

        help.setOnAction(e -> {
            Alert helpDialog = new Alert(Alert.AlertType.INFORMATION);
            helpDialog.setTitle("Help");
            helpDialog.setHeaderText("How to Use TravelMate");
            helpDialog.setContentText(
                "• Use the top menu bar to access settings, help, and logout.\n" +
                "• Navigate via the main buttons: Home, Book Tour, Bookings, Feedbacks, and Profile.\n" +
                "• 'Start now' takes you to the booking page.\n" +
                "• To delete feedback, go to the Feedbacks tab and click Delete.\n" +
                "• To book a tour click book now.\n" +
                "• Fill-up the booking form and then validate your form before\n proceeding to payment.\n" +
                "• Pay the full amount of booking on Payment and Billings section.\n" +
                "• To update password, profile picture, and others go to Profile\n then you can click your photo to choose new profile picture."
            );
            helpDialog.showAndWait();
        });
    }

}