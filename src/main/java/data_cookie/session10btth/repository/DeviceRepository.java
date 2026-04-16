package data_cookie.session10btth.repository;

import data_cookie.session10btth.model.entity.Device;

import java.util.List;

public interface DeviceRepository {
    List<Device> findAll();

    Device findById(Integer id);
}
