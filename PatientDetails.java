public class PatientDetails{
    private Integer id;
    private String name;
    private Integer age;
    private String gender,admitted_status,contact,cause;
    public PatientDetails(Integer id, String name, Integer age, String gender, String admitted_status, String contact,
            String cause) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.admitted_status = admitted_status;
        this.contact = contact;
        this.cause = cause;
    }
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Integer getAge() {
        return age;
    }
    public void setAge(Integer age) {
        this.age = age;
    }
    public String getGender() {
        return gender;
    }
    public void setGender(String gender) {
        this.gender = gender;
    }
    public String getAdmitted_status() {
        return admitted_status;
    }
    public void setAdmitted_status(String admitted_status) {
        this.admitted_status = admitted_status;
    }
    public String getContact() {
        return contact;
    }
    public void setContact(String contact) {
        this.contact = contact;
    }
    public String getCause() {
        return cause;
    }
    public void setCause(String cause) {
        this.cause = cause;
    }
    @Override
    public String toString() {
        return String.format("| %-5d | %-15s | %-3d | %-6s | %-14s | %-12s | %-20s |",id, name, age, gender, admitted_status, contact, cause);
    } 
}