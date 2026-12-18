package model;

public class Room {
    private long id;
    private long branchId;
    private long roomTypeId;
    private String roomCode;
    private int floorNo;
    private String status; // AVAILABLE / OCCUPIED / MAINTENANCE

    public Room() {}

    public Room(long id, long branchId, long roomTypeId, String roomCode, int floorNo, String status) {
        this.id = id;
        this.branchId = branchId;
        this.roomTypeId = roomTypeId;
        this.roomCode = roomCode;
        this.floorNo = floorNo;
        this.status = status;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public long getBranchId() { return branchId; }
    public void setBranchId(long branchId) { this.branchId = branchId; }
    public long getRoomTypeId() { return roomTypeId; }
    public void setRoomTypeId(long roomTypeId) { this.roomTypeId = roomTypeId; }
    public String getRoomCode() { return roomCode; }
    public void setRoomCode(String roomCode) { this.roomCode = roomCode; }
    public int getFloorNo() { return floorNo; }
    public void setFloorNo(int floorNo) { this.floorNo = floorNo; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() { return roomCode; }
}