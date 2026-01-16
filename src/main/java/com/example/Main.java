package com.example;
import java.util.List;

public class Main {
	public static void main(String[] args) {
		System.out.println("Hello, world!");
	}
}

class Roata {
    private Integer raza;
    
    public Roata(Integer raza){
        this.raza=raza;
    }

    public double calculeazaArie(){
        return 3.14*3.14*raza;
    }
}

class Masina{
    private String marca;
    List<Roata> roti;
    
    public Masina(String marca,List<Roata> roti){
        this.marca=marca;
        this.roti = roti;
    }
    
    public void adaugaRoata(Roata roata) throws PreaMulteRoti {
    if (this.roti.size() == 4) {
        throw new PreaMulteRoti();
    }
    this.roti.add(roata);
}
    
    public double calculeazaArieTotala() {
        double suma = 0;
        for (Roata r : roti) {
            suma += r.calculeazaArie();
        }
        return suma;
    }
}

class PreaMulteRoti extends Exception {
    public PreaMulteRoti() {
        super("Masina contine deja 4 roti!");
    }
}


