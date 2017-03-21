package org.nrg.xnat.pojo;

public class XnatInvestigator {
    protected String title;
    protected String firstname;
    protected String lastname;
    protected String institution;
    protected String department;
    protected String email;
    protected String phone;

    public XnatInvestigator() {}

    public String getFullName() {
        return (firstname != null && lastname != null) ? String.format("%s, %s", lastname, firstname) : null;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getInstitution() {
        return institution;
    }

    public void setInstitution(String institution) {
        this.institution = institution;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public XnatInvestigator title(String title) {
        setTitle(title);
        return this;
    }

    public XnatInvestigator firstname(String firstname) {
        setFirstname(firstname);
        return this;
    }

    public XnatInvestigator lastname(String lastname) {
        setLastname(lastname);
        return this;
    }

    public XnatInvestigator institution(String institution) {
        setInstitution(institution);
        return this;
    }

    public XnatInvestigator department(String department) {
        setDepartment(department);
        return this;
    }

    public XnatInvestigator phone(String phone) {
        setPhone(phone);
        return this;
    }

    public XnatInvestigator email(String email) {
        setEmail(email);
        return this;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        XnatInvestigator that = (XnatInvestigator) o;

        if (title != null ? !title.equals(that.title) : that.title != null) return false;
        if (firstname != null ? !firstname.equals(that.firstname) : that.firstname != null) return false;
        return lastname != null ? lastname.equals(that.lastname) : that.lastname == null;
    }

    @Override
    public int hashCode() {
        int result = title != null ? title.hashCode() : 0;
        result = 31 * result + (firstname != null ? firstname.hashCode() : 0);
        result = 31 * result + (lastname != null ? lastname.hashCode() : 0);
        return result;
    }
}
