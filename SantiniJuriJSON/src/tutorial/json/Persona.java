package tutorial.json;


import java.util.Date;
import java.util.List;

public class Persona {
    private String nome;
    private String cognome;
    private Date dataNascita;
    private String codiceFiscale; //Esercizio 1
    
    private List<Telefono> telefoni;

    
    public Persona(String nome, String cognome, Date dataNascita, String codiceFiscale, List<Telefono> telefoni) {
        this.nome = nome;
        this.cognome = cognome;
        this.dataNascita = dataNascita;
        this.codiceFiscale = codiceFiscale;
        this.telefoni = telefoni;
    }

    @Override
    public String toString() {
        return "Persona{" +
                "nome='" + nome + '\'' +
                ", cognome='" + cognome + '\'' +
                ", dataNascita=" + dataNascita +
                ", telefoni=" + telefoni +
                '}';
    }
    
    public String toJson() {
        StringBuilder jsonBuilder = new StringBuilder();
        jsonBuilder.append("{");
        
        jsonBuilder.append("\"nome\":\"").append(nome).append("\",");
        
        jsonBuilder.append("\"cognome\":\"").append(cognome).append("\",");

        jsonBuilder.append("\"dataNascita\":").append(dataNascita.getTime()).append(",");
        
        jsonBuilder.append("\"codiceFiscale\":\"").append(codiceFiscale).append("\",");

        jsonBuilder.append("\"telefoni\":[");
        
        if (telefoni != null) {
            for (int i = 0; i < telefoni.size(); i++) {
                jsonBuilder.append(telefoni.get(i).toJson());
                if (i < telefoni.size() - 1) {
                    jsonBuilder.append(",");
                }
            }
        }
        jsonBuilder.append("]");
        
        jsonBuilder.append("}");
        return jsonBuilder.toString();
    }
}
