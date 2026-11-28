package com.app.eventservice.kafka.event;

import com.app.eventservice.service.BookingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;

@Slf4j
@Component
@RequiredArgsConstructor
public class BookingRequestConsumer  {

    private final BookingResultProducer bookingResultProducer;
    private final BookingService bookingService;

    @KafkaListener(
            topics = "booking-requested-topic"
    )
    public void consume(BookingRequestedEvent event) {
        Booking

        BookingResultEvent result =
                new BookingResultEvent(
                        n
                );
        bookingResultProducer.publish(result).join();
    }
}