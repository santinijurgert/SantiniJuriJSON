package tutorial.json;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.*;
import java.nio.file.*;

public class Main {
    public static void main(String[] args) {
        
        Gson gson = new GsonBuilder()
                .setPrettyPrinting()
                .create();
        
        Telefono t01 = new Telefono("Vodafone", 123456789, false);
        Telefono t02 = new Telefono("TIM", 987654321, true);
        List<Telefono> tt0 = Arrays.asList(t01, t02);

        Persona p0 = new Persona("Mario", "Rossi", new Date(), "AGDFRU67A51A392P", tt0);
        
        /*
        
        // Serializzazione: da oggetto Java a JSON
        String json1 = gson.toJson(p0);
        System.out.println("JSON serializzato:");
        System.out.println(json1);

        // Deserializzazione: da JSON a oggetto Java
        Persona pf = gson.fromJson(json1, Persona.class);
        System.out.println("\nOggetto deserializzato:");
        System.out.println(pf);
        
        */
        
        
        //------------------------------------------------------
        System.out.println("\n{} ----------- {}");
        System.out.println("{} ESERCIZIO 2 {}");
        System.out.println("{} ----------- {}\n");
        //------------------------------------------------------
        
        
        Telefono t11 = new Telefono("CoopVoce", 754298764, true);
        Telefono t12 = new Telefono("Wind", 987774321, true);
        List<Telefono> tt1 = Arrays.asList(t11, t12);
        
        Persona p1 = new Persona("Bart", "Fonsi", new Date(), "FNSBRT07C08G478J", tt1);
        
        Telefono t21 = new Telefono("TIM", 755598764, false);
        Telefono t22 = new Telefono("Wind", 487744221, true);
        List<Telefono> tt2 = Arrays.asList(t21, t22);
        
        Persona p2 = new Persona("Diopiro", "Spurghi", new Date(), "DPRSRG00S14B682K", tt2);
        
        List<Persona> pp = Arrays.asList(p0, p1, p2);
        
        // Serializzazione: da oggetto Java a JSON
        String json2 = gson.toJson(pp);
        System.out.println("JSON serializzato:");
        System.out.println(json2);
        
        // Deserializzazione: da JSON a oggetto Java usando TypeToken
        Type listPersonaType = new TypeToken<List<Persona>>(){}.getType();
        List<Persona> pp2 = gson.fromJson(json2, listPersonaType);
        
        System.out.println("\nOggetto Serializzato con TypeToken:\n");
        
        for (Persona p : pp2)
        {
            System.out.println(p.toString());
        }
        
        
        //------------------------------------------------------
        System.out.println("\n{} ----------- {}");
        System.out.println("{} ESERCIZIO 3 {}");
        System.out.println("{} ----------- {}\n");
        //------------------------------------------------------
        
        
        String nFile = "tonfa.txt";
        
        try {
           
            Files.write(Paths.get(nFile), json2.getBytes());
            
            System.out.println("JSON scritto in: " + nFile);
        } catch (IOException e) {}
        
        
        //------------------------------------------------------
        System.out.println("\n{} ----------- {}");
        System.out.println("{} ESERCIZIO 4 {}");
        System.out.println("{} ----------- {}\n");
        //------------------------------------------------------
        
        
        
        Gson gsonDate = new GsonBuilder().setDateFormat("yyyy-MM-dd").setPrettyPrinting().create();
        System.out.println("JSON Con layout di data diverso");
        String json3 = gsonDate.toJson(p1);
        System.out.println(json3);
        
        
        //------------------------------------------------------
        System.out.println("\n{} ----------- {}");
        System.out.println("{} ESERCIZIO 5 {}");
        System.out.println("{} ----------- {}\n");
        //------------------------------------------------------
        
        
        Telefono t31 = new Telefono("CoopVoce", 756698714, true);
        Telefono t32 = new Telefono(null, 960000321, true);
        Telefono t33 = new Telefono(null, 128070398, false);
        
        List<Telefono> tt3 = Arrays.asList(t31, t32, t33);
        
        Persona p3 = new Persona("Pir", "Ellie", new Date(), "LLEPRI05L48F257Q", tt3);
        
        System.out.println("JSON Con valori di telefono null");
        String json4 = gson.toJson(p3);
        System.out.println(json4);
        
        System.out.println("\nIl campo provider non esiste dove e' null");
        
        System.out.println("\nOggetto persona deserializzato:");
        
        Persona pF3 = gson.fromJson(json4, Persona.class);
        
        System.out.println(pF3.toString());
        
        
        //------------------------------------------------------
        System.out.println("\n{} --------------- {}");
        System.out.println("{} ESERCIZIO EXTRA {}");
        System.out.println("{} --------------- {}\n");
        //------------------------------------------------------
        
        System.out.println(new Persona("temp", "temp", new Date(), "00000000000000", null).toJson());
    }
}
