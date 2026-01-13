package util;

import persona.*;
import exceptions.*;

import java.util.ArrayList;
import java.util.List;

public class Util {
    private List<Alumno> alumno;
    private List<Profesor> profe;

    //NO tiene constructor por parametros, es por defecto (inicializa las listas)
    public Util (){
        alumno = new ArrayList<>();
        profe = new ArrayList<>();
    }

    public Persona buscarPersonaCedula(String cedula) {
        for (Alumno a : alumno){
            if(a.getCedula().equals(cedula)){
                return a;
            }
        }
        for (Profesor p : profe){
            if(p.getCedula().equals(cedula)){
                return p;
            }
        }
        return null;
    }

    //Requerimientos aca - Metodos para guardar datos
    public void agregarAluPreg(String cedula, String nombre, String universidad, String carrera){
        Persona a = buscarPersonaCedula(cedula);
        if (a == null){
            alumno.add(new AlumnoPregrado(cedula, nombre, universidad, carrera));
        } else {
            throw new PersonaYaExisteException("Ya existe una persona con cédula: " + cedula);
        }
    }

    public void agregarAluMag(String cedula, String nombre, String universidad, String tesis){
        Persona a = buscarPersonaCedula(cedula);
        if (a == null){
            alumno.add(new AlumnoMagister(cedula, nombre, universidad, tesis));
        } else {
            throw new PersonaYaExisteException("Ya existe una persona con cédula: " + cedula);
        }
    }

    public void agregarProfeHrs(String cedula, String nombre, String especialidad, int horas){
        Persona p = buscarPersonaCedula(cedula);
        if (p == null){
            if (horas <= 0){
                throw new DatoInvalidoException("Horas invalidas: " + horas);
            } else {
                profe.add(new ProfesorHora(cedula, nombre, especialidad, horas));
            }
        } else {
            throw new PersonaYaExisteException("Ya existe una persona con cédula: " + cedula);
        }
    }

    public String listarAluPreg(){
        StringBuilder sb = new StringBuilder();
        for (Alumno a: alumno){
            if (a instanceof AlumnoPregrado){
                AlumnoPregrado ap = (AlumnoPregrado) a;
                sb.append(ap);
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    public String listarAluMag(){
        StringBuilder sb = new StringBuilder();
        for (Alumno a: alumno){
            if (a instanceof AlumnoMagister){
                AlumnoMagister am = (AlumnoMagister) a;
                sb.append(am);
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    public String listarProfes(){
        StringBuilder sb = new StringBuilder();
        for (Profesor p: profe){
            if(p instanceof ProfesorHora){
                ProfesorHora pr = (ProfesorHora) p;
                sb.append(pr);
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    public String sueldoProfes(){
        StringBuilder sb = new StringBuilder();
        for (Profesor p: profe){
            if(p instanceof ProfesorHora){
                ProfesorHora pr = (ProfesorHora) p;
                sb.append(pr.getCedula());
                sb.append("\n");
                sb.append(pr.getHoras());
                sb.append("\n");
                sb.append(pr.calculoSueldo());
                sb.append("\n");
            }
        }
        return sb.toString();
    }
}
