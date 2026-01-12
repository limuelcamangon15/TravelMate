package transaction;

import java.sql.Date;
import java.sql.Timestamp;

public class BookingTransaction {
    private String transactionID;
    private String tourID;
    private String touristID;
    private String contactPersonFirstName;
    private String contactPersonLastName;
    private String contactPersonPhoneNum;
    private String contactPersonEmail;
    private String destination;
    private int duration;
    private int numOfTourists;
    private String accommodation;
    private String transportation;
    private Date reservationDate;
    private double totalBill;
    private String paymentStatus;
    private Timestamp transactionDate;
    private String paymentMethod;
    private String status;

    public BookingTransaction(String transactionID, String tourID, String touristID,
                              String contactPersonFirstName, String contactPersonLastName,
                              String contactPersonPhoneNum, String contactPersonEmail,
                              String destination, int duration, int numOfTourists,
                              String accommodation, String transportation,
                              Date reservationDate, double totalBill,
                              String paymentStatus, Timestamp transactionDate, String PaymentMethod, String status) {
        this.transactionID = transactionID;
        this.tourID = tourID;
        this.touristID = touristID;
        this.contactPersonFirstName = contactPersonFirstName;
        this.contactPersonLastName = contactPersonLastName;
        this.contactPersonPhoneNum = contactPersonPhoneNum;
        this.contactPersonEmail = contactPersonEmail;
        this.destination = destination;
        this.duration = duration;
        this.numOfTourists = numOfTourists;
        this.accommodation = accommodation;
        this.transportation = transportation;
        this.reservationDate = reservationDate;
        this.totalBill = totalBill;
        this.paymentStatus = paymentStatus;
        this.transactionDate = transactionDate;
        this.paymentMethod = paymentMethod;
        this.status = status;
    }


    public String getTransactionID() {
        return transactionID;
    }

    public void setTransactionID(String transactionID) {
        this.transactionID = transactionID;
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

    public String getContactPersonFirstName() {
        return contactPersonFirstName;
    }

    public void setContactPersonFirstName(String contactPersonFirstName) {
        this.contactPersonFirstName = contactPersonFirstName;
    }

    public String getContactPersonLastName() {
        return contactPersonLastName;
    }

    public void setContactPersonLastName(String contactPersonLastName) {
        this.contactPersonLastName = contactPersonLastName;
    }

    public String getContactPersonPhoneNum() {
        return contactPersonPhoneNum;
    }

    public void setContactPersonPhoneNum(String contactPersonPhoneNum) {
        this.contactPersonPhoneNum = contactPersonPhoneNum;
    }

    public String getContactPersonEmail() {
        return contactPersonEmail;
    }

    public void setContactPersonEmail(String contactPersonEmail) {
        this.contactPersonEmail = contactPersonEmail;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public int getNumOfTourists() {
        return numOfTourists;
    }

    public void setNumOfTourists(int numOfTourists) {
        this.numOfTourists = numOfTourists;
    }

    public String getAccommodation() {
        return accommodation;
    }

    public void setAccommodation(String accommodation) {
        this.accommodation = accommodation;
    }

    public String getTransportation() {
        return transportation;
    }

    public void setTransportation(String transportation) {
        this.transportation = transportation;
    }

    public Date getReservationDate() {
        return reservationDate;
    }

    public void setReservationDate(Date reservationDate) {
        this.reservationDate = reservationDate;
    }

    public double getTotalBill() {
        return totalBill;
    }

    public void setTotalBill(double totalBill) {
        this.totalBill = totalBill;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public Timestamp getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(Timestamp transactionDate) {
        this.transactionDate = transactionDate;
    }
    
    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
