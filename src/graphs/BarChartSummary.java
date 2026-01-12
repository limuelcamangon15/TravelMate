package graphs;

import database.TourManager;
import java.util.ArrayList;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import tour.Tour;


public class BarChartSummary extends HBox{

    //final PieChart chart;
    List<Integer> data1;
    List<Integer> data2;
    List<Integer> data3;
    List<Integer> data4;
    
    
    public BarChartSummary(List<String> queries1, List<String> dataTitle, String title) {
        ObservableList<PieChart.Data> pieChartData;
        TourManager tourManager = new TourManager();
        data1 = tourManager.chartData(queries1);
        //data2 = tourManager.chartData(queries2);
        
        
        final CategoryAxis xAxis = new CategoryAxis();
        final NumberAxis yAxis = new NumberAxis();
        
        final BarChart<String,Number> bc = 
            new BarChart<String,Number>(xAxis,yAxis);
        
        bc.setTitle(title);
        //xAxis.setLabel(title);
        yAxis.setLabel("Value");
        
        bc.setPrefSize(300, 400);
        this.setPrefSize(300, 400);

 
        XYChart.Series[] series1 = new XYChart.Series[queries1.size()];
        //XYChart.Series[] series2 = new XYChart.Series[queries2.size()];
        
        for(int i =0;i<queries1.size();i++){ 
            series1[i] = new XYChart.Series();
            series1[i].setName(dataTitle.get(i));
            series1[i].getData().add(new XYChart.Data(dataTitle.get(i), data1.get(i)));
        }
        
        bc.getData().addAll(series1/*, series2/*, series3*/);
        //bc.setLegendVisible(false);
        getChildren().add(bc);
        
    }
    public BarChartSummary() {
        List <String> queries1 = new ArrayList <String>();
        List <String> queries1Title = new ArrayList <String>();
        List <String> queries2 = new ArrayList <String>();
        List <String> queries2Title = new ArrayList <String>();
        TourManager tourManager = new TourManager();
        
        List<Tour> tour = tourManager.getAllTours();
        
        for(int i =0;i<tour.size();i++){ 
            queries1.add("SELECT COUNT(*) FROM booking_transactions bt LEFT JOIN tourists t ON t.touristID = bt.touristID WHERE t.gender = 'male' "
                    + "AND bt.tourID = '"+tour.get(i).getId()+"' AND bt.status <> 'Cancelled'");
        }
        queries1Title.add("Male");
        for(int i =0;i<tour.size();i++){ 
            queries2.add("SELECT COUNT(*) FROM booking_transactions bt LEFT JOIN tourists t ON t.touristID = bt.touristID WHERE t.gender = 'Female' "
                    + "AND bt.tourID = '"+tour.get(i).getId()+"' AND bt.status <> 'Cancelled'");
        }
        queries2Title.add("Female");
        
        data1 = tourManager.chartData(queries1);
        data2 = tourManager.chartData(queries2);
        
        final CategoryAxis xAxis = new CategoryAxis();
        final NumberAxis yAxis = new NumberAxis();
        //xAxis.setLabel("Genders");       
        final BarChart<String,Number> bc = 
            new BarChart<String,Number>(xAxis,yAxis);
        
        bc.setTitle("Booking Trends by Gender");
        yAxis.setLabel("Value");
 
        XYChart.Series[] series1 = new XYChart.Series[2];
        
        for(int i =0;i<2;i++){
            series1[i] = new XYChart.Series();
            if(i==0)
                for(int j = 0; j<queries1.size();j++){
                    series1[i].setName("Male");
                    series1[i].getData().add(new XYChart.Data(tour.get(j).getName(), data1.get(j)));
                }
            if(i==1)
                for(int j = 0; j<queries1.size();j++){
                  series1[i].setName("Female");
                  series1[i].getData().add(new XYChart.Data(tour.get(j).getName(), data2.get(j)));
                }
        }
        
        for(int i =0;i<series1.length;i++)
        {
             bc.getData().add(series1[i]);
        }

        getChildren().add(bc);
    }
    
