package hnamdev.springmino.Controllers;

import com.google.common.net.HttpHeaders;
import hnamdev.springmino.Services.FileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;

@RestController
@RequestMapping("/file")
public class FileController {
    @Autowired
    FileService fileService;

    @PostMapping("/upload")
    public ResponseEntity<String> upload(@RequestParam("file") MultipartFile file) {
        try {
            String response = fileService.uploadFile(file);
            return ResponseEntity.ok(response);
        } catch(Exception e) {
            return ResponseEntity.status(500).body("Error uploading file" + e.getMessage());
        }
    }

    @GetMapping("/download/fileName")
    public ResponseEntity<byte[]> downloadFileName(@PathVariable String fileName) {
        try {
            InputStream fileStream = fileService.downloadFile(fileName);
            byte[] content = fileStream.readAllBytes();
            return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fileName + "\"")
                    .contentType(MediaType.APPLICATION_OCTET_STREAM).body(content);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(null);
        }
    }
}
