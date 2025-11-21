package tutorial.json;


public class Telefono {
    private String gestore;
    private int numero;
    private boolean roaming;

    public Telefono(String gestore, int numero, boolean roaming) {
        this.gestore = gestore;
        this.numero = numero;
        this.roaming = roaming;
    }

    @Override
    public String toString() {
        return "Telefono{" +
                "gestore='" + gestore + '\'' +
                ", numero=" + numero +
                ", roaming=" + roaming +
                '}';
    }
    
    public String toJson() {
        
        StringBuilder jsonBuilder = new StringBuilder();

        jsonBuilder.append("{");        
        jsonBuilder.append("\"gestore\":\"").append(gestore).append("\",");        
        jsonBuilder.append("\"numero\":").append(numero).append(",");
        jsonBuilder.append("\"roaming\":").append(roaming);        
        jsonBuilder.append("}");
        
        return jsonBuilder.toString();
    }
}
