package control;

import entity.Logbook;
import entity.Placement;

import java.io.File;
import java.time.LocalDate;
import java.util.UUID;

public class LogbookController {

    // Validate uploaded file
    public boolean validateFile(String filePath) {

        if (filePath == null || filePath.trim().isEmpty()) { return false; }

        File file = new File(filePath);

        if (!file.exists() || !file.isFile() || !file.canRead()) { return false; }

        String fileName = file.getName().toLowerCase();

        return fileName.endsWith(".pdf") || fileName.endsWith(".doc") || fileName.endsWith(".docx"); }

    // Upload Logbook
    public Logbook uploadLogbook(Placement placement, String filePath) {

        if (placement == null || !"APPROVED".equals(placement.getStatus()) || !validateFile(filePath)) { return null; }

        File file = new File(filePath);

        String logbookID = "LB-" + UUID.randomUUID().toString().substring(0, 8);

        return new Logbook(logbookID, file.getName(), file.getAbsolutePath(), LocalDate.now(), placement);
    }
}
