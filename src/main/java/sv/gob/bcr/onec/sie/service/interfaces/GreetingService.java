package sv.gob.bcr.onec.sie.service.interfaces;

import sv.gob.bcr.onec.sie.dto.request.GreetingCreateRequest;
import sv.gob.bcr.onec.sie.dto.request.GreetingUpdateRequest;
import sv.gob.bcr.onec.sie.dto.response.GreetingResponse;

import java.util.List;

public interface GreetingService {
    GreetingResponse create(GreetingCreateRequest request);
    GreetingResponse getById(Long id);
    List<GreetingResponse> list();
    GreetingResponse update(Long id, GreetingUpdateRequest request);
    void delete(Long id);
}
