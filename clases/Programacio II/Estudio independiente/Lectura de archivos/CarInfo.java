
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class CarInfo{
    private String brand;
    private String id;
    private int model;
    private LocalDate lastVisit;
    public CarInfo(String brand, String id, int model, LocalDate lastVisit){
        this.brand=brand;
        this.id=id;
        this.model=model;
        this.lastVisit=lastVisit;
    }

    public String getBrand(){
        return brand;
    }
    public String getId(){
        return id;
    }
    public int getModel(){
        return model;
    }
    public LocalDate getLastVisit(){
        return lastVisit;
    }

    public boolean validId() {
    char[] letras = "ABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
    char[] num = "0123456789".toCharArray();
    char[] arreglosChar = id.toCharArray();
    int contador = 0;
    int contador2 = 0;
    
    // Cuenta TODAS las letras en el String
    for (int i = 0; i < id.length(); i++) {
        for (int j = 0; j < letras.length; j++) {
            if (arreglosChar[i] == letras[j]) contador++;
        }
    }
    
    // Cuenta números SOLO en las últimas 3 posiciones
    for (int i = 4; i < id.length(); i++) {
        for (int j = 0; j < num.length; j++) {
            if (arreglosChar[i] == num[j]) contador2++;
        }
    }
    
    return contador == 3 && contador2 == 3 && id.contains("-") && arreglosChar.length == 7;
}

public long DaysFromLastVisit(){
    return ChronoUnit.DAYS.between(lastVisit,LocalDate.now());
}

public String toString() {
        return "CarInfo{" +
               "brand='" + brand + '\'' +
               ", id='" + id + '\'' +
               ", model=" + model +
               ", lastVisit=" + lastVisit +
               '}';
    }


}