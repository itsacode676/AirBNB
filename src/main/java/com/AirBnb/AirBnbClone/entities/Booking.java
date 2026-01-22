package com.AirBnb.AirBnbClone.entities;

import com.AirBnb.AirBnbClone.entities.enums.BookingStatus;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.util.Set;

@Entity
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn
    private Hotel hotel;
    @ManyToOne
    @JoinColumn
    private Room room;

    @ManyToOne
    @JoinColumn
    private User user;

    @Column(nullable = false)
    private Boolean closed;
    @CreationTimestamp
    private LocalDate createdAt;
    @UpdateTimestamp
    private LocalDate updatedAt;

    @Enumerated(EnumType.STRING)
    private BookingStatus status;

    private LocalDate checkInDate;

    private LocalDate checkOutDate;

    @OneToOne
    @JoinColumn
    private Payment paymentId;

    @ManyToMany
    @JoinTable
    private Set<Guest> guests;

}
