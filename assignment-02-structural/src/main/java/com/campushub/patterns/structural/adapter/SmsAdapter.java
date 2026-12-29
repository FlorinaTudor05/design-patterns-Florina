package com.campushub.patterns.structural.adapter;

import com.campushub.domain.Channel;
import org.springframework.stereotype.Component;

@Component
public class SmsAdapter implements NotificationPort {
    private final SimulatedSmsProvider provider;

    public SmsAdapter(SimulatedSmsProvider provider) { this.provider = provider; }

    @Override
    public Channel channel() { return Channel.SMS; }

    @Override
    public DeliveryReceipt deliver(Notice notice) {
      var message = notice.subject() + ": " + notice.body();
      var number = provider.push(notice.phone(), message);return new DeliveryReceipt(channel(), "sms-" + number);
    }
}