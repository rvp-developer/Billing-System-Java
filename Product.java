package com.example.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity // இதுதான் மிக முக்கியம். இது இந்த கிளாஸை ஒரு டேட்டாபேஸ் டேபிளாக மாற்றும்.
public class Product
{

    @Id // இது ஒரு தனித்துவமான அடையாளம் (Primary Key)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // இது ID-ஐ தானாக 1, 2, 3 என வரிசைப்படுத்தும் (Auto Increment)
    private Long id;

    private String name;
    private double price;
    private int quantity;

    // 1. ஜே.பி.ஏ (JPA)-விற்கு காலியான கன்ஸ்ட்ரக்டர் (Empty Constructor) மிக அவசியம்
    public Product() {}

    // 2. உங்கள் பழைய கன்ஸ்ட்ரக்டர் (இது அப்படியே இருக்கட்டும்)
    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    // 3. கெட்டர்ஸ் மற்றும் செட்டர்ஸ் (Getters and Setters)
    // இவை டேட்டாபேஸில் இருந்து தகவலை எடுக்கவும், சேமிக்கவும் தேவைப்படும்.

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    // உங்கள் பழைய மெத்தட் (இது அப்படியே இருக்கட்டும்)
    public double getTotal() {
        return price * quantity;
    }
}