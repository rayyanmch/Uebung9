package h1;

import java.util.ArrayList;

public class PrioListe {

    public ArrayList<Patient> myList = new ArrayList<>();

    public void addPatient(Patient p) {
        if (myList.isEmpty()) {
            myList.add(p);
            return;
        }

        for (int i = 0; i < myList.size(); i++) {
            if(myList.get(i).prio > p.prio) {
                myList.set(i, p);
                return;
            }

        }
    }

    public Patient getNextPatient(){
        Patient temp = myList.get(0);
        myList.remove(0);
        return temp;
    }

    public int getPosition(Patient p){
        for (int i = 0; i < myList.size(); i++) {
            if(myList.get(i) == p){
                return i;
            }
        }
        return -1;
    }

}
