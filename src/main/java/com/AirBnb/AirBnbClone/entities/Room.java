package com.AirBnb.AirBnbClone.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne()
    @JoinColumn
    private Hotel hotel;

    // INFO : With help of mapped by hibernate knows who is parent of relationship.
    @JsonIgnore
    @OneToMany(mappedBy = "room",cascade = CascadeType.REMOVE , orphanRemoval = true)
    private List<Inventory> inventoryList = new ArrayList<>();

    @Column(nullable = false , precision = 10,scale = 2)
    private BigDecimal basePrice;
    @Column(nullable = false)
    private String type;
    @Column(nullable = false , columnDefinition = "TEXT[]")
    private String[] photos;
    @Column(nullable = false , columnDefinition = "TEXT[]")
    private String[] amenities;
    @CreationTimestamp
    private LocalDate createdAt;
    @UpdateTimestamp
    private LocalDate updatedAt;
    @Column(nullable = false)
    private Integer totalCount;
    @Column(nullable = false)
    private Integer capacity;

}
