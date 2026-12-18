package model;

import java.time.LocalDate;

public class Tenant {
    private long id;
    private String citizenId;
    private String username;
    private String passwordHash;
    private String fullName;
    private String phone;
    private String gender;
    private LocalDate dob;
    private String hometown;
    private String tempResidenceStatus;
    private boolean isPortalActive;

    public Tenant() {}

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getCitizenId() { return citizenId; }
    public void setCitizenId(String citizenId) { this.citizenId = citizenId; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public LocalDate getDob() { return dob; }
    public void setDob(LocalDate dob) { this.dob = dob; }
    public String getHometown() { return hometown; }
    public void setHometown(String hometown) { this.hometown = hometown; }
    public String getTempResidenceStatus() { return tempResidenceStatus; }
    public void setTempResidenceStatus(String tempResidenceStatus) { this.tempResidenceStatus = tempResidenceStatus; }
    public boolean isPortalActive() { return isPortalActive; }
    public void setPortalActive(boolean portalActive) { isPortalActive = portalActive; }

    @Override
    public String toString() { return fullName + " - " + citizenId; }
}