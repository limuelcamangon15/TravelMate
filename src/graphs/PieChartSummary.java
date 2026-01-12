package graphs;

import database.TourManager;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.chart.PieChart;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;


public class PieChartSummary extends HBox {

    private ObservableList<PieChart.Data> pieChartData;
    final PieChart chart;
    List<Integer> data;
    
    public PieChartSummary(List<String> queries, List<String> dataTitle, String title) {
        
        TourManager tourManager = new TourManager();
        data = tourManager.chartData(queries);
        
        ObservableList list = FXCollections.observableArrayList();
        
        for(int i=0; i< data.size();i++){
            
            list.add(new PieChart.Data(dataTitle.get(i).toString(), data.get(i)));
        }
        pieChartData = list;
        
        chart = new PieChart(pieChartData);
        chart.setPrefSize(550, 550);
        this.setPrefSize(550, 550);
        chart.setTitle(title);
        getChildren().add(chart);
    }
    
    
}