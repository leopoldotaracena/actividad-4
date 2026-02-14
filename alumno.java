public class alumno{
    private String nombreAlumno;
    private int edad;
    private String matricula;
    private curso cursoInscrito;

    public alumno(String nombreAlumno, String matricula, int edad){
        this.nombreAlumno=nombreAlumno;
        this.edad=edad;
        this.matricula=matricula;
        this.cursoInscrito=null;
    }

    public void inscribirCurso(curso curso){
        this.cursoInscrito=(curso);
    }

    public void InfoAlumno(){
        System.out.println("Matricula: "+ matricula);
        System.out.println("nombre: " +nombreAlumno);
        System.out.println("edad: " + edad);
        if (cursoInscrito!=null) {
            System.out.println("curso inscrito: "+ cursoInscrito.getMostrarNombre());
            System.out.println("creditos totales: " + cursoInscrito.calcularCreditos());    
        }   else {
            System.out.println("estado: sin curso");}
        
    }
}