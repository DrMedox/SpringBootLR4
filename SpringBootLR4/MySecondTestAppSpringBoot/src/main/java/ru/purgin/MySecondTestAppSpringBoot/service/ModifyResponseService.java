package ru.purgin.MySecondTestAppSpringBoot.service;

import org.springframework.stereotype.Service;
import ru.purgin.MySecondTestAppSpringBoot.model.Response;

@Service
public interface ModifyResponseService {
Response modify(Response response);
}
