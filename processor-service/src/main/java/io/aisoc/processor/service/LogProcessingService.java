package io.aisoc.processor.service;

import io.aisoc.common.event.RawLogEvent;

public interface LogProcessingService {

    void process(RawLogEvent event);

}