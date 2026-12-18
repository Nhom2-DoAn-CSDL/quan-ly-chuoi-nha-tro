package model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class UtilityRate {
    private long id;
    private long branchId;
    private String utilityType; // ELECTRIC / WATER
    private BigDecimal unitPrice;
    private LocalDate validFrom;
    private LocalDate validTo;

    public UtilityRate() {}

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public long getBranchId() { return branchId; }
    public void setBranchId(long branchId) { this.branchId = branchId; }
    public String getUtilityType() { return utilityType; }
    public void setUtilityType(String utilityType) { this.utilityType = utilityType; }
    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }
    public LocalDate getValidFrom() { return validFrom; }
    public void setValidFrom(LocalDate validFrom) { this.validFrom = validFrom; }
    public LocalDate getValidTo() { return validTo; }
    public void setValidTo(LocalDate validTo) { this.validTo = validTo; }
}