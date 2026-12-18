package model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class RoomRate {
    private long id;
    private long branchId;
    private long roomTypeId;
    private BigDecimal monthlyPrice;
    private LocalDate validFrom;
    private LocalDate validTo;

    public RoomRate() {}

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public long getBranchId() { return branchId; }
    public void setBranchId(long branchId) { this.branchId = branchId; }
    public long getRoomTypeId() { return roomTypeId; }
    public void setRoomTypeId(long roomTypeId) { this.roomTypeId = roomTypeId; }
    public BigDecimal getMonthlyPrice() { return monthlyPrice; }
    public void setMonthlyPrice(BigDecimal monthlyPrice) { this.monthlyPrice = monthlyPrice; }
    public LocalDate getValidFrom() { return validFrom; }
    public void setValidFrom(LocalDate validFrom) { this.validFrom = validFrom; }
    public LocalDate getValidTo() { return validTo; }
    public void setValidTo(LocalDate validTo) { this.validTo = validTo; }
}