package com.ecommerce.inventory.models;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;

import java.util.List;

import com.ecommerce.common.models.Auditable;

@Entity
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Product extends Auditable {

    @Id
    @UuidGenerator
    @GeneratedValue
    @Column(name = "id",nullable = false,updatable = false,length = 36)
    private String id;

    @Column(name = "name")
    private String name;

    @Column(name = "stock")
    private String stock;

    @Column(name = "price",precision = 2)
    private double price;

    @Lob
    @Column(name = "description",columnDefinition = "TEXT",length = 2000)
    private String desc;

    @ElementCollection
    @CollectionTable(name = "product_details",joinColumns = @JoinColumn(name = "product_id"))
    @Column(name = "img_Url")
    private List<String> imagesUrl;

    @ElementCollection
    @CollectionTable(name = "product_details",joinColumns = @JoinColumn(name = "product_id"))
    @Column(name = "category")
    private List<String> category;

    @ElementCollection
    @CollectionTable(name = "product_details",joinColumns = @JoinColumn(name = "product_id"))
    @Column(name = "tag")
    private List<String> tags;
    
}
