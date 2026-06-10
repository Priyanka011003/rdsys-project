package rdsavvy.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import rdsavvy.entity.SystemSettings;

public interface SystemSettingsRepository
        extends JpaRepository<SystemSettings, Long> {

}