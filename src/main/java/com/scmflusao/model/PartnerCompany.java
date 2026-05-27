package com.scmflusao.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "partner_companies")
public class PartnerCompany {

    @Id
    private String id;
    private String name;
    private String taxId;
    private boolean active;

    public PartnerCompany() {
    }

    public PartnerCompany(String id, String name, String taxId, boolean active) {
        this.id = id;
        this.name = name;
        this.taxId = taxId;
        this.active = active;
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

    public String getTaxId() {
        return taxId;
    }

    public void setTaxId(String taxId) {
        this.taxId = taxId;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
