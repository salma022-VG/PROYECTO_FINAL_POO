
package registrodevehiculos;


public class Dato {
    private String modelo;
    private String marca;
    private String pais;
    private String tipoVehiculo;
    private int anoFabricacion;
    private String estado;// nuevo o usado

    public Dato(String modelo, String marca, String pais, String tipoVehiculo, int anoFabricacion, String estado) {
        this.modelo = modelo;
        this.marca = marca;
        this.pais = pais;
        this.tipoVehiculo = tipoVehiculo;
        this.anoFabricacion = anoFabricacion;
        this.estado = estado;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getTipoVehiculo() {
        return tipoVehiculo;
    }

    public void setTipoVehiculo(String tipoVehiculo) {
        this.tipoVehiculo = tipoVehiculo;
    }

    public int getAnoFabricacion() {
        return anoFabricacion;
    }

    public void setAnoFabricacion(int anoFabricacion) {
        this.anoFabricacion = anoFabricacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    

    
 }
    
