package ru.purgin.MySecondTestAppSpringBoot.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import ru.purgin.MySecondTestAppSpringBoot.model.Response;
import ru.purgin.MySecondTestAppSpringBoot.util.DateTimeUtil;

import java.util.Date;


    @Service
    @Qualifier("ModifySystemTimeResponseService")
    public class ModifySystemTimeResponseService
        implements  ModifyResponseService{
        @Override
        public Response modify(Response response){
            response.setSystemTime(DateTimeUtil.getCustomFormat()
                    .format(new Date()));
            return response;
        }
    }

