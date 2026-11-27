/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package progettostudenteclasse;

/**
 *
 * @author Tassi Francesco
 */

public class ClasseScolastica {
    private String nomeClasse;
    
    // TODO 1 (AGGREGAZIONE): Dichiara un array privato di oggetti Studente chiamato elencoStudenti
    private Studente[] elencoStudenti;
    private int numStudentiInseriti;
    private int maxStudenti;
   

    public ClasseScolastica(String nomeClasse, int maxStudenti) {
        this.nomeClasse = nomeClasse;
        // TODO 2: Inizializza l'array elencoStudenti con dimensione maxStudenti
        this.maxStudenti = maxStudenti;
        this.elencoStudenti = new Studente[this.maxStudenti];
        this.numStudentiInseriti = 0;
    }

    // TODO 3 (AGGREGAZIONE): Completa il metodo per aggiungere uno studente all'array.
    // Controlla che numStudentiInseriti sia minore della lunghezza dell'array,
    // inserisci 's' nella posizione corretta, incrementa il contatore e restituisci true (altrimenti false).
    // aggregazione, mi faccio passare gli studenti, non ne creò uno nuovo
    public boolean aggiungiStudente(Studente s) {
        if(this.numStudentiInseriti < elencoStudenti.length){
            elencoStudenti[numStudentiInseriti] = s;
            numStudentiInseriti ++;
            return true;
        }
        return false;
    }

    // TODO 4: Scrivi un metodo public Studente cercaMigliore() che scorre gli studenti inseriti
    // e restituisce l'oggetto Studente con la media più alta (usa il metodo calcolaMedia() di Studente).
    public Studente cercaMigliore() {
        /*
        Studente j = new Studente[1];
        for(int i = 0; i < elencoStudenti.length; i++){
            if(elencoStudenti[i].calcolaMedia() < j){
                j = elencoStudenti[i].calcolaMedia();
            }
        }
        return elencoStudenti[j].calcolaMedia();
        */
        double mediaMigliore = 0;
        int posStudente = -1;
        for (int i = 0; i < this.numStudentiInseriti; i++){
            if(elencoStudenti[i].calcolaMedia() > mediaMigliore)
            {
                mediaMigliore = elencoStudenti[i].calcolaMedia();
                posStudente = i;
            }
        }
        if (posStudente != -1)return elencoStudenti[posStudente];
        return null;
    }
    // TODO 5: Crea dei metodi personali che pensi possano essere interessanti e testali
    
}
