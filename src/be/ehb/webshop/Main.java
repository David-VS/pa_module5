package be.ehb.webshop;

import java.util.Arrays;

public class Main {
    static void main(String[] args) {
        Categorie myCategorie = Categorie.SOCKS;
        double myPrijs = 2;

        Product myProduct = new Product("Coca cola",
                "zwarte frisdrank met bubbels",
                2,
                Categorie.DRINKS);
        double prijsNaKorting = myProduct.getPrijs() *
                (1 - myProduct.getGekozenCategorie().getKortingspercentage()/100.0);
        System.out.println(prijsNaKorting);

        Product mySecondProduct = new Product("switch 2",
                "spelconsole van nintendo",
                499.99,
                Categorie.ELECTRONICS);

        //je kan vergelijken met enumeratiewaarden
        switch(myProduct.getGekozenCategorie()){
            case Categorie.CANDY:
                break;
            case Categorie.DRINKS:
                break;
        }

        System.out.println(myProduct);
        System.out.println(Arrays.toString(Categorie.values()));


        Product[] mandje = {myProduct, mySecondProduct};
        Arrays.sort(mandje);
        System.out.println(Arrays.toString(mandje));
    }
}
