public class profesor{
    private String nombre;
    private materia materiaAsignada;
    private int nomina;
    private double sueldoHoras;
    //constructor por defecto
    public profesor() {
        this.nombre = "Nuevo Profesor";
        this.nomina = 0;
        this.sueldoHoras = 0.0;
    }
    
    //constructor con parametros
    public profesor(String nombre,  int nomina, double sueldoHoras){
        this.nombre=nombre;
        this.materiaAsignada=null;
        this.nomina=nomina;
        this.sueldoHoras=sueldoHoras;
    }
    
    //constructor de copia
    public profesor(profesor otroProfe) {
        this.nombre = otroProfe.nombre;
        this.nomina = otroProfe.nomina;
        this.sueldoHoras = otroProfe.sueldoHoras;
        this.materiaAsignada = otroProfe.materiaAsignada;
    }


    //  Info basica
    public void infoProfe(){
        System.out.println("nombre del profesor: " + nombre);
    }
    //metodo para asignar materia
    public void asignarMateria(materia nuevaMateria){
        this.materiaAsignada=nuevaMateria;
    }
    
    //calcula el sueldo si no tiene materie devuelve 0 y si si retorna la respuesta
    public double calcularSueldo(){
        if (materiaAsignada==null) {
            System.out.println("no hay materia asignada a este profesor");  
            return 0.0;
        }   int horas= materiaAsignada.getHorasSemanales();
            return horas*sueldoHoras;
    }
    
    public String getNombre() { return nombre; }

    //metodo que muestra info del sueldo del profe
    public String getInfoSueldo() {
        return "Sueldo Semanal de " + nombre + ": $" + calcularSueldo();
    }




    
}