package com.ewallet.gateway.entity;

import jakarta.persistence.*;
import org.springframework.scheduling.annotation.EnableAsync;

@Entity
@Table(name = "gateway_routes")
public class RouteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "route_id")
    private int id;

    @Column(name = "routeName", nullable = false, length = 200)
    private String routeName;

    @Column(name = "route_path",nullable = false, length = 1000)
    private String routePath;


    @Column(name = "redirect_url" , nullable = false, length = 5000)
    private String redirectUrl;

    @Column(name = "active" , nullable = false)
    private boolean active;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRouteName() {
        return routeName;
    }

    public void setRouteName(String routeName) {
        this.routeName = routeName;
    }

    public String getRoutePath() {
        return routePath;
    }

    public void setRoutePath(String routePath) {
        this.routePath = routePath;
    }

    public String getRedirectUrl() {
        return redirectUrl;
    }

    public void setRedirectUrl(String redirectUrl) {
        this.redirectUrl = redirectUrl;
    }

    public boolean getActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
