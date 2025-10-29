package ru.purgin.MySecondTestAppSpringBoot.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.purgin.MySecondTestAppSpringBoot.model.Request;

@Slf4j
@Service("ModifySourceRequestService")
public class ModifySourceRequestService implements ModifyRequestService {
    @Override
    public Request modify(Request request) {
        String before = request.getSource();
        String after = (before == null || before.isBlank()) ? "service1" : before + "-service1";
        request.setSource(after);
        log.info("Request.source changed: '{}' -> '{}'", before, after);
        return request;
    }
}
