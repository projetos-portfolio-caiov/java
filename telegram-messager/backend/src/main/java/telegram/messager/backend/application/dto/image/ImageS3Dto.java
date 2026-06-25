package telegram.messager.backend.application.dto.image;

import java.io.InputStream;

public record ImageS3Dto (
        InputStream image
) {
}
