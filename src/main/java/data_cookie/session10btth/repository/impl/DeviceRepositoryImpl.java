package data_cookie.session10btth.repository.impl;

import data_cookie.session10btth.model.entity.Device;
import data_cookie.session10btth.repository.DeviceRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class DeviceRepositoryImpl implements DeviceRepository {
    List<Device> devicesList;
    public DeviceRepositoryImpl() {
        devicesList = new ArrayList<>();
        try {
            devicesList.add(new Device(1, "Màn hình Dell", "24 inch", "dell.jpg", 10, "DEVICE"));
            devicesList.add(new Device(2, "Loa Marshall", "Âm lượng lớn", "marshall.jpg", 20, "DEVICE"));
            devicesList.add(new Device(3, "Cáp HDMI", "1.5m", "hdmi.jpg", 50, "DEVICE"));
            devicesList.add(new Device(4, "Micro BCE", "Micro không dây", "micro.jpg", 30, "DEVICE"));
            devicesList.add(new Device(5, "Phòng lab 1", "Phòng lab hóa học", "hoahoc.jpg", 1, "LAB"));
            devicesList.add(new Device(6, "Phòng lab 2", "Phòng lab vật lý", "vatli.jpg", 1, "LAB"));
        }catch (Exception e){
            e.printStackTrace();
        }
    }



    @Override
    public List<Device> findAll() {
        return devicesList;
    }

    @Override
    public Device findById(Integer id) {
        return devicesList.stream().filter(device -> device.getId().equals(id)).findFirst().orElse(null);
    }
}
