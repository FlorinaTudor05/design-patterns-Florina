package com.campushub.patterns.structural.adapter;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class NotificationAdaptersTest {

    @Test
    void smsAdapterSendsJoinedTextToPhoneAndReturnsReference() {
        var provider = mock(SimulatedSmsProvider.class);
        when(provider.push("+15550100005", "Confirmed: See you there")).thenReturn(42L);

        var notice = new NotificationPort.Notice("ana@example.com", "+15550100005", "Confirmed", "See you there");
        var receipt = new SmsAdapter(provider).deliver(notice);

        assertThat(receipt.reference()).isEqualTo("sms-42");
    }
        @Test
    void emailAdapterSendsDraftToInboxAndReturnsReference() {
        var provider = mock(SimulatedEmailProvider.class);
        when(provider.submit(new SimulatedEmailProvider.EmailDraft(
                "ana@example.com", "Confirmed", "See you there")))
                .thenReturn(new SimulatedEmailProvider.EmailTicket("mail-1"));

        var notice = new NotificationPort.Notice("ana@example.com", "+15550100005", "Confirmed", "See you there");
        var receipt = new EmailAdapter(provider).deliver(notice);

        assertThat(receipt.reference()).isEqualTo("mail-1");
    }
}