package sv.gob.bcr.onec.sie.controller;

import sv.gob.bcr.onec.sie.controller.api.GreetingApi;
import sv.gob.bcr.onec.sie.dto.request.GreetingCreateRequest;
import sv.gob.bcr.onec.sie.dto.request.GreetingUpdateRequest;
import sv.gob.bcr.onec.sie.dto.response.GreetingResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sv.gob.bcr.onec.sie.service.interfaces.GreetingService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/greetings")
public class GreetingController implements GreetingApi {

    private final GreetingService service;

    @Override
    @PostMapping
    public ResponseEntity<GreetingResponse> create(@Valid @RequestBody GreetingCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @Override
    @GetMapping("/{id}")
    public ResponseEntity<GreetingResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @Override
    @GetMapping
    public ResponseEntity<List<GreetingResponse>> list() {
        return ResponseEntity.ok(service.list());
    }

    @Override
    @PutMapping("/{id}")
    public ResponseEntity<GreetingResponse> update(@PathVariable Long id, @Valid @RequestBody GreetingUpdateRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @Override
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
