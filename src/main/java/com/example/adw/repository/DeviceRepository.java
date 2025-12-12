package com.example.adw.repository;

import com.example.adw.dao.Device;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DeviceRepository extends JpaRepository<Device,Integer> {
    Optional<Device> findByDeviceNumber(String DeviceNumber);

    boolean existsByDeviceNumber(String deviceNumber);

}
