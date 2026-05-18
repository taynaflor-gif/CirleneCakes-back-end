package com.cakes.controller;

import com.cakes.controller.dto.SaborDto;
import com.cakes.domain.Sabor;
import com.cakes.service.SaborService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/sabores")
public class SaborController {

    @Autowired
    private SaborService saborService;

    @PostMapping
    public ResponseEntity<?> criarSabor(@RequestBody @Valid SaborDto saborDto) {
        return ResponseEntity.ok(saborService.criarSabor(saborDto));
    }

    @GetMapping
    public ResponseEntity<?> listarSabores() {
        return ResponseEntity.ok(saborService.listarSabores());
    }

    @PutMapping
    public ResponseEntity<?> atualizarSabor(@RequestBody @Valid SaborDto saborDto) {
        return ResponseEntity.ok(saborService.atualizarSabor(saborDto));
    }

    @DeleteMapping("{id}")
    public void deletarSabor(@PathVariable Long id) {
        saborService.deletarSabor(id);
    }

}