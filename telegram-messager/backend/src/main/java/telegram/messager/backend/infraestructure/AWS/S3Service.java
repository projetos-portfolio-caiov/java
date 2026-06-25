package telegram.messager.backend.infraestructure.AWS;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;

import java.io.InputStream;

@Slf4j
@Service
public class S3Service {

    private final S3Client s3Client;

    @Value("${aws.s3.nome-bucket}")
    private String bucket;

    public S3Service(S3Client s3Client) {
        this.s3Client = s3Client;
    }

    public byte[] baixarArquivoBytes(String key) {

        long start = System.currentTimeMillis();

        try (InputStream is = s3Client.getObject(
                GetObjectRequest.builder()
                        .bucket(bucket)
                        .key(key)
                        .build()
        )) {

            byte[] data = is.readAllBytes();

            log.info("[S3][OK] key={} sizeKB={} timeMs={}",
                    key, data.length / 1024,
                    System.currentTimeMillis() - start);

            return data;

        } catch (Exception e) {
            throw new RuntimeException("Erro S3", e);
        }
    }
}