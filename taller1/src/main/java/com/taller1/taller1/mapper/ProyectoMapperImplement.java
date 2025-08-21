package com.taller1.taller1.mapper;

import org.springframework.stereotype.Component;

import com.taller1.taller1.dto.ProyectoDto;
import com.taller1.taller1.models.Proyecto;

@Component
public class ProyectoMapperImplement implements ProyectoMapper {
    @Override
    public Proyecto toProyecto (ProyectoDto proyectoDto){
        if(proyectoDto == null){
            return null;
        }
        Proyecto proyecto = new Proyecto();
        proyecto.setId(proyectoDto.getId());
        proyecto.setNombre(proyectoDto.getNomb());
        proyecto.setPresupuesto(proyectoDto.getPresu());
        proyecto.setFechainicio(proyectoDto.getFecini());
        proyecto.setFechacierre(proyectoDto.getFecirre());
        return proyecto;
    }
    @Override
    public ProyectoDto
}