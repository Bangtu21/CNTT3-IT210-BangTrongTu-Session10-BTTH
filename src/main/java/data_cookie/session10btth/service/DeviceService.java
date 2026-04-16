package data_cookie.session10btth.service;

import data_cookie.session10btth.model.entity.Device;

import java.util.List;

public interface DeviceService {
    List<Device> getAllDevices();

    Device getDeviceById(Integer id);
}
