import java.util.Scanner;

public class Conversor {
    double valorConvertir;
    double valorConvertido;
    String monedalocal;
    String monedaForanea;
    public double getValorConvertir() {
        return valorConvertir;
    }

    public void setValorConvertir(double valorConvertir) {
        this.valorConvertir = valorConvertir;
    }

    public double getValorConvertido() {
        return valorConvertido;
    }

    public void setValorConvertido(double valorConvertido) {
        this.valorConvertido = valorConvertido;
    }

    public String getMonedaForanea() {
        return monedaForanea;
    }

    public void setMonedaForanea(String monedaForanea) {
        this.monedaForanea = monedaForanea;
    }

    public String getMonedalocal() {
        return monedalocal;
    }

    public void setMonedalocal(String monedalocal) {
        this.monedalocal = monedalocal;
    }



    public Conversor(String monedaLocal, String monedaForanea){
        this.monedalocal=monedaLocal;
        this.monedaForanea=monedaForanea;
        this.valorConvertido=0;
        this.valorConvertir=0;
    }
    public double convertir(double tasa){
        System.out.println("Ingresa el valor a convertir");
        Scanner s=new Scanner(System.in);
        setValorConvertir(s.nextDouble());
        setValorConvertido(getValorConvertir()*tasa);
        System.out.println("El valor de "+getValorConvertir()
        +" "+getMonedalocal()+" es "+getValorConvertido()+" "+getMonedaForanea());
        return getValorConvertido();
    }
}
