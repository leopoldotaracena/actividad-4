




public class main{
    public static void main(String[] args) {
        //creamos 3 materias
        materia m1= new materia("matematicas", 1234, 4, 5);
        m1.mostarInfo();
        materia m2= new materia("español", 2345, 5, 5);
        m2.mostarInfo();
        materia m3= new materia("ingles", 3456, 4, 4);
        m3.mostarInfo();

        //creamos un profesor sin materia
        profesor profesor1= new profesor("juan", 230, 250.00);
        System.out.println(profesor1.getInfoSueldo());
        //creamos el curso y calculamos horas
        curso curso1 = new curso("primer semestre", m1, m2, m3);
        curso1.calcularHoras(m1, m2, m3);
        

        //asignamos la materia al profesor
        profesor1.asignarMateria(m3);
        System.out.println(profesor1.getInfoSueldo());

        //creamos alumno sin un curso
        alumno alumno1= new alumno("julian", "ASDE2", 19);
        alumno1.InfoAlumno();

        //inscribimos al alumno a un curso
        alumno1.inscribirCurso(curso1);
        alumno1.InfoAlumno();

        
        
    }
}