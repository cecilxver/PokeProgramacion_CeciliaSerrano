public abstract class Pokemon {
    private int nPokedex;
    private tipoPokemon tipo;
    private String nombre;
    private int nivel;
    private int vida;
    private int defensa;
    private int ataque;

    public Pokemon() {
    }

    public Pokemon(int nPokedex, tipoPokemon tipo, String nombre, int nivel, int vida, int ataque, int defensa) {
        this.nPokedex = nPokedex;
        this.tipo = tipo;
        this.nombre = nombre;
        this.nivel = nivel;
        this.vida = vida;
        this.ataque = ataque;
        this.defensa = defensa;
    }

    public tipoPokemon getTipo() {
        return tipo;
    }

    public void setTipo(tipoPokemon tipo) {
        this.tipo = tipo;
    }

    public int getnPokedex() {
        return nPokedex;
    }

    public void setnPokedex(int nPokedex) {
        this.nPokedex = nPokedex;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public int getDefensa() {
        return defensa;
    }

    public void setDefensa(int defensa) {
        this.defensa = defensa;
    }

    public int getAtaque() {
        return ataque;
    }

    public void setAtaque(int ataque) {
        this.ataque = ataque;
    }
   public abstract void  atacar();
    public int recibirDanyo(int cantidad){
        int dañoRestante= cantidad - defensa;
        int vidaRestante= vida - dañoRestante;
        if (vidaRestante<0){
            vida=0;
            System.out.println("¡"+nombre+" se ha debilitado!");
        }
        vida=vidaRestante;
return vidaRestante;
    }
    public boolean estaVivo(){
        if (vida<0){
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Pokemon{" +
                "nPokedex=" + nPokedex +
                ", tipo=" + tipo +
                ", nombre='" + nombre + '\'' +
                ", nivel=" + nivel +
                ", vida=" + vida +
                ", defensa=" + defensa +
                ", ataque=" + ataque +
                '}';
    }
}
