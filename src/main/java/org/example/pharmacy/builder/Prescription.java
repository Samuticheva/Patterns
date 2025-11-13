package org.example.pharmacy.builder;

public class Prescription {
    private final String prescriptionId;
    private final String doctorName;
    public Prescription(String id, String doctor) {
        this.prescriptionId = id;
        this.doctorName = doctor;
    }
    @Override public String toString() { return "ID: " + prescriptionId + " (Врач: " + doctorName + ")"; }
}