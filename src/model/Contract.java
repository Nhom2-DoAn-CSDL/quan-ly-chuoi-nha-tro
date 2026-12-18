package model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Contract {
    private long id;
    private String contractNo;
    private long roomId;
    private long tenantId;
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal agreedRent;
    private BigDecimal initialElectric;
    private BigDecimal initialWater;
    private BigDecimal depositAmount;
    private BigDecimal depositDeduction;
    private String deductionReason;
    private BigDecimal refundAmount;
    private LocalDateTime terminatedAt;
    private String status; // ACTIVE / TERMINATED
    private long createdBy;

    public Contract() {}

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getContractNo() { return contractNo; }
    public void setContractNo(String contractNo) { this.contractNo = contractNo; }
    public long getRoomId() { return roomId; }
    public void setRoomId(long roomId) { this.roomId = roomId; }
    public long getTenantId() { return tenantId; }
    public void setTenantId(long tenantId) { this.tenantId = tenantId; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public BigDecimal getAgreedRent() { return agreedRent; }
    public void setAgreedRent(BigDecimal agreedRent) { this.agreedRent = agreedRent; }
    public BigDecimal getInitialElectric() { return initialElectric; }
    public void setInitialElectric(BigDecimal initialElectric) { this.initialElectric = initialElectric; }
    public BigDecimal getInitialWater() { return initialWater; }
    public void setInitialWater(BigDecimal initialWater) { this.initialWater = initialWater; }
    public BigDecimal getDepositAmount() { return depositAmount; }
    public void setDepositAmount(BigDecimal depositAmount) { this.depositAmount = depositAmount; }
    public BigDecimal getDepositDeduction() { return depositDeduction; }
    public void setDepositDeduction(BigDecimal depositDeduction) { this.depositDeduction = depositDeduction; }
    public String getDeductionReason() { return deductionReason; }
    public void setDeductionReason(String deductionReason) { this.deductionReason = deductionReason; }
    public BigDecimal getRefundAmount() { return refundAmount; }
    public void setRefundAmount(BigDecimal refundAmount) { this.refundAmount = refundAmount; }
    public LocalDateTime getTerminatedAt() { return terminatedAt; }
    public void setTerminatedAt(LocalDateTime terminatedAt) { this.terminatedAt = terminatedAt; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public long getCreatedBy() { return createdBy; }
    public void setCreatedBy(long createdBy) { this.createdBy = createdBy; }
}