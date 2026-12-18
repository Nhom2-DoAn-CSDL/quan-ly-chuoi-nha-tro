package model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class MaintenanceTicket {
    private long id;
    private String ticketNo;
    private long roomId;
    private Long contractId; // Có thể NULL nếu phòng trống
    private String reportedByType; // STAFF / TENANT
    private Long handledBy;
    private String category;
    private String title;
    private String description;
    private BigDecimal repairCost;
    private String payerType; // OWNER / TENANT
    private String chargeMethod; // INVOICE / DEPOSIT
    private Long chargedInvoiceId;
    private String status; // PENDING / IN_PROGRESS / RESOLVED / CANCELLED
    private LocalDateTime reportedAt;
    private LocalDateTime resolvedAt;

    public MaintenanceTicket() {}

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getTicketNo() { return ticketNo; }
    public void setTicketNo(String ticketNo) { this.ticketNo = ticketNo; }
    public long getRoomId() { return roomId; }
    public void setRoomId(long roomId) { this.roomId = roomId; }
    public Long getContractId() { return contractId; }
    public void setContractId(Long contractId) { this.contractId = contractId; }
    public String getReportedByType() { return reportedByType; }
    public void setReportedByType(String reportedByType) { this.reportedByType = reportedByType; }
    public Long getHandledBy() { return handledBy; }
    public void setHandledBy(Long handledBy) { this.handledBy = handledBy; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public BigDecimal getRepairCost() { return repairCost; }
    public void setRepairCost(BigDecimal repairCost) { this.repairCost = repairCost; }
    public String getPayerType() { return payerType; }
    public void setPayerType(String payerType) { this.payerType = payerType; }
    public String getChargeMethod() { return chargeMethod; }
    public void setChargeMethod(String chargeMethod) { this.chargeMethod = chargeMethod; }
    public Long getChargedInvoiceId() { return chargedInvoiceId; }
    public void setChargedInvoiceId(Long chargedInvoiceId) { this.chargedInvoiceId = chargedInvoiceId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getReportedAt() { return reportedAt; }
    public void setRecordedAt(LocalDateTime reportedAt) { this.reportedAt = reportedAt; }
    public LocalDateTime getResolvedAt() { return resolvedAt; }
    public void setResolvedAt(LocalDateTime resolvedAt) { this.resolvedAt = resolvedAt; }
}