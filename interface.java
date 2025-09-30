class Main {
    public static void main(String[] args) {
        System.out.println("Vertebrados");
        
        Perro perro = new Perro();
        Humano humano = new Humano();
        Canario canario = new Canario();
        PezPlata pezPlata = new PezPlata();
        Lagarto lagarto = new Lagarto();
        Rana rana = new Rana();
    
        System.out.println("\nPerro");
        perro.respirarAire();
        perro.caminar();
        
        System.out.println("\nHumano");
        humano.respirarAire();
        humano.caminar();
        humano.hablar();
        
        System.out.println("\nCanario");
        canario.respirarAire();
        canario.volar();
        
        System.out.println("\nPez Plata");
        pezPlata.respirarAgua();
        pezPlata.nadar();
        
        System.out.println("\nLagarto");
        lagarto.respirarAire();
        lagarto.caminar();
        lagarto.nadar();
        
        System.out.println("\nRana");
        rana.respirarAire();
        rana.respirarAgua();
        rana.caminar();
        rana.nadar();
    }
}

interface RespiraAire {
    void respirarAire();
}

interface RespiraAgua {
    void respirarAgua();
}

interface PuedeVolar {
    void volar();
}

interface PuedeNadar {
    void nadar();
}

interface PuedeCaminar {
    void caminar();
}

interface PuedeHablar {
    void hablar();
}

abstract class AnimalVertebrado {
    protected String nombre;
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}

class Mamifero extends AnimalVertebrado implements RespiraAire, PuedeCaminar {
    public Mamifero() {
        this.nombre = "Mamífero";
    }
    
    public void respirarAire() {
        System.out.println("Respira aire");
    }
    
    public void caminar() {
        System.out.println("puede Caminr");
    }
}

class Ave extends AnimalVertebrado implements RespiraAire, PuedeVolar {
    public Ave() {
        this.nombre = "Ave";
    }
    
    public void respirarAire() {
        System.out.println("puede Respira aire");
    }
    
    public void volar() {
        System.out.println("puede volar");
    }
}

class Pez extends AnimalVertebrado implements RespiraAgua, PuedeNadar {
    public Pez() {
        this.nombre = "Pez";
    }
    
    public void respirarAgua() {
        System.out.println("puede Respira bajo el agua");
    }
    
    public void nadar() {
        System.out.println("puede nadar");
    }
}

class Reptil extends AnimalVertebrado implements RespiraAire, PuedeCaminar, PuedeNadar {
    public Reptil() {
        this.nombre = "Reptil";
    }
    
    public void respirarAire() {
        System.out.println("puede respirar");
    }
    
    public void caminar() {
        System.out.println("puede caminar");
    }
    
    public void nadar() {
        System.out.println("puede nadar");
    }
}

class Anfibio extends AnimalVertebrado implements RespiraAire, RespiraAgua, PuedeCaminar, PuedeNadar {
    public Anfibio() {
        this.nombre = "Anfibio";
    }
    
    public void respirarAire() {
        System.out.println("puede respirar aire");
    }
    
    public void respirarAgua() {
        System.out.println("puede respirar bajo el agua");
    }
    
    public void caminar() {
        System.out.println("puede caminar");
    }
    
    public void nadar() {
        System.out.println("puede nadar");
    }
}

// Clases específicas de animales
class Perro extends Mamifero {
    public Perro() {
        this.nombre = "Perro";
    }
}

class Humano extends Mamifero implements PuedeHablar {
    public Humano() {
        this.nombre = "Humano";
    }
    
    public void hablar() {
        System.out.println("hello word");
    }
}

class Canario extends Ave {
    public Canario() {
        this.nombre = "Canario";
    }
}

class PezPlata extends Pez {
    public PezPlata() {
        this.nombre = "Pez Plata";
    }
}

class Lagarto extends Reptil {
    public Lagarto() {
        this.nombre = "Lagarto";
    }
}

class Rana extends Anfibio {
    public Rana() {
        this.nombre = "Rana";
    }
}