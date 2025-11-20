package com.example.demo.service;


import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.VentaEntity;
import com.example.demo.repository.VentaRepository;

@Service
public class VentaService {
	private static final Logger logger = LoggerFactory.getLogger(VentaService.class);

	@Autowired
	private VentaRepository ventaRepository;

	public VentaEntity crearVenta(VentaEntity venta) {
		logger.info("se crea venta");
		return ventaRepository.save(venta);
	}

	public List<VentaEntity> listaVenta() {
		logger.info("en lista venta");
		return ventaRepository.findAll();
	}

	public boolean eliminar(Long idVenta) {
		Optional<VentaEntity> buscarVentaid = ventaRepository.findById(idVenta);
		
		if (buscarVentaid.isPresent()) {
			ventaRepository.delete(buscarVentaid.get());
			return true;
		} else {
			logger.error("La venta no encontrasda");
			throw new RuntimeException("La venta no encontrasda" + idVenta + "no existe");
		}
	}
}
