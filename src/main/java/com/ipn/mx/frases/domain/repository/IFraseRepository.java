package com.ipn.mx.frases.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ipn.mx.frases.domain.entities.Frase;

public interface IFraseRepository extends JpaRepository<Frase, Integer>{

}
