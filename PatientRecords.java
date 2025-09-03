public class PatientRecords {
    private Integer id,room_no;
    private String cause, admitted_date, discharge_date, doctor_name;
    private Double expenses;
    
    public PatientRecords(Integer id, Integer room_no, String cause, String admitted_date, String discharge_date,
            String doctor_name, Double expenses) {
        this.id = id;
        this.room_no = room_no;
        this.cause = cause;
        this.admitted_date = admitted_date;
        this.discharge_date = discharge_date;
        this.doctor_name = doctor_name;
        this.expenses = expenses;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getRoom_no() {
        return room_no;
    }

    public void setRoom_no(Integer room_no) {
        this.room_no = room_no;
    }

    public String getCause() {
        return cause;
    }

    public void setCause(String cause) {
        this.cause = cause;
    }

    public String getAdmitted_date() {
        return admitted_date;
    }

    public void setAdmitted_date(String admitted_date) {
        this.admitted_date = admitted_date;
    }

    public String getDischarge_date() {
        return discharge_date;
    }

    public void setDischarge_date(String discharge_date) {
        this.discharge_date = discharge_date;
    }

    public String getDoctor_name() {
        return doctor_name;
    }

    public void setDoctor_name(String doctor_name) {
        this.doctor_name = doctor_name;
    }

    public Double getExpenses() {
        return expenses;
    }

    public void setExpenses(Double expenses) {
        this.expenses = expenses;
    }

    
}
