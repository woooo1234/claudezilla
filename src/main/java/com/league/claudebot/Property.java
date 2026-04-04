package com.league.claudebot;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Property {

    private String id;
    private String url;
    private String homeType;
    private String status;
    private double price;
    private int beds;
    private double baths;
    private double area;
    private int daysOnZillow;
    private String street;
    private String city;
    private String state;
    private String zipcode;
    private double priceChange;      // positive = increase, negative = decrease, 0 = no change
    private LocalDate priceChangeDate; // date the price changed, null if unknown

    private static final DateTimeFormatter DISPLAY_DATE = DateTimeFormatter.ofPattern("MMM d, yyyy");

    public Property(String id, String url, String homeType, String status,
                    double price, int beds, double baths, double area,
                    int daysOnZillow, String street, String city,
                    String state, String zipcode) {
        this(id, url, homeType, status, price, beds, baths, area,
             daysOnZillow, street, city, state, zipcode, 0, null);
    }

    public Property(String id, String url, String homeType, String status,
                    double price, int beds, double baths, double area,
                    int daysOnZillow, String street, String city,
                    String state, String zipcode,
                    double priceChange, LocalDate priceChangeDate) {
        this.id = id;
        this.url = url;
        this.homeType = homeType;
        this.status = status;
        this.price = price;
        this.beds = beds;
        this.baths = baths;
        this.area = area;
        this.daysOnZillow = daysOnZillow;
        this.street = street;
        this.city = city;
        this.state = state;
        this.zipcode = zipcode;
        this.priceChange = priceChange;
        this.priceChangeDate = priceChangeDate;
    }

    public String getId() { return id; }
    public String getUrl() { return url; }
    public String getHomeType() { return homeType; }
    public String getStatus() { return status; }
    public double getPrice() { return price; }
    public int getBeds() { return beds; }
    public double getBaths() { return baths; }
    public double getArea() { return area; }
    public int getDaysOnZillow() { return daysOnZillow; }
    public String getStreet() { return street; }
    public String getCity() { return city; }
    public String getState() { return state; }
    public String getZipcode() { return zipcode; }
    public double getPriceChange() { return priceChange; }
    public LocalDate getPriceChangeDate() { return priceChangeDate; }

    public String getFullAddress() {
        return street + ", " + city + ", " + state + " " + zipcode;
    }

    public String getFormattedPrice() {
        if (price <= 0) return "N/A";
        return String.format("$%,.0f", price);
    }

    /** Returns a display string like "↓ $5,000 · Mar 23, 2025" or "" if no change data. */
    public String getFormattedPriceChange() {
        if (priceChange == 0) return "";
        String arrow = priceChange < 0 ? "\u2193" : "\u2191";
        String date = priceChangeDate != null ? " \u00B7 " + priceChangeDate.format(DISPLAY_DATE) : "";
        return String.format("%s $%,.0f%s", arrow, Math.abs(priceChange), date);
    }
}
