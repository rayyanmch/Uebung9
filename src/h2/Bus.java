package h2;

import java.util.ArrayList;

public class Bus {

    public ArrayList<Passenger> passengers;

    public Bus(){
        passengers = new ArrayList<>();
    }
    public void enterBus(Passenger p){
        passengers.add(p);
    }

    private void exitBus(){
        for(int i = 0; i < passengers.size(); i++){
            if(passengers.get(i).visited == passengers.get(i).planned){
                passengers.remove(i);
                i--;
            }
        }
    }

    public void nextStop(Passenger[] boarding){
        for(int i = 0; i < passengers.size(); i++){
            passengers.get(i).visited++;
        }
        exitBus();
        for(int i = 0; i < boarding.length; i++){
            enterBus(boarding[i]);
        }
    }

    public void nextStop(){
        for(int i = 0; i < passengers.size(); i++){
            passengers.get(i).visited++;
        }
        exitBus();
    }

    public ArrayList<Passenger> findPassengersWithoutTickets(){
        ArrayList<Passenger> found = new ArrayList<>();
        for(int i = 0; i < passengers.size(); i++){
            if(!passengers.get(i).ticket){
                Passenger temp = passengers.get(i);
                passengers.remove(i);
                found.add(temp);
                i--;
            }
        }
        return found;
    }

    public void transferPassengers(Bus otherBus, String[] passengerNames){
        for(int j = 0; j < passengerNames.length; j++){
            for(int i = 0; i < passengers.size(); i++){
                if(passengers.get(i).name.equals(passengerNames[j])){
                    otherBus.enterBus(passengers.get(i));
                    passengers.remove(i);
                    i--;
                }
            }
        }
    }
}
