public class Mascota{
    protected String nombre;
    protected int edad;

    public Mascota(String nombre, int edad){
        this.nombre = nombre;
        this.edad = edad;
    }
    public void hacerSonido(){
        System.out.println("hace ruido");
    }
    public void mostrarInfo(){
        System.out.println("Mostrar Informacion");
    }
    public static void main(String[] args){
        Perro p1 = new Perro("Matias", 24, "PesoDeidad");
        Gato g1 = new Gato("Matias", 20,true);
        Perro p2 = new Perro("Marco", 19, "Husky");
        Gato g2 = new Gato("Rodrigo", 32, false);

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(g1);
        System.out.println(g2);
    }
}