    public void chartByTransportationPerTour(){
        getChildren().clear();
        
        List <String> queries1 = new ArrayList <String>();
        List <String> queries1Title = new ArrayList <String>();
        
        List <String> queries2 = new ArrayList <String>();
        List <String> queries2Title = new ArrayList <String>();
        
        List <String> queries3 = new ArrayList <String>();
        List <String> queries3Title = new ArrayList <String>();
        
        TourManager tourManager = new TourManager();
        
        
        List<Tour> tour = tourManager.getAllTours();
        
        for(int i =0;i<tour.size();i++){ 
            queries1.add("SELECT COUNT(*) FROM booking_transactions WHERE transportation = 'Airplane' "
                    + "AND tourID = '"+tour.get(i).getId()+"' AND status <> 'Cancelled'");
            queries2.add("SELECT COUNT(*) FROM booking_transactions WHERE transportation = 'Bus' "
                    + "AND tourID = '"+tour.get(i).getId()+"' AND status <> 'Cancelled'");
            queries3.add("SELECT COUNT(*) FROM booking_transactions WHERE transportation = 'Van' "
                    + "AND tourID = '"+tour.get(i).getId()+"' AND status <> 'Cancelled'");
        }
        queries1Title.add("Airplane");
        queries2Title.add("Bus");
        queries3Title.add("Van");
        data1 = tourManager.chartData(queries1);
        data2 = tourManager.chartData(queries2);
        data3 = tourManager.chartData(queries3);
        
        
        final CategoryAxis xAxis = new CategoryAxis();
        final NumberAxis yAxis = new NumberAxis();
        //xAxis.setLabel("Preferred Transportation by Tours");     
        
        final BarChart<String,Number> bc = 
            new BarChart<String,Number>(xAxis,yAxis);
        
        bc.setTitle("Booking Trends by Transportation per Tour");     
        yAxis.setLabel("Value");
 
        XYChart.Series[] series1 = new XYChart.Series[3];
        
        for(int i =0;i<series1.length;i++){ 
            series1[i] = new XYChart.Series();
            if(i==0)
                for(int j = 0; j<queries1.size();j++){
                    series1[i].setName("Airplane");
                    series1[i].getData().add(new XYChart.Data(tour.get(j).getName(), data1.get(j)));
                }
            if(i==1)
                for(int j = 0; j<queries2.size();j++){
                  series1[i].setName("Bus");
                  series1[i].getData().add(new XYChart.Data(tour.get(j).getName(), data2.get(j)));
                }
            if(i==2)
                for(int j = 0; j<queries3.size();j++){
                  series1[i].setName("Van");
                  series1[i].getData().add(new XYChart.Data(tour.get(j).getName(), data3.get(j)));
                }
            
        }

        
        for(int i =0;i<series1.length;i++)
        {
             bc.getData().add(series1[i]);
        }
        getChildren().add(bc);
        
    }
    
    public void chartByAccomodationPerTour(){
        getChildren().clear();
        
        List <String> queries1 = new ArrayList <String>();
        List <String> queries1Title = new ArrayList <String>();
        
        List <String> queries2 = new ArrayList <String>();
        List <String> queries2Title = new ArrayList <String>();
        
        List <String> queries3 = new ArrayList <String>();
        List <String> queries3Title = new ArrayList <String>();
        
        List <String> queries4 = new ArrayList <String>();
        List <String> queries4Title = new ArrayList <String>();
        
        TourManager tourManager = new TourManager();
        
        
        List<Tour> tour = tourManager.getAllTours();
        
        for(int i =0;i<tour.size();i++){ 
            queries1.add("SELECT COUNT(*) FROM booking_transactions  WHERE accommodation = 'Standard Room' AND tourID = '"+tour.get(i).getId()+"' AND status <> 'Cancelled'");
            queries2.add("SELECT COUNT(*) FROM booking_transactions  WHERE accommodation = 'Luxury Room' AND tourID = '"+tour.get(i).getId()+"' AND  status <> 'Cancelled'");
            queries3.add("SELECT COUNT(*) FROM booking_transactions  WHERE accommodation = 'Deluxe' AND tourID = '"+tour.get(i).getId()+"' AND  status <> 'Cancelled'");
            queries4.add("SELECT COUNT(*) FROM booking_transactions  WHERE accommodation = 'Suite' AND tourID = '"+tour.get(i).getId()+"' AND  status <> 'Cancelled'");
        }
        queries1Title.add("Standard Room");
        queries2Title.add("Luxury Room");
        queries3Title.add("Deluxe");
        queries4Title.add("Suite");
        data1 = tourManager.chartData(queries1);
        data2 = tourManager.chartData(queries2);
        data3 = tourManager.chartData(queries3);
        data4 = tourManager.chartData(queries4);
        
        
        final CategoryAxis xAxis = new CategoryAxis();
        final NumberAxis yAxis = new NumberAxis();
        //xAxis.setLabel("Preferred Transportation by Tours");     
        
        final BarChart<String,Number> bc = 
            new BarChart<String,Number>(xAxis,yAxis);
        
        bc.setTitle("Booking Trends by Accomodation per Tour");     
        yAxis.setLabel("Value");
 
        XYChart.Series[] series1 = new XYChart.Series[4];
        
        for(int i =0;i<series1.length;i++){ 
            series1[i] = new XYChart.Series();
            if(i==0)
                for(int j = 0; j<queries1.size();j++){
                    series1[i].setName("Standard Room"); 
                    series1[i].getData().add(new XYChart.Data(tour.get(j).getName(), data1.get(j)));
                }
            if(i==1)
                for(int j = 0; j<queries2.size();j++){
                  series1[i].setName("Luxury Room");
                  series1[i].getData().add(new XYChart.Data(tour.get(j).getName(), data2.get(j)));
                }
            if(i==2)
                for(int j = 0; j<queries3.size();j++){
                  series1[i].setName("Deluxe");
                  series1[i].getData().add(new XYChart.Data(tour.get(j).getName(), data3.get(j)));
                }
            if(i==3)
                for(int j = 0; j<queries3.size();j++){
                  series1[i].setName("Suite");
                  series1[i].getData().add(new XYChart.Data(tour.get(j).getName(), data3.get(j)));
                }
            
        }

        
        for(int i =0;i<series1.length;i++)
        {
             bc.getData().add(series1[i]);
        }
        getChildren().add(bc);
        
    }
        //
    
}