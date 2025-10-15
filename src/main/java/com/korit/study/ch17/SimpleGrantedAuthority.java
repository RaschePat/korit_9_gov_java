package com.korit.study.ch17;

public class SimpleGrantedAuthority implements GrantedAuthority{
    String role;

    public SimpleGrantedAuthority(String role){
        this.role = role;
    }

    @Override
    public String getAuthority() {
        return role;
    }
}
