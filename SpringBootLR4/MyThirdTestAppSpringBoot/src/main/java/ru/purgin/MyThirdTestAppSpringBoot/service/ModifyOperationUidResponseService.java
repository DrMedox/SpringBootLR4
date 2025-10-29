package ru.purgin.MyThirdTestAppSpringBoot.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import ru.purgin.MyThirdTestAppSpringBoot.model.Response;

import java.util.UUID;

@Slf4j
@Service
@Qualifier("ModifyOperationUidResponseService")
public class ModifyOperationUidResponseService implements ModifyResponseService {

    @Override
    public Response modify(Response response) {
        String before = response.getOperationUid();
        String next = UUID.randomUUID().toString();
        response.setOperationUid(next);
        log.info("Response.operationUid changed: '{}' -> '{}'", before, next);
        return response;
    }
}
