package be.ehb.webshop;

public enum Categorie {
    ELECTRONICS(10),
    MULTIMEDIA(15),
    CANDY(10),
    DRINKS(5),
    SOCKS(50);

    private int kortingspercentage;

    Categorie(int kortingspercentage){
        this.kortingspercentage = kortingspercentage;
    }

    public int getKortingspercentage() {
        return kortingspercentage;
    }
}
