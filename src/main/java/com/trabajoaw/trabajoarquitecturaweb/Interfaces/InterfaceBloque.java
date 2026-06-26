package com.trabajoaw.trabajoarquitecturaweb.Interfaces;

import com.trabajoaw.trabajoarquitecturaweb.DTOS.CantidadBloquesPorIdCondominio;
import com.trabajoaw.trabajoarquitecturaweb.DTOS_Entities.BloqueDTO;

import java.util.List;

public interface InterfaceBloque {
    public List<BloqueDTO> GetTodosBloques();
    public BloqueDTO InsertarBloque(BloqueDTO bloque);
    public List<BloqueDTO> bloquesXCondominio(Long idCondominio);
    public Long cantidadBloquesPorIdCondominio(Long idCondominio);
}
