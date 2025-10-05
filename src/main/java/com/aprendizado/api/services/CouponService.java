package com.aprendizado.api.services;

import com.aprendizado.api.domain.coupon.Coupon;
import com.aprendizado.api.domain.coupon.CouponRequestDTO;
import com.aprendizado.api.domain.event.Event;
import com.aprendizado.api.repositories.CouponRepository;
import com.aprendizado.api.repositories.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class CouponService {

    @Autowired
    private CouponRepository couponRepository;

    @Autowired
    private EventRepository eventRepository;

    public Coupon addCouponToEvent(UUID eventId, CouponRequestDTO data) {

        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new IllegalArgumentException("Event not found"));

        Coupon newCoupon = new Coupon();

        newCoupon.setDiscount(data.discount());
        newCoupon.setCode(data.code());
        newCoupon.setValid(new Date(data.valid()));
        newCoupon.setEvent(event);

        return couponRepository.save(newCoupon);
    }

    public List<Coupon> consultCoupons(UUID eventId, Date currentDate) {
        return couponRepository.findByEventIdAndValidAfter(eventId, currentDate);
    }
}
