package com.AirBnb.AirBnbClone.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(uniqueConstraints = {
        @UniqueConstraint(columnNames = {"room","date","hotel"})
})
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Inventory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn
    private Hotel hotel;
    @ManyToOne
    @JoinColumn
    private Room room;
    @Column(nullable = false)
    private LocalDate date;
    @Column(nullable = false)
    private Integer bookedCount;

    @Column(nullable = false)
    private Integer reservedCount;
    @Column(nullable = false)
    private Integer totalCount;
    @Column(nullable = false)
    private Boolean closed;
    @CreationTimestamp
    private LocalDate createdAt;
    @UpdateTimestamp
    private LocalDate updatedAt;
    @Column(nullable = false,precision = 10,scale = 2)
    private BigDecimal price ;

    @Column(nullable = false,precision = 10,scale = 2)
    private BigDecimal basePrice ;
    @Column(precision = 3 , scale = 2)
    private BigDecimal surgeFactor;
    @Column(nullable = false)
    private String city;

}
