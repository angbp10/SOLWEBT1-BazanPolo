package com.BazanPolo.service.implementaciones;

import com.BazanPolo.model.Producto;
import com.BazanPolo.repository.IGenericRepository;
import com.BazanPolo.repository.IProductoRepository;
import com.BazanPolo.service.IProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductoService extends GenericService<Producto, Integer> implements IProductoService {
    private final IProductoRepository repo;
    @Override
    protected IGenericRepository<Producto, Integer> getRepo() {
        return repo;
    }
}

