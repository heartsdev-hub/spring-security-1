package com.spring_security.spring_security_1.service;

import com.spring_security.spring_security_1.dto.ApiResult;
import com.spring_security.spring_security_1.dto.TipoDescuento;
import com.spring_security.spring_security_1.dto.compra.request.CompraCreateRequest;
import com.spring_security.spring_security_1.dto.compra.response.CompraResponse;
import com.spring_security.spring_security_1.dto.detalleCompra.request.DetalleCompraCreateRequest;
import com.spring_security.spring_security_1.entity.*;
import com.spring_security.spring_security_1.exception.BadRequestException;
import com.spring_security.spring_security_1.exception.ResourceNotFoundException;
import com.spring_security.spring_security_1.mapper.CompraMapper;
import com.spring_security.spring_security_1.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;


@Service
public class CompraService {
    private final CompraRepository compraRepository;
    private final DetalleCompraRepository detalleCompraRepository;
    private final ProveedorRepository proveedorRepository;
    private final ProductoRepository productoRepository;
    private final ClienteRepository clienteRepository;
    private final UsuarioRepository usuarioRepository;
    private final CompraMapper compraMapper;

    public CompraService(CompraRepository compraRepository, DetalleCompraRepository detalleCompraRepository, ProveedorRepository proveedorRepository, ProductoRepository productoRepository, ClienteRepository clienteRepository, UsuarioRepository usuarioRepository, CompraMapper compraMapper) {
        this.compraRepository = compraRepository;
        this.detalleCompraRepository = detalleCompraRepository;
        this.proveedorRepository = proveedorRepository;
        this.productoRepository = productoRepository;
        this.clienteRepository = clienteRepository;
        this.usuarioRepository = usuarioRepository;
        this.compraMapper = compraMapper;
    }
    public ApiResult<List<CompraResponse>> allCompra(){
        List<Compra> allCompras = compraRepository.findAll();
        return new ApiResult<>(
                true,"Lista de compras",
                allCompras.stream().map(
                        compraMapper::toCompraResponse
                ).toList()
        );
    }
    public ApiResult<CompraResponse> findById(String id){
        UUID uuid;
        try{
            uuid = UUID.fromString(id);
        }catch (IllegalArgumentException exception){
            throw new BadRequestException("El UUID es invalido");
        }
        Compra compra = compraRepository.findById(uuid).orElseThrow(
                ()-> new ResourceNotFoundException("No sé encontró la compra")
        );
    }
    @Transactional
    public ApiResult<CompraResponse> createCompra(CompraCreateRequest compraCreateRequest){
        double subTotalCompra = 0.0;
        Compra compra = new Compra();
        UUID uuidProveedor = parseUUID(compraCreateRequest.getProveedor(), "Proveedor");
        UUID uuidCliente = parseUUID(compraCreateRequest.getCliente(), "Cliente");

        Proveedor proveedor = proveedorRepository.findById(uuidProveedor).orElseThrow(
                ()->new ResourceNotFoundException("No se encontró el proveedor")
        );
        Cliente cliente = clienteRepository.findById(uuidCliente).orElseThrow(
                ()-> new ResourceNotFoundException("No se econtroó el cliente")
        );
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        Usuario usuario = usuarioRepository.findByEmail(email).orElseThrow(
                ()->new ResourceNotFoundException("Usuario no se ha encontrado")
        );
        //compra
        compra.setProveedor(proveedor);
        compra.setUsuario(usuario);
        compra.setCliente(cliente);
        compra.setFecha(LocalDate.now());
        compra.setTipoDescuento(compraCreateRequest.getTipoDescuento());
        compra.setDescuentoa(compraCreateRequest.getDescuento());

        Compra savedcompra = compraRepository.save(compra);
        Set<DetalleCompra> detalleComprasList = new HashSet<>();

        for(DetalleCompraCreateRequest detalleCompraCreateRequest : compraCreateRequest.getDetalleCompra()){
            double total = 0.0;
            DetalleCompra detalleCompra = new DetalleCompra();
            detalleCompra.setCompra(savedcompra);
            UUID uuidProducto = parseUUID(detalleCompraCreateRequest.getProducto(),"Producto");
            Producto producto = productoRepository.findById(uuidProducto).orElseThrow(
                    () -> new ResourceNotFoundException("No se encontró el producto")
            );
            detalleCompra.setPrecioCompra(producto.getPrecio());
            detalleCompra.setCantidad(detalleCompraCreateRequest.getCantidad());
            double subTotal = detalleCompraCreateRequest.getCantidad() * producto.getPrecio();
            detalleCompra.setSubTotal(subTotal);
            //si existe el tipo de descuento
            if(detalleCompraCreateRequest.getTipoDescuento() != null && detalleCompraCreateRequest.getCantidad() != 0.0){
                boolean existeDescuento = Arrays.stream(TipoDescuento.values()).anyMatch(
                        d -> d == detalleCompraCreateRequest.getTipoDescuento()
                );
                if(!existeDescuento)
                    throw new BadRequestException("No existe el tipo de descuento");
                if(detalleCompraCreateRequest.getTipoDescuento() == TipoDescuento.PORCENTAJE){
                    detalleCompra.setTipoDescuento(detalleCompraCreateRequest.getTipoDescuento());
                    detalleCompra.setDescuento(detalleCompraCreateRequest.getDescuento());
                    detalleCompra.setTotal(subTotal - (subTotal * detalleCompraCreateRequest.getDescuento() /100));

                }else{
                    detalleCompra.setTipoDescuento(detalleCompraCreateRequest.getTipoDescuento());
                    detalleCompra.setDescuento(detalleCompraCreateRequest.getDescuento());
                    detalleCompra.setTotal(subTotal - detalleCompraCreateRequest.getCantidad());
                }
            }else{
                detalleCompra.setTotal(subTotal);
            }
            producto.setStock(producto.getStock()+detalleCompraCreateRequest.getCantidad());
            productoRepository.save(producto);
            detalleCompra.setProducto(producto);
            productoRepository.save(producto);
            detalleCompraRepository.save(detalleCompra);
            detalleComprasList.add(detalleCompra);
            subTotalCompra = subTotalCompra + subTotal;
        }
        savedcompra.setSubTotal(subTotalCompra);
        if(compraCreateRequest.getTipoDescuento() != null && compraCreateRequest.getDescuento() != 0.0){
            boolean existeDescuento = Arrays.stream(TipoDescuento.values()).anyMatch(
                    d -> d == compraCreateRequest.getTipoDescuento()
            );
            if(!existeDescuento)
                throw new BadRequestException("No existe el tipo de descuento");
            if(compraCreateRequest.getTipoDescuento() == TipoDescuento.PORCENTAJE){
                savedcompra.setTotal(subTotalCompra - (subTotalCompra * compraCreateRequest.getDescuento() / 100));
            }else{
                savedcompra.setTotal(subTotalCompra - compraCreateRequest.getDescuento());
            }
        }else{
            savedcompra.setTotal(subTotalCompra);
        }
        savedcompra.setDetalles(detalleComprasList);
        compraRepository.save(savedcompra);
        return new ApiResult<>(
                true,
                "La compra se realizó correctamente",
                        compraMapper.toCompraResponse(savedcompra)
        );
    }
    private UUID parseUUID(String id, String campo){
        UUID uuid;
        try{
            uuid = UUID.fromString(id);
        }catch (IllegalArgumentException exception){
            throw new BadRequestException("El UUID de " + campo + " es invalido");
        }
        return uuid;
    }
}
