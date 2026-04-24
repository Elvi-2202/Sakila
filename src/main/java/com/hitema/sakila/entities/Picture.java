package com.hitema.sakila.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "picture")
public class Picture {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String type;

    @Column(name = "entity_id")
    private Integer entityId;

    @Lob
    @Column(columnDefinition = "LONGBLOB")
    private byte[] picture;

    @Column(name = "last_update")
    private LocalDateTime lastUpdate;

    public Picture() {}

    public Integer getId() {
        return id; }
    public void setId(Integer id) {
        this.id = id; }

    public String getType() {
        return type; }
    public void setType(String type) {
        this.type = type; }

    public Integer getEntityId() {
        return entityId; }
    public void setEntityId(Integer entityId) {
        this.entityId = entityId; }

    public byte[] getPicture() {
        return picture; }
    public void setPicture(byte[] picture) {
        this.picture = picture; }

    public LocalDateTime getLastUpdate() {
        return lastUpdate; }
    public void setLastUpdate(LocalDateTime lastUpdate) {
        this.lastUpdate = lastUpdate; }
}