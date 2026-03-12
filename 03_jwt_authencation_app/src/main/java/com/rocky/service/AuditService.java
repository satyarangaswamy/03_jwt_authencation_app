package com.rocky.service;

public interface AuditService {

    void log(String username, String action, String ip);

}