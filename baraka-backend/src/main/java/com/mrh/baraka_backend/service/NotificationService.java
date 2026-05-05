package com.mrh.baraka_backend.service;

import com.mrh.baraka_backend.dto.BasketResponse;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@Slf4j
@Service
public class NotificationService {

    private static final long SSE_TIMEOUT = 30L * 60L * 1000L;

    private final List<SseEmitter> emitters = new CopyOnWriteArrayList<>();

    public SseEmitter subscribe() {
        SseEmitter emitter = new SseEmitter(SSE_TIMEOUT);
        emitters.add(emitter);

        emitter.onCompletion(() -> emitters.remove(emitter));
        emitter.onTimeout(() -> emitters.remove(emitter));
        emitter.onError(error -> emitters.remove(emitter));

        return emitter;
    }

    public void notifyNewBasketCreated(BasketResponse basketResponse) {
        for (SseEmitter emitter : emitters) {
            try {
                emitter.send(SseEmitter.event()
                        .name("new-basket-settat")
                        .data(basketResponse));
            } catch (IOException exception) {
                emitters.remove(emitter);
                log.warn("Removed stale SSE emitter after basket notification failure", exception);
            }
        }
    }
}
