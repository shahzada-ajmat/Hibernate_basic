package com.telusko;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "alien_data")
public class Alien {

    @Id
    @Column(name = "a_id")
    private int aid;

    @Column(name = "a_name")
    private String aname;

    private String tech;

    public Alien() {}

    public Alien(int aid, String aname, String tech) {
        this.aid = aid;
        this.aname = aname;
        this.tech = tech;
    }

    @Override
    public String toString() {
        return "Alien [ID=" + aid + ", Name=" + aname + ", Tech=" + tech + "]";
    }
}