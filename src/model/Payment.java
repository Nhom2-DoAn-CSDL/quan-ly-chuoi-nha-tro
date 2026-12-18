package model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Payment {
    private long id;
    private String receiptNo;
    private long invoiceId;
    private BigDecimal amount;
    private String paymentMethod; // CASH / TRANSFER
    private LocalDateTime paidAt;
    private long receivedBy;
    private String note;

    public Payment() {}

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getReceiptNo() { return receiptNo; }
    public void setReceiptNo(String receiptNo) { this.receiptNo = receiptNo; }
    public long getInvoiceId() { return invoiceId; }
    public void setInvoiceId(long invoiceId) { this.invoiceId = invoiceId; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
    public LocalDateTime getPaidAt() { return paidAt; }
    public void setPaidAt(LocalDateTime paidAt) { this.paidAt = paidAt; }
    public long getReceivedBy() { return receivedBy; }
    public void setReceivedBy(long receivedBy) { this.receivedBy = receivedBy; }
    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
}