package model;

import java.math.BigDecimal;

public class RoomType {
    private long id;
    private String code;
    private String name;
    private BigDecimal areaM2;
    private int maxOccupants;
    private String description;

    public RoomType() {}

    public RoomType(long id, String code, String name, BigDecimal areaM2, int maxOccupants, String description) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.areaM2 = areaM2;
        this.maxOccupants = maxOccupants;
        this.description = description;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public BigDecimal getAreaM2() { return areaM2; }
    public void setAreaM2(BigDecimal areaM2) { this.areaM2 = areaM2; }
    public int getMaxOccupants() { return maxOccupants; }
    public void setMaxOccupants(int maxOccupants) { this.maxOccupants = maxOccupants; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    @Override
    public String toString() { return name; }
}