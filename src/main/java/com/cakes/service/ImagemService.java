package com.cakes.service;

import com.cakes.domain.Imagem;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface ImagemService {

    public String upload(MultipartFile file) throws IOException;

    public Imagem salvarImagem(Imagem imagem);

    public Imagem buscarImagem(Long id);


}
