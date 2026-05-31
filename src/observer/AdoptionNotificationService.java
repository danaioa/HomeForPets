package observer;

import model.CerereAdoptie;

import java.util.ArrayList;
import java.util.List;

public class AdoptionNotificationService {

    private List<AdoptionObserver> observers = new ArrayList<>();

    public void addObserver(AdoptionObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(AdoptionObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers(CerereAdoptie cerere) {
        for (AdoptionObserver observer : observers) {
            observer.update(cerere);
        }
    }
}