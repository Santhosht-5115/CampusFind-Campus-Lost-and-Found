package model;

public class Match {

    private int matchId;
    private int lostId;
    private int foundId;
    private double matchScore;
    private String matchStatus;

    private String lostItemName;
    private String foundItemName;

    private String foundUserName;
    private String foundUserEmail;
    private String foundUserPhone;

    private String lostItemStatus;
    private String foundItemStatus;
    
    private String lostImagePath;
    private String foundImagePath;

    public Match() {
    }

    public int getMatchId() {
        return matchId;
    }

    public void setMatchId(int matchId) {
        this.matchId = matchId;
    }

    public int getLostId() {
        return lostId;
    }

    public void setLostId(int lostId) {
        this.lostId = lostId;
    }

    public int getFoundId() {
        return foundId;
    }

    public void setFoundId(int foundId) {
        this.foundId = foundId;
    }

    public double getMatchScore() {
        return matchScore;
    }

    public void setMatchScore(double matchScore) {
        this.matchScore = matchScore;
    }

    public String getMatchStatus() {
        return matchStatus;
    }

    public void setMatchStatus(String matchStatus) {
        this.matchStatus = matchStatus;
    }

    public String getLostItemName() {
        return lostItemName;
    }

    public void setLostItemName(String lostItemName) {
        this.lostItemName = lostItemName;
    }

    public String getFoundItemName() {
        return foundItemName;
    }

    public void setFoundItemName(String foundItemName) {
        this.foundItemName = foundItemName;
    }

    public String getFoundUserName() {
        return foundUserName;
    }

    public void setFoundUserName(String foundUserName) {
        this.foundUserName = foundUserName;
    }

    public String getFoundUserEmail() {
        return foundUserEmail;
    }

    public void setFoundUserEmail(String foundUserEmail) {
        this.foundUserEmail = foundUserEmail;
    }

    public String getFoundUserPhone() {
        return foundUserPhone;
    }

    public void setFoundUserPhone(String foundUserPhone) {
        this.foundUserPhone = foundUserPhone;
    }

    public String getLostItemStatus() {
        return lostItemStatus;
    }

    public void setLostItemStatus(String lostItemStatus) {
        this.lostItemStatus = lostItemStatus;
    }

    public String getFoundItemStatus() {
        return foundItemStatus;
    }

    public void setFoundItemStatus(String foundItemStatus) {
        this.foundItemStatus = foundItemStatus;
    }
    
    public String getLostImagePath() {
        return lostImagePath;
    }

    public void setLostImagePath(String lostImagePath) {
        this.lostImagePath = lostImagePath;
    }

    public String getFoundImagePath() {
        return foundImagePath;
    }

    public void setFoundImagePath(String foundImagePath) {
        this.foundImagePath = foundImagePath;
    }
}