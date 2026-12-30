package entity;

import java.time.LocalDate;

public class Logbook {

    private String logbookID;
    private String fileName;
    private String filePath;
    private LocalDate uploadDate;
    private Placement placement;

    public Logbook(String logbookID, String fileName, String filePath, LocalDate uploadDate, Placement placement) {

        this.logbookID = logbookID;
        this.fileName = fileName;
        this.filePath = filePath;
        this.uploadDate = uploadDate;
        this.placement = placement;
    }

    public String getLogbookID() { return logbookID; }
    public String getFileName() { return fileName; }
    public String getFilePath() { return filePath; }
    public LocalDate getUploadDate() { return uploadDate; }

    public String getLogbookDetails() {
        return "Logbook ID: " + logbookID
                + "\nFile Name: " + fileName
                + "\nFile Path: " + filePath
                + "\nUpload Date: " + uploadDate;
    }

    public void updateLogbook(String filePath, String fileName) {
        this.filePath = filePath;
        this.fileName = fileName;
        this.uploadDate = LocalDate.now();
    }

    public Placement getPlacement() { return placement; }
}
