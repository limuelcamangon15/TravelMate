package Project_TMS;

import database.TourManager;
import database.TouristManager;
import database.TransactionManager;
import graphs.BarChartSummary;
import graphs.PieChartSummary;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.SeparatorMenuItem;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.RowConstraints;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.util.Duration;
import tour.Tour;
import tourist.Tourist;
import transaction.BookingTransaction;


public class AdminHome {
    
    String adminBorderpaneStyle = "-fx-background-color: #393232;";
    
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
    
    public static BorderPane borderPane;
    private Button[] navBarButtons = new Button[5];
    private GridPane dashboardPane;
    private FadeTransition ft = new FadeTransition(Duration.millis(100), dashboardPane);
    
    private Feedbacks feedbackPane = new Feedbacks();
    private TourTracking tourTrackingPane = new TourTracking();
    private Accounts accountsPane = new Accounts();
    
    private PieChartSummary commonToursChart;
    private PieChartSummary commonToursChartByPrice;
    private BarChartSummary trendsByGender;
    private BarChartSummary trendsByGenderPerTour;
    private BarChartSummary trendsByTranspo;
    private BarChartSummary trendsByTranspoPerTour;
    private BarChartSummary trendsByAccomodationPerTour;
    
    private TransactionManager transactionManager;
    private List<BookingTransaction> allBookings;
    private List<Tour> allTours;
    
    VBox earningsPane = new VBox();
    FlowPane bookingsPane = new FlowPane();
    
    ScrollPane parent = new ScrollPane();
    
