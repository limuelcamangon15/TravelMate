package feedback;

import transaction.*;
import java.sql.Date;
import java.sql.Timestamp;

public class Feedback {
    private String feedbackID;
    private String tourID ;
    private String touristID;
    private String transactionID;
    private String touristName;
    private String comment;
    private Timestamp dateAdded;

    public Feedback(
            String feedbackID, 
            String tourID,
            String touristID,
            String transactionID,
            String touristName, 
            String comment,
            String contactPersonPhoneNum, 
            String contactPersonEmail,
            Timestamp dateAdded) {
        this.feedbackID = feedbackID;
        this.tourID = tourID;
        this.touristID = touristID;
        this.transactionID = transactionID;
        this.touristName = touristName;
        this.comment = comment;
        this.dateAdded = dateAdded;
    }


    public String getFeedbackID() {
        return feedbackID;
    }

    public void setFeedbackID(String feedbackID) {
        this.feedbackID = feedbackID;
    }

    public String getTourID() {
        return tourID;
    }

    public void setTourID(String tourID) {
        this.tourID = tourID;
    }

    public String getTouristID() {
        return touristID;
    }

    public void setTouristID(String touristID) {
        this.touristID = touristID;
    }
    public String getTransactionID() {
        return transactionID;
    }

    public void setTransactionID(String transactionID) {
        this.transactionID = transactionID;
    }

    public String getTouristName() {
        return touristName;
    }

    public void setTouristName(String contactPersonFirstName) {
        this.touristName = touristName;
    }

    public String getComment() {
        return comment;
    }
    
    public void setComment(String comment) {
        this.comment = comment;
    }
    public Timestamp getDateAdded() {
        return dateAdded;
    }
    
    public void setDateAdded(Timestamp dateAdded) {
        this.dateAdded = dateAdded;
    }

}