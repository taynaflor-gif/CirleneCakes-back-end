package com.cakes.domain;

import jakarta.persistence.*;

import java.io.Serializable;
import java.time.OffsetDateTime;

@Entity
@Table(name = "AUDIO")
public class Audio implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "id_audio")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAudio;

    @Column(name = "nome_audio")
    private String nomeAudio;

    @Column(name = "audio_url")
    private String audioUrl;

    @Column(name = "data_criacao")
    private OffsetDateTime dataCriacao;

    public Audio() {}

    public Long getIdAudio() { return idAudio; }
    public void setIdAudio(Long idAudio) { this.idAudio = idAudio; }

    public String getNomeAudio() { return nomeAudio; }
    public void setNomeAudio(String nomeAudio) { this.nomeAudio = nomeAudio; }

    public String getAudioUrl() { return audioUrl; }
    public void setAudioUrl(String audioUrl) { this.audioUrl = audioUrl; }

    public OffsetDateTime getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(OffsetDateTime dataCriacao) { this.dataCriacao = dataCriacao; }
}