    String stayl = "-fx-background-color: rgba(255, 255, 255, 0.5);"
            + "-fx-border-radius: 20px;"
            + "-fx-border-weight: 5px;"
            + "-fx-background-radius: 20px;"
            + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 15, 0.5, -3, 3);";
    
    public Scene getAdminScene(Stage primaryStage){

        VBox summaryPane = getSummaryPane();
        summaryPane.setPrefHeight(200);
        summaryPane.setPrefWidth(500);
        borderPane = new BorderPane();
        
        borderPane.setStyle(adminBorderpaneStyle);
        
        ColumnConstraints cl1 = new ColumnConstraints();
        cl1.setPercentWidth(90);

        dashboardPane = new GridPane(30, 10);
        dashboardPane.setVgap(50);
        dashboardPane.getColumnConstraints().add(cl1);

        dashboardPane.setAlignment(Pos.CENTER);
        

        bookingsPane.setStyle(stayl);
        //accSummary.setPrefSize(300, 190);
        earningsPane.setPrefSize(900, 190);
        bookingsPane.setPrefSize(900, 240);
        bookingsPane.setAlignment(Pos.CENTER);
        
        TourManager tourManager = new TourManager();
        
        initChart();
        
        dashboardPane.add(summaryPane, 0, 0);
        dashboardPane.add(bookingsPane, 0, 1);
        
 
            
        HBox navContainer = new HBox();
            navContainer.setPadding(new Insets(10, 10, 10, 50));
            navContainer.setSpacing(40);
            navContainer.setStyle("-fx-background-color: #FFF0F040;");
            
        HBox settingsContainer = new HBox();
            settingsContainer.setStyle("-fx-background-color: #FFF0F040;");
            settingsContainer.setAlignment(Pos.CENTER_RIGHT);
           
        ColumnConstraints col1 = new ColumnConstraints();
            col1.setPercentWidth(85);
        ColumnConstraints col2 = new ColumnConstraints();
            col2.setPercentWidth(15);
        RowConstraints row1 = new RowConstraints();
            row1.setPercentHeight(100);
            
        GridPane grid = new GridPane();
            grid.setStyle(gridStyle);
            grid.setPrefHeight(50);       
            grid.getColumnConstraints().addAll(col1, col2);
            grid.getRowConstraints().add(row1);
            grid.add(navContainer,0,0);
            grid.add(settingsContainer,1,0);
        
        
            navBarButtons[0] = Util.createButton("Dashboard", 120, Util.setButtonStyle("black", "16px", "white", "10px", "none"));
            navBarButtons[1] = Util.createButton("Tours", 120, Util.setButtonStyle("black", "16px", "transparent", "10px", "none"));
            navBarButtons[2] = Util.createButton("Feedbacks", 120, Util.setButtonStyle("black", "16px", "transparent", "10px", "none"));
            navBarButtons[3] = Util.createButton("Tour Tracking", 145, Util.setButtonStyle("black", "16px", "transparent", "10px", "none"));
            navBarButtons[4] = Util.createButton("Accounts", 145, Util.setButtonStyle("black", "16px", "transparent", "10px", "none"));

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
        menuBar.setPrefWidth(100);
        menuBar.setStyle("-fx-background-color: transparent;");
        Menu settings = new Menu("      ");
             settings.setStyle(settingsStyle);
             MenuItem about = new MenuItem("About");
             MenuItem help = new MenuItem("Help");
             MenuItem logout = new MenuItem("    Logout   ");
                logout.setStyle(logoutStyle);
                logout.setOnAction(e -> logOut(primaryStage));
        setupAdminMenuActions( about,  help);
        settings.getItems().addAll(about, help, new SeparatorMenuItem(), logout);

        menuBar.getMenus().addAll(settings);

        settingsContainer.getChildren().add(menuBar);

        borderPane.setTop(grid);
        dashboardPane.setAlignment(Pos.CENTER);
        parent.setContent(dashboardPane);
        parent.setFitToWidth(true);
        parent.setStyle("-fx-background-color:#393232;");
        dashboardPane.setStyle("-fx-background-color:#393232;");
        
        borderPane.setCenter(parent);
        borderPane.setMargin(parent, new Insets(20,0,20,0));
             
        Scene scene = new Scene(borderPane,1000,700);
        
        return scene;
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
    
    public VBox getSummaryPane() {
        
        TouristManager touristManager = new TouristManager();
        TransactionManager transactionManager = new TransactionManager();
        TourManager tourManager = new TourManager();
        ArrayList<Tourist> tourist = touristManager.getAllTourists();
        
        VBox statsBox = new VBox(10);
        statsBox.setAlignment(Pos.CENTER);

        int totalCountTourists = touristManager.getTotalTourists();
        int totalBookings = transactionManager.getTotalTransactions();
        double totalRevenue = transactionManager.getTotalRevenue();
        int tourCount = tourManager.countAllTours();

        HBox rowHolder = new HBox(20,
                createStatBox(Util.formatCurrency(totalRevenue), "Total Revenue", 500),
            createStatBox(String.valueOf(totalCountTourists), "Total Tourists", 110),
            createStatBox(String.valueOf(totalBookings), "Total Bookings", 110),
            createStatBox(String.valueOf(tourCount), "Total Tours", 110)
        );
        statsBox.getChildren().add(rowHolder);
        
        return statsBox;
    }


    
    public void initChart(){
        
        bookingsPane.getChildren().removeAll(commonToursChart, commonToursChartByPrice, trendsByGender, trendsByGenderPerTour, trendsByTranspo, trendsByTranspoPerTour, trendsByAccomodationPerTour);
        
        TourManager tourManager = new TourManager();
        allTours = new ArrayList<Tour>();
        allTours = tourManager.getAllTours();
        
        transactionManager = new TransactionManager();
        allBookings = new ArrayList<BookingTransaction>();
        allBookings = transactionManager.getAllTransactions();
        
        List<String> queries1 = new ArrayList<String>();
        List<String> queries1Title = new ArrayList<String>();
        
        List<String> queries2 = new ArrayList<String>();
        List<String> queries2Title = new ArrayList<String>();
        
        List<String> queries3 = new ArrayList<String>();
        List<String> queries3Title = new ArrayList<String>();
        
        List<String> queries4 = new ArrayList<String>();
        List<String> queries4Title = new ArrayList<String>();
        

        queries1.add("SELECT COUNT(*) FROM booking_transactions WHERE totalBill BETWEEN 0 AND 1000");
        queries1Title.add("0-1000");
        queries1.add("SELECT COUNT(*) FROM booking_transactions WHERE totalBill BETWEEN 1001 AND 2000");
        queries1Title.add("1001-2000");
        queries1.add("SELECT COUNT(*) FROM booking_transactions WHERE totalBill BETWEEN 2001 AND 3000");
        queries1Title.add("2001-3000");
        queries1.add("SELECT COUNT(*) FROM booking_transactions WHERE totalBill BETWEEN 3001 AND 4000");
        queries1Title.add("3001-4000");
        queries1.add("SELECT COUNT(*) FROM booking_transactions WHERE totalBill > 4000");
        queries1Title.add(">4000");
        
        queries3.add("SELECT COUNT(*) FROM booking_transactions bt LEFT JOIN tourists t ON t.touristID = bt.touristID WHERE t.gender = 'Male'");
        queries3Title.add("Male");
        queries3.add("SELECT COUNT(*) FROM booking_transactions bt LEFT JOIN tourists t ON t.touristID = bt.touristID WHERE t.gender = 'Female'");
        queries3Title.add("Female");
            
        List<String> addedTourIDs = new ArrayList<>();

for (int i = 0; i < allBookings.size(); i++) {
    String tourID = allBookings.get(i).getTourID();

    if (!addedTourIDs.contains(tourID)) {
        String transactionID = allBookings.get(i).getTransactionID();
        queries2.add("SELECT COUNT(*) FROM booking_transactions WHERE transactionID = '" + transactionID + "' AND status <> 'Cancelled'");

        Tour tour = tourManager.getTourById(tourID);
        queries2Title.add(tour.getName());

        addedTourIDs.add(tourID); // Add after processing
    }
}


        queries4.add("SELECT COUNT(*) FROM booking_transactions WHERE transportation = 'Airplane' AND status <> 'Cancelled'");
        queries4.add("SELECT COUNT(*) FROM booking_transactions WHERE transportation = 'Bus' AND status <> 'Cancelled'");
        queries4.add("SELECT COUNT(*) FROM booking_transactions WHERE transportation = 'Van' AND status <> 'Cancelled'");
        queries4Title.add("Airplane");
        queries4Title.add("Bus");
        queries4Title.add("Van");
        
        commonToursChart = new PieChartSummary(queries2, queries2Title, "Trends");
        commonToursChartByPrice = new PieChartSummary(queries1, queries1Title, "Trends by Price");
        trendsByGender = new BarChartSummary(queries3, queries3Title, "Booking Trends by Gender");
        trendsByGenderPerTour = new BarChartSummary();
        trendsByTranspoPerTour = new BarChartSummary();
        trendsByTranspoPerTour.chartByTransportationPerTour();
        trendsByTranspo = new BarChartSummary(queries4,queries4Title,"Trends on Transportation");
        trendsByAccomodationPerTour = new BarChartSummary();
        trendsByAccomodationPerTour.chartByAccomodationPerTour();
        
        
        bookingsPane.getChildren().addAll(commonToursChart, commonToursChartByPrice, trendsByGender, trendsByGenderPerTour, trendsByTranspo, trendsByTranspoPerTour, trendsByAccomodationPerTour);
    }
    
    
    private void switchTabs(BorderPane borderPane, int index){
        ft.setFromValue(0);
        ft.setToValue(1);
        ft.setCycleCount(1);
        
        if(index == 0){
            //dashboard
            ft.setNode(parent);
            ft.play();
            initChart();
            borderPane.setCenter(parent);
           
        }else if(index == 1){
            //tours
            Tours tours = new Tours();
            
            ft.setNode(tours.getToursNode(borderPane));
            ft.play();
            borderPane.setCenter(tours.getToursNode(borderPane));
            
        }else if(index == 2){
            //history
            ft.setNode(feedbackPane);
            ft.play();
            borderPane.setCenter(feedbackPane);
            
        }else if(index == 3){
            //feedback
            ft.setNode(tourTrackingPane);
            ft.play();
            borderPane.setCenter(tourTrackingPane);
            tourTrackingPane.refresh();
        }
        else if(index == 4){
            //feedback
            ft.setNode(accountsPane);
            ft.play();
            accountsPane.refresh();
            borderPane.setCenter(accountsPane);
        }
        changeButtonStyle(index);
    }

    private void changeButtonStyle(int index){
        for(int i=0; i<navBarButtons.length; i++){
            if(i == index)
                navBarButtons[i].setStyle(Util.setButtonStyle("black", "16px", "white", "10px", "none"));
            else
                navBarButtons[i].setStyle(Util.setButtonStyle("black", "16px", "transparent", "10px", "none"));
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
                 TravelMate_Admin login = new TravelMate_Admin();
                 Util.addScene(primaryStage, login.getAdminLoginScene(primaryStage));
             }
             else{  

             }         

    }   

    
     private void setupAdminMenuActions(MenuItem about, MenuItem help) {
        about.setOnAction(e -> {
            Alert aboutDialog = new Alert(Alert.AlertType.INFORMATION);
            aboutDialog.setTitle("About - TravelMate Admin");
            aboutDialog.setHeaderText("About This Admin Panel");
            aboutDialog.setContentText( 
                "As an admin, you can:\n" +
                "• Monitor, Add, Update bookings and tours\n" +
                "• View and manage user feedback\n" +
                "• Track ongoing tours\n" +
                "• Manage registered accounts\n\n" +
                "All rights reserved © TravelMate."
            );
            aboutDialog.showAndWait();
        });

        help.setOnAction(e -> {
            Alert helpDialog = new Alert(Alert.AlertType.INFORMATION);
            helpDialog.setTitle("Help - TravelMate Admin");
            helpDialog.setHeaderText("How to Use the Admin Panel");
            helpDialog.setContentText(
                "• Navigate using the buttons: Dashboard, Tours, Feedbacks, Tour Tracking, Accounts.\n" +
                "• Click 'Tours' to manage tour listings.\n" +
                "• Use 'Feedbacks' to view or delete customer reviews.\n" +
                "• 'Tour Tracking' lets you monitor active tours.\n" +
                "• 'Accounts' displays all registered users.\n"
            );
            helpDialog.showAndWait();
        });
    }
}