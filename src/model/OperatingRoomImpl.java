package model;

public class OperatingRoomImpl implements OperatingRoom {

  private Patient patient;
  private Doctor doctor;

  public OperatingRoomImpl() {

    this.patient = null;
    this.doctor = null;

  }

  @Override
  public void addPatient(final Patient patient) throws IllegalStateException {

    if (this.patient == null) {
      this.patient = patient;
      this.doctor = this.patient.getDoctor();
    } else {
      throw new IllegalStateException("Room is not empty.");
    }

  }

  @Override
  public void removePatient(final Patient patient) throws IllegalStateException {

    if (this.patient == null) {
      throw new IllegalStateException("Room is empty.");
    } else {
      this.patient = null;
      this.doctor = null;
    }

  }

  @Override
  public Patient getPatient() {

    return this.patient;

  }

  @Override
  public Doctor getDoctor() {

    return this.doctor;
  }

}
