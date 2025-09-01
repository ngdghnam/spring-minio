package hnamdev.springmino.Services;

import io.minio.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;

@Service
public class FileService {

    @Value("${integration.minio.bucket-name}")
    private String bucketName;

    @Autowired()
    private MinioClient minioClient;

    public String uploadFile(MultipartFile file) throws Exception {
        String fileName = file.getOriginalFilename();
        InputStream fileStream = file.getInputStream();

        if(!minioClient.bucketExists(BucketExistsArgs.builder().bucket(bucketName).build())) {
            minioClient.makeBucket(MakeBucketArgs.builder().bucket(bucketName).build());
        }

        PutObjectArgs putObjectArgs = PutObjectArgs.builder()
                .bucket(bucketName)
                .object(fileName)
                .stream(fileStream, file.getSize(), -1)
                .contentType(file.getContentType())
                .build();

        ObjectWriteResponse response = minioClient.putObject(putObjectArgs);

        return response.toString();
    }

    public InputStream downloadFile(String fileName) throws Exception {
        try {
            GetObjectResponse in = minioClient.getObject(GetObjectArgs.builder().bucket(bucketName).object(fileName).build());
            return in;
        } catch (Exception e) {
            System.out.println("Error occur: " + e);
        }
        return null;
    }
}
