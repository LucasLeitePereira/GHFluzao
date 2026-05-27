package com.scmflusao.model;

import java.util.ArrayList;
import java.util.List;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "products")
public class Product {

    @Id
    private String id;
    private String name;
    private String description;
    private String manufacturingCityId;
    private RegistrationStatus status;
    private List<ProductComponent> components = new ArrayList<>();

    public Product() {
    }

    public Product(String id, String name, String description, String manufacturingCityId,
                   RegistrationStatus status, List<ProductComponent> components) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.manufacturingCityId = manufacturingCityId;
        this.status = status;
        this.components = components;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getManufacturingCityId() {
        return manufacturingCityId;
    }

    public void setManufacturingCityId(String manufacturingCityId) {
        this.manufacturingCityId = manufacturingCityId;
    }

    public RegistrationStatus getStatus() {
        return status;
    }

    public void setStatus(RegistrationStatus status) {
        this.status = status;
    }

    public List<ProductComponent> getComponents() {
        return components;
    }

    public void setComponents(List<ProductComponent> components) {
        this.components = components;
    }
}
