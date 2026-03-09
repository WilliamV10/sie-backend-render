package sv.gob.bcr.onec.sie.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
@Schema(name = "GreetingResponse")
public class GreetingResponse {
    private Long id;
    private String mensaje;
}
