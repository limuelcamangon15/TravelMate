package database;

import java.sql.*;
import java.util.*;
import transaction.BookingTransaction;

public class TransactionManager {

    public boolean addTransaction(BookingTransaction bt) {
        String sql = "INSERT INTO booking_transactions (" +
                "transactionID, tourID, touristID, contactPersonFirstName, " +
                "contactPersonLastName, contactPersonPhoneNum, contactPersonEmail, " +
                "destination, duration, numOfTourists, accommodation, transportation, " +
                "reservationDate, totalBill, paymentStatus, paymentMethod, status" +
                ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = UtilDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, bt.getTransactionID());
            stmt.setString(2, bt.getTourID());
            stmt.setString(3, bt.getTouristID());
            stmt.setString(4, bt.getContactPersonFirstName());
            stmt.setString(5, bt.getContactPersonLastName());
            stmt.setString(6, bt.getContactPersonPhoneNum());
            stmt.setString(7, bt.getContactPersonEmail());
            stmt.setString(8, bt.getDestination());
            stmt.setInt(9, bt.getDuration());
            stmt.setInt(10, bt.getNumOfTourists());
            stmt.setString(11, bt.getAccommodation());
            stmt.setString(12, bt.getTransportation());
            stmt.setDate(13, bt.getReservationDate());
            stmt.setDouble(14, bt.getTotalBill());
            stmt.setString(15, bt.getPaymentStatus());
            stmt.setString(16, bt.getPaymentMethod());
            stmt.setString(17, "Pending");

            stmt.executeUpdate();
            return true;

        }
        catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean cancelTransaction(String transactionID) {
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
    }

    public BookingTransaction getTransactionById(String transactionId) {
        String sql = "SELECT * FROM booking_transactions WHERE transactionID = ?";

        try (Connection conn = UtilDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, transactionId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new BookingTransaction(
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
                );
            }

        }
        catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
    
        public List<BookingTransaction> getTransactionByTouristId(String touristID) {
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
    }

    public List<BookingTransaction> getAllTransactions() {
        List<BookingTransaction> transactions = new ArrayList<>();
        String sql = "SELECT transactionID FROM booking_transactions";

        try (Connection conn = UtilDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                BookingTransaction bt = getTransactionById(rs.getString("transactionID"));
                if (bt != null) transactions.add(bt);
            }

        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return transactions;
    }

    public boolean deleteTransaction(String transactionID) {
        String sql = "DELETE FROM booking_transactions WHERE transactionID = ?";

        try (Connection conn = UtilDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, transactionID);
            stmt.executeUpdate();
            return true;

        } 
        catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean updateTransaction(String transactionID, String paymentMethod, String paymentStatus) {
        String sql = "UPDATE booking_transactions SET paymentMethod = ?, paymentStatus = ? WHERE transactionID = ?";

        try (Connection conn = UtilDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, paymentMethod);
            stmt.setString(2, paymentStatus);
            stmt.setString(3, transactionID);

            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;

        } 
        catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    public String generateTransactionID() {
        String id;
        Random rand = new Random();

        do {
            id = "TX" + (1000 + rand.nextInt(9000));
        } while (getTransactionById(id) != null);

        return id;
    }
    
    public int getTotalTransactions() {
        String sql = "SELECT COUNT(*) FROM booking_transactions";
        try (Connection conn = UtilDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
    
    public double getTotalRevenue() {
        String sql = "SELECT SUM(totalBill) FROM booking_transactions";
        try (Connection conn = UtilDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                return rs.getDouble(1);
            }

        } 
        catch (SQLException e) {
            e.printStackTrace();
        }
        return 0.0;
    }

    
}
