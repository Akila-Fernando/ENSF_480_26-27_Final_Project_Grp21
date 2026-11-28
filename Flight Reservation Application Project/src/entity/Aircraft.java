package entity;

public class Aircraft {
    private int aircraftID;
    private String model;
    private int capacity;
    private String haulType;

    public Aircraft(int aircraftID, String model, int capacity, String haulType) {
        this.aircraftID = aircraftID;
        this.model = model;
        this.capacity = capacity;
        this.haulType = haulType;
    }

    // getters
    public int getAircraftID() { return aircraftID; }
    public String getModel() { return model; }
    public int getCapacity() { return capacity; }
    public String getHaulType() { return haulType; }

    // setters
    public void setAircraftID(int aircraftID) { this.aircraftID = aircraftID; }
    public void setModel(String model) { this.model = model; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public void setHaulType(String haulType) { this.haulType = haulType; }

    @Override
    public String toString() {
        return model + " (" + capacity + " seats)";
    }
}
