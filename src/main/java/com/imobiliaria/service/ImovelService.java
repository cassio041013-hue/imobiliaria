package com.imobiliaria.service;

import com.imobiliaria.model.Imovel;
import com.imobiliaria.repository.ImovelRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ImovelService {

    private final ImovelRepository repository;

    public ImovelService(ImovelRepository repository) {
        this.repository = repository;
    }

    public List<Imovel> listar() {
        return repository.findAll();
    }

    public Imovel salvar(Imovel imovel) {
        return repository.save(imovel);
    }

    public Imovel buscar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Imóvel não encontrado"));
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}