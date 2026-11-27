/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package progettostudenteclasse;

/**
 *
 * @author pasquetti.davide
 */
public class TestClasseScolastica {
    public String generaMessaggioInserimento(boolean esito){
        
        if (esito == true){
            return "Studente aggiunto";
        }
        else return "Studente non aggiunto";
    }
    
    public void avvia(){
        boolean esito;
        ClasseScolastica c = new ClasseScolastica("4c", 4);
        Studente s = new Studente ("mario", "rossi", 15);
        Studente s1 = new Studente ("mario", "rossi", 15);
        Studente s2 = new Studente ("mario", "rossi", 15);
        Studente s3 = new Studente ("mario", "rossi", 15);
        
    }
}
