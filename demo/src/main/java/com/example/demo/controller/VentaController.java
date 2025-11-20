package com.example.demo.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.VentaEntity;
import com.example.demo.service.VentaService;

@RestController
@RequestMapping("/demo")
public class VentaController {
	private static final Logger logger = LoggerFactory.getLogger(VentaController.class);
	@Autowired
	private VentaService ventaService;
	@GetMapping("/tes")
	public String saludo() {
		return "saludo";
	}
	
	@PostMapping("/registrar")
	public ResponseEntity<?> register(@RequestBody VentaEntity ve) {
		logger.info("Peticion registar Usuario");
		logger.info(ve.toString());
		VentaEntity venta = ventaService.crearVenta(ve);
		return ResponseEntity.status(HttpStatus.CREATED).body(venta);
	}

	@GetMapping
	public ResponseEntity<?> mostrarListaVenta() {
		List<VentaEntity> lisVenta = ventaService.listaVenta();
		return ResponseEntity.status(HttpStatus.OK).body(lisVenta);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> eliminarVenta(@PathVariable Long id) {
		Boolean isdeleteVenta  = ventaService.eliminar(id);
		if(isdeleteVenta == true) {
			 return ResponseEntity.status(HttpStatus.OK).body( isdeleteVenta );
		}
		else  {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body( "no se encuentar elimina");
		}
		
	}
}
