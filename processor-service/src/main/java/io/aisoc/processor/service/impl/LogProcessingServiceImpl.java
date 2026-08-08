package io.aisoc.processor.service.impl;

import io.aisoc.common.event.RawLogEvent;
import io.aisoc.processor.service.LogProcessingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class LogProcessingServiceImpl implements LogProcessingService {

    @Override
    public void process(RawLogEvent event) {

        log.info("""
                
==============================
PROCESSOR RECEIVED EVENT
==============================
ID          : {}
Application : {}
Service     : {}
Host        : {}
Level       : {}
Message     : {}
Timestamp   : {}
==============================
""",
                event.id(),
                event.application(),
                event.service(),
                event.host(),
                event.level(),
                event.message(),
                event.timestamp());

    }
}