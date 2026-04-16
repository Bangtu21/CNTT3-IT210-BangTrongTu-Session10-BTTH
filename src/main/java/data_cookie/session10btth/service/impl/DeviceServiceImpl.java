package data_cookie.session10btth.service.impl;

import data_cookie.session10btth.model.entity.Device;
import data_cookie.session10btth.repository.DeviceRepository;
import data_cookie.session10btth.service.DeviceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeviceServiceImpl implements DeviceService {
    @Autowired
    private DeviceRepository deviceRepository;

    @Override
    public List<Device> getAllDevices() {
        return deviceRepository.findAll();
    }

    @Override
    public Device getDeviceById(Integer id) {
        return deviceRepository.findById(id);
    }
}
