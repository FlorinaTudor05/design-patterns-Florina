package com.campushub.patterns.structural.facade;

import com.campushub.domain.AddOn;
import com.campushub.domain.Channel;
import com.campushub.dto.BookingContracts.BookingRequest;
import com.campushub.exception.CampusException;
import com.campushub.repository.BookingRepository;
import com.campushub.repository.NotificationRepository;
import com.campushub.service.BookingLedger;
import com.campushub.service.BookingPricingService;
import com.campushub.service.BookingValidation;
import com.campushub.service.NotificationService;
import java.util.Set;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoSpyBean;
import org.springframework.transaction.annotation.Transactional;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.inOrder;

@SpringBootTest
@Transactional
class ReservationFacadeTest {

    @Autowired ReservationFacade facade;
    @Autowired BookingRepository bookings;
    @Autowired NotificationRepository notifications;

    @MockitoSpyBean BookingValidation validation;
    @MockitoSpyBean BookingPricingService pricing;
    @MockitoSpyBean NotificationService sender;
    @MockitoSpyBean BookingLedger ledger;

    @Test
    void successfulBookingIsSavedAndConfirmedBySms() {
        long bookingsBefore = bookings.count();
        long notificationsBefore = notifications.count();
        var request = new BookingRequest(2L, 3L, Set.of(AddOn.CERTIFICATE), Channel.SMS);

        var booking = facade.reserve(request);

        assertThat(booking.total()).isEqualByComparingTo("105.00");
        assertThat(booking.confirmationReference()).startsWith("sms-");
        assertThat(bookings.count()).isEqualTo(bookingsBefore + 1);
        assertThat(notifications.count()).isEqualTo(notificationsBefore + 1);
    }

    @Test
    void refusedBookingSavesAndSendsNothing() {
        long bookingsBefore = bookings.count();
        long notificationsBefore = notifications.count();
        var request = new BookingRequest(4L, 3L, Set.of(), Channel.EMAIL);

        assertThatThrownBy(() -> facade.reserve(request)).isInstanceOf(CampusException.class);

        assertThat(bookings.count()).isEqualTo(bookingsBefore);
        assertThat(notifications.count()).isEqualTo(notificationsBefore);
    }

    @Test
    void reservationStepsHappenInOrder() {
        var request = new BookingRequest(2L, 3L, Set.of(AddOn.CERTIFICATE), Channel.SMS);

        facade.reserve(request);

        var order = inOrder(validation, pricing, sender, ledger);
        order.verify(validation).validate(any());
        order.verify(pricing).quote(any(), any(), any());
        order.verify(sender).send(any(), any(), any(), any(), any());
        order.verify(ledger).record(any());
    }
}