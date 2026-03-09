package sv.gob.bcr.onec.sie.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(name = "GreetingCreateRequest")
public record GreetingCreateRequest(
        @NotBlank String mensaje
) { }
