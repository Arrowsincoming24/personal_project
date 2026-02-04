package com.bank.fdsimulator.entity;

public enum Currency {
    USD("USD", "$", 2, "US Dollar"),
    INR("INR", "₹", 2, "Indian Rupee"),
    EUR("EUR", "€", 2, "Euro"),
    GBP("GBP", "£", 2, "British Pound"),
    JPY("JPY", "¥", 0, "Japanese Yen"),
    CNY("CNY", "¥", 2, "Chinese Yuan"),
    SGD("SGD", "S$", 2, "Singapore Dollar"),
    AUD("AUD", "A$", 2, "Australian Dollar"),
    KWD("KWD", "د.ك", 3, "Kuwaiti Dinar");
    
    private final String code;
    private final String symbol;
    private final int decimalPlaces;
    private final String description;
    
    Currency(String code, String symbol, int decimalPlaces, String description) {
        this.code = code;
        this.symbol = symbol;
        this.decimalPlaces = decimalPlaces;
        this.description = description;
    }
    
    public String getCode() {
        return code;
    }
    
    public String getSymbol() {
        return symbol;
    }
    
    public int getDecimalPlaces() {
        return decimalPlaces;
    }
    
    public String getDescription() {
        return description;
    }
    
    public static Currency fromCode(String code) {
        if (code == null) {
            return USD; // Default to USD
        }
        for (Currency currency : values()) {
            if (currency.code.equalsIgnoreCase(code)) {
                return currency;
            }
        }
        // Default to USD if code not found
        return USD;
    }
}
