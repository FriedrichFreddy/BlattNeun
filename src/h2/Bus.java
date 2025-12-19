package h2;

import java.util.ArrayList;

public class Bus {
	public ArrayList<Passenger> passengers;
	
	public Bus() {
		passengers = new ArrayList<>();
	}
	
	public void enterBus(Passenger p) {
		passengers.add(p);
	}
	
	public void exitBus() {
		for (int i = passengers.size() - 1; i >= 0; i--) {
			Passenger p = passengers.get(i);
			if (p.planned ==p.visited) {
				passengers.remove(i);
			}
		}
	}
	
	public void nextStop() {
		for (int i = 0; i < passengers.size(); i++) {
			passengers.get(i).visited++;
		}
		exitBus();
	}
	
	public void nextStop(Passenger[] boarding) {
		nextStop();
		if (boarding != null) {
			for (int i = 0; i < boarding.length; i++) {
				enterBus(boarding[i]);
			}
		}
	}
	
	public ArrayList<Passenger> findPassengersWithoutTicket(){
		ArrayList<Passenger> entfernt = new ArrayList<>();
		ArrayList<Passenger> neuPassengers = new ArrayList<>();
		for (int i = 0; i < passengers.size(); i++) {
			Passenger p = passengers.get(i);
			if (!p.ticket) {
				entfernt.add(p);
			} else neuPassengers.add(p);
		}
		this.passengers = neuPassengers;
		return entfernt;
	}
	
	public void transferPassengers(Bus otherBus, String[] passengerNames) {
		if (passengerNames == null) return;
		for (int i = 0; i < passengerNames.length; i++) {
			String pName = passengerNames[i];
			for (int j = 0; j < passengers.size(); j++) {
				Passenger p = passengers.get(j);
				if (p.name.equals(pName)) {
					otherBus.enterBus(p);
					passengers.remove(j);
					break;
				}
			}
		}
	}
}
