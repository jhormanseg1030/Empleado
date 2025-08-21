package com.taller1.taller1.mapper;

import org.springframework.stereotype.Component;

import com.taller1.taller1.dto.EmpleadoDto;
import com.taller1.taller1.models.Empleado;

@Component
public class EmpleadoMapperImplement implements EmpleadoMapper {
    @Override
    public Empleado toEmpleado(EmpleadoDto empleadoDto){
        if (empleadoDto == null) {
            return null;
        }
        Empleado empleado = new Empleado();
        empleado.setId(empleadoDto.getId());
        empleado.setNom(empleadoDto.getNombr());
        empleado.setApe(empleadoDto.getApellid());
        empleado.setDir(empleadoDto.getDirecc());
        empleado.setTel(empleadoDto.getTelefo());
        return empleado;
    }
    @Override
    public EmpleadoDto toEmpleadoDto(Empleado empleado){
        if (empleado == null) {
            return null;
        }
        EmpleadoDto empleadoDto = new EmpleadoDto();
        empleadoDto.setId(empleado.getId());
        empleadoDto.setNombr(empleado.getNom());
        empleadoDto.setApellid(empleado.getApe());
        empleadoDto.setDirecc(empleado.getDir());
        empleadoDto.setTelefo(empleado.getTel());
        return empleadoDto;
    }
}
