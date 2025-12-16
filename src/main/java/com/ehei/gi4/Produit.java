package com.ehei.gi4;

    public class Produit {
        private int id;
        private String libelle;
        private double price;
        private int quantity;

        public Produit(int id, String libelle, double price, int quantity) {
            this.id = id;
            this.libelle = libelle;
            this.price = price;
            this.quantity = quantity;
        }


        public int getId() { return id; }
        public void setId(int id) { this.id = id; }

        public String getLibelle() { return libelle; }
        public void setLibelle(String libelle) { this.libelle = libelle; }

        public double getPrice() { return price; }
        public void setPrice(double price) { this.price = price; }

        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }

        @Override
        public String toString() {
            return "Produit{id=" + id +
                    ", libelle='" + libelle + '\'' +
                    ", price=" + price +
                    ", quantity=" + quantity +
                    '}';
        }
    }





