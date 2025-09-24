package com.BazanPolo.service.implementaciones;

import com.BazanPolo.model.Proveedor;
import com.BazanPolo.repository.IGenericRepository;
import com.BazanPolo.repository.IProveedorRepository;
import com.BazanPolo.service.IProveedorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProveedorService  extends GenericService<Proveedor, Integer> implements IProveedorService {
    private final IProveedorRepository repo;
    @Override
    protected IGenericRepository<Proveedor, Integer> getRepo() {
        return repo;
    }
}
