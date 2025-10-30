package com.backlogin.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backlogin.entities.Sensor;
import com.backlogin.service.SensorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/sensor")
public class SensorController {

	@Autowired
	private final SensorService sensorService;
	
	public SensorController(SensorService sensorService) {
		this.sensorService = sensorService;
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Sensor> buscarSensorsId(@PathVariable Long IdSens) {
		Sensor sensor = sensorService.buscarSensorPorId(IdSens);
		if (sensor != null) {
			return ResponseEntity.ok(sensor);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@GetMapping("/")
	public ResponseEntity<List<Sensor>> buscarTodosSensor() {
		List<Sensor> sensor = sensorService.buscarTodosSensor();
		return ResponseEntity.ok(sensor);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Sensor> alterarSensor(@PathVariable Long idSens, @RequestBody @Valid Sensor sensor) {
		Sensor atualizaSensor = sensorService.atualizarSensor(idSens, sensor);
		if (atualizaSensor != null) {
			return ResponseEntity.ok(atualizaSensor);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Sensor> apagarSensor(@PathVariable Long idSens) {
		boolean apagarSensor = sensorService.apagarSensor(idSens);
		if (apagarSensor) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build(); 
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
