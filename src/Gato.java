public class Gato extends Mascota {
    private boolean esDeInterior = false;
    public Gato(String nombre, int edad, boolean esDeInterior){
        super(nombre, edad);
        this.esDeInterior = esDeInterior;
    }
    public void hacerSonido(){
        super.hacerSonido();
        System.out.println("Meow");
    }
    public void mostrarInfo(){
        super.mostrarInfo();
        System.out.println("Victor" + "Perro Negro hijo de mil putas");
    }

    @Override
    public String toString() {
        return "nombre: " + nombre + " edad: " + edad + " es de interior: " + esDeInterior;
    }
}
