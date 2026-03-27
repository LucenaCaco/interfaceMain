import java.util.Random;

interface Voador {
    void voar();
    void planar();
    void pousar();
}

class GalinhaVoadora implements Voador {
    public void voar() { System.out.println("Galinha batendo asas freneticamente"); }
    public void planar() { System.out.println("Galinha tentando não cair"); }
    public void pousar() { System.out.println("Galinha pousou no poleiro"); }
}

class Drone implements Voador {
    public void voar() { System.out.println("Drone ligando hélices"); }
    public void planar() { System.out.println("Drone em modo hover"); }
    public void pousar() { System.out.println("Drone realizando pouso automático"); }
}

class Morcego implements Voador {
    public void voar() { System.out.println("Morcego voando na escuridão"); }
    public void planar() { System.out.println("Morcego planando com suas membranas"); }
    public void pousar() { System.out.println("Morcego pousou de cabeça para baixo"); }
}
