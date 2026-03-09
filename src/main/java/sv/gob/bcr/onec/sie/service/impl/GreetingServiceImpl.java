package sv.gob.bcr.onec.sie.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sv.gob.bcr.onec.sie.dto.request.GreetingCreateRequest;
import sv.gob.bcr.onec.sie.dto.request.GreetingUpdateRequest;
import sv.gob.bcr.onec.sie.dto.response.GreetingResponse;
import sv.gob.bcr.onec.sie.entity.Greeting;
import sv.gob.bcr.onec.sie.exception.NotFoundException;
import sv.gob.bcr.onec.sie.repository.GreetingRepository;
import sv.gob.bcr.onec.sie.service.interfaces.GreetingService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GreetingServiceImpl implements GreetingService {

    private final GreetingRepository greetingRepository;

    private GreetingResponse toResponse(Greeting obj) {
        return GreetingResponse.builder()
                .id(obj.getId())
                .mensaje(obj.getMensaje())
                .build();
    }

    @Override
    @Transactional
    public GreetingResponse create(GreetingCreateRequest request) {
        Greeting entity = Greeting.builder()
                .mensaje(request.mensaje())
                .build();
        return toResponse(greetingRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public GreetingResponse getById(Long id) {
        Greeting entity = greetingRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Greeting not found. id=" + id));
        return toResponse(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<GreetingResponse> list() {
        return greetingRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    @Transactional
    public GreetingResponse update(Long id, GreetingUpdateRequest request) {
        Greeting entity = greetingRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Greeting not found. id=" + id));
        entity.setMensaje(request.mensaje());
        return toResponse(greetingRepository.save(entity));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!greetingRepository.existsById(id)) {
            throw new NotFoundException("Greeting not found. id=" + id);
        }
        greetingRepository.deleteById(id);
    }
}
