package ru.purgin.MySecondTestAppSpringBoot.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.*;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import jakarta.validation.Valid;

import ru.purgin.MySecondTestAppSpringBoot.exception.UnsupportedCodeException;
import ru.purgin.MySecondTestAppSpringBoot.exception.ValidationFailedException;
import ru.purgin.MySecondTestAppSpringBoot.model.*;
import ru.purgin.MySecondTestAppSpringBoot.service.*;

@Slf4j
@RestController
@RequestMapping("/api")
public class MyController {

    private final ValidationService validationService;
    private final ModifyResponseService modifyOperationUid;
    private final ModifyResponseService modifySystemTime;
    private final ModifyRequestService modifyRequestService;
    private final RestTemplate restTemplate;

    public MyController(
            ValidationService validationService,
            @Qualifier("ModifyOperationUidResponseService") ModifyResponseService modifyOperationUid,
            @Qualifier("ModifySystemTimeResponseService") ModifyResponseService modifySystemTime,
            @Qualifier("ModifySourceRequestService") ModifyRequestService modifyRequestService,
            RestTemplate restTemplate) {
        this.validationService = validationService;
        this.modifyOperationUid = modifyOperationUid;
        this.modifySystemTime = modifySystemTime;
        this.modifyRequestService = modifyRequestService;
        this.restTemplate = restTemplate;
    }

    @PostMapping("/process")
    public ResponseEntity<Response> process(@Valid @RequestBody Request request,
                                            BindingResult bindingResult)
            throws ValidationFailedException {

        log.info("Incoming request (S1): {}", request);

        // валидация
        validationService.isValid(bindingResult);

        // условие из ЛР2
        if ("123".equals(request.getUid())) {
            log.error("Unsupported uid encountered: {}", request.getUid());
            throw new UnsupportedCodeException("uid 123 is not supported");
        }

        // модификация REQUEST (ЛР4)
        request = modifyRequestService.modify(request);

        // базовый RESPONSE и модификации (ЛР3 — остаются)
        Response response = Response.builder()
                .uid(request.getUid())
                .operationUid(request.getOperationUid())
                .systemTime(request.getSystemTime())
                .code(Codes.SUCCESS)
                .errorCode(ErrorCodes.EMPTY)
                .errorMessage(ErrorMessages.EMPTY)
                .build();

        response = modifyOperationUid.modify(response);
        log.info("Response after ModifyOperationUid (S1): {}", response);

        response = modifySystemTime.modify(response);
        log.info("Response after ModifySystemTime (S1): {}", response);

        // отправка модифицированного REQUEST в Сервис 2 (8084)
        String url = "http://localhost:8084/api/process";
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        // тайм-метка для замера в Сервисе 2
        headers.add("X-Start-Millis", String.valueOf(System.currentTimeMillis()));

        HttpEntity<Request> entity = new HttpEntity<>(request, headers);
        log.info("Forwarding modified Request to S2: {}", request);
        ResponseEntity<Response> s2Resp = restTemplate.postForEntity(url, entity, Response.class);

        log.info("Got response from S2: {}", s2Resp.getBody());
        return s2Resp; // возвращаем клиенту ответ Сервиса 2
    }
}
