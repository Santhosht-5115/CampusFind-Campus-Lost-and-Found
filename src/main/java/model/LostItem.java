package model;

import java.sql.Date;

public class LostItem {

    private int lostId;
    private int userId;
    private String itemName;
    private String category;
    private String brand;
    private String color;
    private String description;
    private String lostLocation;
    private Date lostDate;
    private String imagePath;
    private String status;
    
    public LostItem() {
    	
    }
	public LostItem(int lostId, int userId, String itemName, String category, String brand, String color,
			String description, String lostLocation, Date lostDate, String imagePath, String status) {
		
		super();
		this.lostId = lostId;
		this.userId = userId;
		this.itemName = itemName;
		this.category = category;
		this.brand = brand;
		this.color = color;
		this.description = description;
		this.lostLocation = lostLocation;
		this.lostDate = lostDate;
		this.imagePath = imagePath;
		this.status = status;
	}
	public int getLostId() {
		return lostId;
	}
	public void setLostId(int lostId) {
		this.lostId = lostId;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getItemName() {
		return itemName;
	}
	public void setItemName(String itemName) {
		this.itemName = itemName;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getLostLocation() {
		return lostLocation;
	}
	public void setLostLocation(String lostLocation) {
		this.lostLocation = lostLocation;
	}
	public Date getLostDate() {
		return lostDate;
	}
	public void setLostDate(Date lostDate) {
		this.lostDate = lostDate;
	}
	public String getImagePath() {
		return imagePath;
	}
	public void setImagePath(String imagePath) {
		this.imagePath = imagePath;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}

}
