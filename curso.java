public class curso{
    private String nombreCurso;
    private materia[] materia=new materia[3];

    //constructor por defecto
    public curso() {
        this.nombreCurso = "Curso Genérico";
    }

    
    //constructor por parametros
    public curso(String nombreCurso, materia m1, materia m2, materia m3){
        this.nombreCurso=nombreCurso;
        this.materia[0]=m1;
        this.materia[1]=m2;
        this.materia[2]=m3;
    }


    //constructor de copia
    public curso(curso otroCurso) {
        this.nombreCurso = otroCurso.nombreCurso;
        this.materia = otroCurso.materia.clone();
    }
    //metodo que calcula creditos
    public int  calcularCreditos(){
        int sumaCreditos=0;
        for (materia m : materia) {
            sumaCreditos+=m.getCreditos();
        } return sumaCreditos;
    }
    //getters
    public String getMostrarNombre(){
        return nombreCurso;
    }

    public materia[] getMostrarMaterias(){
        return materia;
    }

    //metodo que calcula horas
    public void  calcularHoras(materia m1, materia m2, materia m3){
        System.out.println("horas totales: "+
         (m1.getHorasSemanales()+
        m2.getHorasSemanales()+
        m3.getHorasSemanales()));
    }

    
}