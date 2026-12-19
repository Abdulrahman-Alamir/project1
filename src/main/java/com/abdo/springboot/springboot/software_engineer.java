package com.abdo.springboot.springboot;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.Objects;

@Entity

public class software_engineer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String track;
    public software_engineer() {}

    public software_engineer(Integer id,
                             String name,
                             String track) {
        this.id = id;
        this.name = name;
        this.track = track;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTrack() {
        return track;
    }

    public void setTrack(String track) {
        this.track = track;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        software_engineer that = (software_engineer) o;
        return Objects.equals(id, that.id) && Objects.equals(name, that.name) && Objects.equals(track, that.track);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, track);
    }
}
