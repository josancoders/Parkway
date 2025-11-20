package com.example.parking_system.controller;

import com.example.parking_system.entity.ParkingLot;
import com.example.parking_system.service.ParkingLotService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/parkinglots")
@CrossOrigin(origins = "*")
public class ParkingLotController {

    private final ParkingLotService parkingLotService;

    public ParkingLotController(ParkingLotService parkingLotService) {
        this.parkingLotService = parkingLotService;
    }

    @PostMapping
    public ParkingLot createParkingLot(@RequestBody ParkingLot lot) {
        return parkingLotService.createParkingLot(lot);
    }

    @GetMapping
    public List<ParkingLot> getAllParkingLots() {
        return parkingLotService.getAllParkingLots();
    }

    @GetMapping("/{id}")
    public ParkingLot getParkingLotById(@PathVariable Long id) {
        return parkingLotService.getParkingLotById(id);
    }
}
