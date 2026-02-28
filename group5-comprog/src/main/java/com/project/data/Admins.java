package com.project.data;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;

public class Admins {

    private LinkedHashMap<String, Admin> admins;

    public Admins(){
        admins = new LinkedHashMap<>();
    }

    public LinkedHashMap<String, Admin> getAdmins() {
        return admins;
    }

    public void setAdmins(LinkedHashMap<String, Admin> admins) {
        this.admins = admins;
    }

    public void insert(Admin admin){
        String recordId = String.valueOf(System.nanoTime());
        admins.put(recordId, admin);
    }

    public void update(String recordId, Admin admin){
        admins.put(recordId, admin);
    }

    public void delete(String recordId){
        admins.remove(recordId);
    }

    public void delete(Admin admin){
        String recordId = admins.entrySet().stream()
                .distinct()
                .filter(entry -> entry.getValue().getId().equals(admin.getId()))
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
        admins.remove(recordId);
    }
    
    public Admin findByCredential(String username, String password){
        return admins.entrySet().stream()
                .distinct()
                .filter(entry -> {
                    return entry.getValue().getUsername().equals(username) && 
                    entry.getValue().getPassword().equals(password);
                })
                .map(Map.Entry::getValue)
                .findFirst()
                .orElse(null);
    }
}
