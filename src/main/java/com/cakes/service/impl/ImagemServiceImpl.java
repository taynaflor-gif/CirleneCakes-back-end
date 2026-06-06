package com.cakes.service.impl;

import com.cakes.domain.Imagem;
import com.cakes.repository.ImagemRepository;
import com.cakes.service.ImagemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.reactive.function.client.WebClient;


import java.io.IOException;
import java.util.UUID;

@Service
public class ImagemServiceImpl implements ImagemService {

    @Autowired
    private ImagemRepository imagemRepository;

    @Value("${supabase.url}")
    private String supabaseUrl;

    @Value("${supabase.key}")
    private String supabaseKey;

    private final WebClient webClient;

    public ImagemServiceImpl(WebClient.Builder builder) {
        this.webClient = builder.build();
    }

    public String upload(MultipartFile file) throws IOException {

        String bucket = "produtos";

        String fileName = UUID.randomUUID() + "-" + file.getOriginalFilename();

        String url = supabaseUrl + "/storage/v1/object/" + bucket + "/" + fileName;

        webClient.put().uri(url).header("Authorization", "Bearer " + supabaseKey).header("apikey", supabaseKey).contentType(MediaType.parseMediaType(file.getContentType())).bodyValue(file.getBytes()).retrieve().bodyToMono(String.class).block();

        return supabaseUrl + "/storage/v1/object/public/" + bucket;
    }

    public Imagem salvarImagem(Imagem imagem) {
        return imagemRepository.save(imagem);
    }

    public Imagem buscarImagem(Long id) {
        return imagemRepository.findById(id).orElse(null);
    }

}
