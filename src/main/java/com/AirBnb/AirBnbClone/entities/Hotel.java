package com.AirBnb.AirBnbClone.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Data
public class Hotel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // INFO : With help of mapped by hibernate knows who is parent of relationship.
    @JsonIgnore
    @OneToMany(mappedBy = "hotel", cascade = CascadeType.REMOVE, orphanRemoval = true)
    private List<Room> rooms = new ArrayList<>();

    @Column(nullable = false)
    private String city;
    @Column(nullable = false , columnDefinition = "TEXT[]")
    private String[] photos;
    @Column(nullable = false , columnDefinition = "TEXT[]")
    private String[] amenities;
    @Column(nullable = false)
    private Boolean active;
    @CreationTimestamp
    private LocalDate createdAt;
    @UpdateTimestamp
    private LocalDate updatedAt;
    @Embedded
    private HotelContact hotelContact;
}
