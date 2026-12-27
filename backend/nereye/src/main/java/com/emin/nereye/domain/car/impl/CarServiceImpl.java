package com.emin.nereye.domain.car.impl;

import com.emin.nereye.domain.brand.impl.Brand;
import com.emin.nereye.domain.brand.impl.BrandRepository;
import com.emin.nereye.domain.car.api.CarDto;
import com.emin.nereye.domain.car.api.CarService;
import com.emin.nereye.domain.color.impl.Color;
import com.emin.nereye.domain.color.impl.ColorRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CarServiceImpl implements CarService {
    private final CarMapper carMapper;
    private final BrandRepository brandRepository;
    private final ColorRepository colorRepository;
    private CarRepository carRepository;

    @Autowired
    public CarServiceImpl(CarRepository carRepository, CarMapper carMapper,
                          BrandRepository brandRepository, ColorRepository colorRepository) {
        this.carRepository = carRepository;
        this.carMapper = carMapper;
        this.brandRepository = brandRepository;
        this.colorRepository = colorRepository;
    }

    @Override
    public List<Car> findAll() {
        List<Car> carList = carRepository.findAll();
        return carList;
    }

    @Override
    public Car findById(Integer theId) {
        Optional<Car> result = carRepository.findById(theId);
        Car car = null;
        if (result.isPresent()) {
            car = result.get();
        } else throw new EntityNotFoundException("Araba Bulunamadı ");
        return car;
    }

    @Override
    @Transactional
    public void deleteById(Integer theId) {
        Car car = findById(theId);
        carRepository.delete(car);

    }

    @Override
    @Transactional
    public CarDto save(CarDto car) {
        // Always create a new car: an id from the client would overwrite a stored one
        car.setCar_id(null);
        carRepository.save(carMapper.toCar(car));
        return car;
    }

    @Override
    @Transactional
    public CarDto rent(CarDto car) {
        // Update the stored car: saving a car built from the DTO would drop its advertisement
        Car storedCar = findById(car.getCar_id());
        storedCar.setRented(true);
        return carMapper.toCarDto(carRepository.save(storedCar));
    }

    @Override
    @Transactional
    public void update(CarDto dto) {
        // Update the stored car: saving a car built from the DTO would drop its
        // advertisement and, through orphan removal, the other cars of its brand and color
        Car storedCar = findById(dto.getCar_id());
        carMapper.updateCar(dto, storedCar);
        storedCar.setBrand(findBrand(dto.getBrand()));
        storedCar.setColor(findColor(dto.getColor()));
        carRepository.save(storedCar);
    }

    private Brand findBrand(Brand brand) {
        if (brand == null) return null;
        return brandRepository.findById(brand.getId())
                .orElseThrow(() -> new EntityNotFoundException("Marka bulunamadı"));
    }

    private Color findColor(Color color) {
        if (color == null) return null;
        return colorRepository.findById(color.getColor_id())
                .orElseThrow(() -> new EntityNotFoundException("Renk bulunamadı"));
    }

    public CarDto getCar(int id) {
        return carMapper.toCarDto(findById(id));
    }


    @Override
    public List<CarDto> getAll(List<Car> cars) {
        List<CarDto> dtoList = new ArrayList<>();
        CarDto dto = new CarDto();
        for (Car c : cars) {
            dto = carMapper.toCarDto(c);
            dtoList.add(dto);
        }
        return dtoList;
    }
}


