package sv.gob.bcr.onec.sie.controller.api;

import sv.gob.bcr.onec.sie.dto.request.GreetingCreateRequest;
import sv.gob.bcr.onec.sie.dto.request.GreetingUpdateRequest;
import sv.gob.bcr.onec.sie.dto.response.GreetingResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Tag(name = "Greetings")
public interface GreetingApi {

    @Operation(summary = "Crear un saludo")
    @ApiResponse(responseCode = "201", description = "Created")
    ResponseEntity<GreetingResponse> create(@Valid @RequestBody GreetingCreateRequest request);

    @Operation(summary = "Obtener saludo por id")
    @ApiResponse(responseCode = "200", description = "OK")
    @ApiResponse(responseCode = "404", description = "Not found", content = @Content)
    ResponseEntity<GreetingResponse> getById(@PathVariable Long id);

    @Operation(summary = "Listar saludos")
    ResponseEntity<List<GreetingResponse>> list();

    @Operation(summary = "Actualizar saludo")
    @ApiResponse(responseCode = "200", description = "OK")
    @ApiResponse(responseCode = "404", description = "Not found", content = @Content)
    ResponseEntity<GreetingResponse> update(@PathVariable Long id, @Valid @RequestBody GreetingUpdateRequest request);

    @Operation(summary = "Eliminar saludo")
    @ApiResponse(responseCode = "204", description = "No Content")
    @ApiResponse(responseCode = "404", description = "Not found", content = @Content)
    ResponseEntity<Void> delete(@PathVariable Long id);
}
