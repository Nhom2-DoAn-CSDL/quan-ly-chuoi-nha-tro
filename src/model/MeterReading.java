package model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class MeterReading {
    private long id;
    private long contractId;
    private int billingMonth;
    private int billingYear;
    private BigDecimal elecOld;
    private BigDecimal elecNew;
    private BigDecimal waterOld;
    private BigDecimal waterNew;
    private BigDecimal elecReplacedUsage;
    private BigDecimal waterReplacedUsage;
    private String note;
    private LocalDateTime recordedAt;
    private long recordedBy;

    public MeterReading() {}

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public long getContractId() { return contractId; }
    public void setContractId(long contractId) { this.contractId = contractId; }
    public int getBillingMonth() { return billingMonth; }
    public void setBillingMonth(int billingMonth) { this.billingMonth = billingMonth; }
    public int getBillingYear() { return billingYear; }
    public void setBillingYear(int billingYear) { this.billingYear = billingYear; }
    public BigDecimal getElecOld() { return elecOld; }
    public void setElecOld(BigDecimal elecOld) { this.elecOld = elecOld; }
    public BigDecimal getElecNew() { return elecNew; }
    public void setElecNew(BigDecimal elecNew) { this.elecNew = elecNew; }
    public BigDecimal getWaterOld() { return waterOld; }
    public void setWaterOld(BigDecimal waterOld) { this.waterOld = waterOld; }
    public BigDecimal getWaterNew() { return waterNew; }
    public void setWaterNew(BigDecimal waterNew) { this.waterNew = waterNew; }
    public BigDecimal getElecReplacedUsage() { return elecReplacedUsage; }
    public void setElecReplacedUsage(BigDecimal elecReplacedUsage) { this.elecReplacedUsage = elecReplacedUsage; }
    public BigDecimal getWaterReplacedUsage() { return waterReplacedUsage; }
    public void setWaterReplacedUsage(BigDecimal waterReplacedUsage) { this.waterReplacedUsage = waterReplacedUsage; }
    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
    public LocalDateTime getRecordedAt() { return recordedAt; }
    public void setRecordedAt(LocalDateTime recordedAt) { this.recordedAt = recordedAt; }
    public long getRecordedBy() { return recordedBy; }
    public void setRecordedBy(long recordedBy) { this.recordedBy = recordedBy; }
}