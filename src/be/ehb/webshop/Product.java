package be.ehb.webshop;

import java.awt.event.ActionListener;
import java.math.BigDecimal;

public class Product implements Comparable<Product> {

    private String name;
    private String omschrijving;
    private double prijs;
    //private BigDecimal prijs; //geen binaire afrondingsfouten
    private Categorie gekozenCategorie;
    //private String[] tags;

    public Product(String name, String omschrijving, double prijs, Categorie gekozenCategorie) {
        this.name = name;
        this.omschrijving = omschrijving;
        this.prijs = prijs;
        this.gekozenCategorie = gekozenCategorie;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getOmschrijving() {
        return omschrijving;
    }

    public void setOmschrijving(String omschrijving) {
        this.omschrijving = omschrijving;
    }

    public double getPrijs() {
        return prijs;
    }

    public void setPrijs(double prijs) {
        this.prijs = prijs;
    }

    public Categorie getGekozenCategorie() {
        return gekozenCategorie;
    }

    public void setGekozenCategorie(Categorie gekozenCategorie) {
        this.gekozenCategorie = gekozenCategorie;
    }

    @Override
    public String toString() {
        return "Product{" +
                "name='" + name + '\'' +
                ", omschrijving='" + omschrijving + '\'' +
                ", prijs=" + prijs +
                ", gekozenCategorie=" + gekozenCategorie +
                '}';
    }

    @Override
    public int compareTo(Product o) {
        return (int)this.prijs - (int)o.prijs;
    }
}
