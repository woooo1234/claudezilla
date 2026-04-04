package com.league.claudebot;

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
    private double priceChange;   // positive = increase, negative = decrease, 0 = no change
    private int priceChangeDays;  // days since price changed, -1 if unknown

    public Property(String id, String url, String homeType, String status,
                    double price, int beds, double baths, double area,
                    int daysOnZillow, String street, String city,
                    String state, String zipcode) {
        this(id, url, homeType, status, price, beds, baths, area,
             daysOnZillow, street, city, state, zipcode, 0, -1);
    }

    public Property(String id, String url, String homeType, String status,
                    double price, int beds, double baths, double area,
                    int daysOnZillow, String street, String city,
                    String state, String zipcode,
                    double priceChange, int priceChangeDays) {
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
        this.priceChangeDays = priceChangeDays;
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
    public int getPriceChangeDays() { return priceChangeDays; }

    public String getFullAddress() {
        return street + ", " + city + ", " + state + " " + zipcode;
    }

    public String getFormattedPrice() {
        if (price <= 0) return "N/A";
        return String.format("$%,.0f", price);
    }

    /** Returns a display string like "↓ $5,000 (12d)" or "" if no change data. */
    public String getFormattedPriceChange() {
        if (priceChange == 0) return "";
        String arrow = priceChange < 0 ? "\u2193" : "\u2191";
        String days = priceChangeDays >= 0 ? " (" + priceChangeDays + "d)" : "";
        return String.format("%s $%,.0f%s", arrow, Math.abs(priceChange), days);
    }
}
