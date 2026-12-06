package model;

import java.sql.Date;

public class FoundItem {
	
	private int foundId;
	private int userId;
	private String itemName;
	private String category;
	private String brand;
	private String color;
	private String description;
	private String foundLocation;
	private Date foundDate;
	private String imagePath;
	private String status;
	
	public FoundItem() {
	}

	public FoundItem(int foundId, int userId, String itemName,
	                 String category, String brand, String color,
	                 String description, String foundLocation,
	                 Date foundDate, String imagePath, String status) {

	    this.foundId = foundId;
	    this.userId = userId;
	    this.itemName = itemName;
	    this.category = category;
	    this.brand = brand;
	    this.color = color;
	    this.description = description;
	    this.foundLocation = foundLocation;
	    this.foundDate = foundDate;
	    this.imagePath = imagePath;
	    this.status = status;
	}

	public int getFoundId() {
		return foundId;
	}

	public void setFoundId(int foundId) {
		this.foundId = foundId;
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

	public String getFoundLocation() {
		return foundLocation;
	}

	public void setFoundLocation(String foundLocation) {
		this.foundLocation = foundLocation;
	}

	public Date getFoundDate() {
		return foundDate;
	}

	public void setFoundDate(Date foundDate) {
		this.foundDate = foundDate;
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
