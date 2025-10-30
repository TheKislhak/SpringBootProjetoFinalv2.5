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

import com.backlogin.entities.Talhoes;
import com.backlogin.service.TalhoesService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/talhões")
public class TalhoesController {
	@Autowired
	private final TalhoesService talhoesService;
	
	public TalhoesController(TalhoesService talhoesService) {
		this.talhoesService = talhoesService;
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Talhoes> buscarTalhoesId(@PathVariable Long IdTalhoes) {
		Talhoes talhoes = talhoesService.buscarTalhoesPorId(IdTalhoes);
		if (talhoes != null) {
			return ResponseEntity.ok(talhoes);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@GetMapping("/")
	public ResponseEntity<List<Talhoes>> buscarTodosTalhoes() {
		List<Talhoes> talhoes = talhoesService.buscarTodosTalhoes();
		return ResponseEntity.ok(talhoes);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Talhoes> alterarTalhoes(@PathVariable Long idTalhoes, @RequestBody @Valid Talhoes talhoes) {
		Talhoes atualizaTalhoes = talhoesService.atualizarTalhoes(idTalhoes, talhoes);
		if (atualizaTalhoes != null) {
			return ResponseEntity.ok(atualizaTalhoes);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Talhoes> apagarTalhoes(@PathVariable Long idTalhoes) {
		boolean apagarTalhoes = talhoesService.apagarTalhoes(idTalhoes);
		if (apagarTalhoes) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build(); 
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
