package database;

import feedback.Feedback;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.*;
import tourist.Tourist;
import transaction.BookingTransaction;

public class FeedbackManager {

    public boolean addTransaction(Feedback fb) {
        String sql = "INSERT INTO `feedbacks`(feedbackID ,`tourID`, `touristID`, transactionID ,`touristName`, `comment`) "
                + "VALUES (?,?,?,?,?,?)";

        try (Connection conn = UtilDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, fb.getFeedbackID());
            stmt.setString(2, fb.getTourID());
            stmt.setString(3, fb.getTouristID());
            stmt.setString(4, fb.getTransactionID());
            stmt.setString(5, fb.getTouristName());
            stmt.setString(6, fb.getComment());
            stmt.executeUpdate();
            return true;

        }
        catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    /*public boolean cancelTransaction(String transactionID) {
        String sql = "UPDATE booking_transactions SET status = ? WHERE transactionID = ?";

        try (Connection conn = UtilDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "Cancelled");
            stmt.setString(2, transactionID);
            stmt.executeUpdate();
            return true;

        } 
        catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }*/

    public Feedback getFeedbackById(String feedbackID) {
        String sql = "SELECT * FROM feedbacks WHERE feedbackID  = ?";

        try (Connection conn = UtilDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, feedbackID);
            ResultSet rs = stmt.executeQuery();
            TouristManager tm = new TouristManager();
            
            
            if (rs.next()) {
                String touristID = rs.getString("touristID");
                Tourist tourist = tm.getTouristByID(touristID);
                String number = tourist.getPhoneNumber();
                String email = tourist.getEmail();
                
                return new Feedback(
                    rs.getString("feedbackID"),
                    rs.getString("tourID"),
                    touristID,
                    rs.getString("transactionID"),
                    rs.getString("touristName"),
                    rs.getString("comment"),
                        number,
                        email,
                        rs.getTimestamp("DateAdded")
                );
            }

        }
        catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
    
        /*public List<BookingTransaction> getTransactionByTouristId(String touristID) {
        String sql = "SELECT * FROM booking_transactions WHERE touristID = ?";

        try (Connection conn = UtilDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, touristID);
            ResultSet rs = stmt.executeQuery();
            List<BookingTransaction> bookings = new ArrayList<BookingTransaction>();

            while (rs.next()) {
                bookings.add(
                new BookingTransaction(
                    rs.getString("transactionID"),
                    rs.getString("tourID"),
                    rs.getString("touristID"),
                    rs.getString("contactPersonFirstName"),
                    rs.getString("contactPersonLastName"),
                    rs.getString("contactPersonPhoneNum"),
                    rs.getString("contactPersonEmail"),
                    rs.getString("destination"),
                    rs.getInt("duration"),
                    rs.getInt("numOfTourists"),
                    rs.getString("accommodation"),
                    rs.getString("transportation"),
                    rs.getDate("reservationDate"),
                    rs.getDouble("totalBill"),
                    rs.getString("paymentStatus"),
                    rs.getTimestamp("transactionDate"),
                        rs.getString("paymentMethod"),
                        rs.getString("status")
                ));
            }
            return bookings;

        }
        catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }*/
        

    public List<Feedback> getAllFeedbacks(String sorter) {
        List<Feedback> feedbacks = new ArrayList<Feedback>();
        String sql = "SELECT * FROM feedbacks ORDER BY DateAdded "+sorter;

        try (Connection conn = UtilDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                 Feedback fb = getFeedbackById(rs.getString("feedbackID"));
                if (fb != null) feedbacks.add(fb);
            }

        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return feedbacks;
    }
    
    public List<Feedback> getFeedbacksByTouristID(String sorter, String touristID) {
        
        String sql = "SELECT * FROM feedbacks WHERE touristID = ? ORDER BY DateAdded "+sorter;
        try (Connection conn = UtilDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, touristID);
            ResultSet rs = stmt.executeQuery();
            List<Feedback> feedbacks = new ArrayList<Feedback>();
            
            while (rs.next()) {
                 Feedback fb = getFeedbackById(rs.getString("feedbackID"));
                if (fb != null) feedbacks.add(fb);
            }
            return feedbacks;

        }
        catch (SQLException e) {
            e.printStackTrace();
            return null;
        }

        
    }

    public boolean deleteFeedback(String feedbackID) {
        String sql = "DELETE FROM feedbacks WHERE feedbackID  = ?";

        try (Connection conn = UtilDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, feedbackID);
            stmt.executeUpdate();
            return true;

        } 
        catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    /*public boolean updateTransaction(String transactionID, String paymentMethod, String paymentStatus) {
        String sql = "UPDATE booking_transactions SET paymentMethod = ?, paymentStatus = ? WHERE transactionID = ?";

        try (Connection conn = UtilDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, paymentMethod);
            stmt.setString(2, paymentStatus);
            stmt.setString(3, transactionID);

            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }*/


    public String generateFeedbackID() {
        String id;
        Random rand = new Random();

        do {
            id = "FB" + (1000 + rand.nextInt(9000));
        } while (getFeedbackById(id) != null);

        return id;
    }
    
}