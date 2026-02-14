public class materia{
    private String nombreMateria;
    private int clave;
    private int creditos;
    private int horasSemanales;

    //constuctor con parametros
    public materia(String nombreMateria, int clave, int creditos, int horasSemanales){
        this.clave=clave;
        this.creditos=creditos;
        this.horasSemanales=horasSemanales;
        this.nombreMateria=nombreMateria;
    }
    //constructor por defecto
    public materia() {
        this.nombreMateria = "Sin nombre";
        this.clave = 0;
        this.creditos = 0;
        this.horasSemanales = 0;
    }
    //constructor de copia
    public materia(materia otraMateria) {
        this.nombreMateria = otraMateria.nombreMateria;
        this.clave = otraMateria.clave;
        this.creditos = otraMateria.creditos;
        this.horasSemanales = otraMateria.horasSemanales;
    }
    //setters
    public void setNombreMateria(String nombre) { this.nombreMateria = nombre; }
    public void setClave(int clave) { this.clave = clave; }
    public void setCreditos(int creditos) { this.creditos = creditos; }
    public void setHorasSemanales(int horas) { this.horasSemanales = horas; }
   
    //getters
    public int getCreditos(){
        return creditos;
    }

    public String getNombrreMateria(){
        return nombreMateria;
    }

    public int getHorasSemanales(){
        return horasSemanales;
    }

    //metodo que muestra info
    public void mostarInfo(){
        System.out.println("materia: "+ nombreMateria + " clave: " + clave);
        System.out.println("numero de creditos: "+ creditos);
        System.out.println("horas necesarias: "+ horasSemanales);
    }
}