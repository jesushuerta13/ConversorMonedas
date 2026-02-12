import java.util.Scanner;

public class Principal{
    static void main(String[] args) {
        int opc=0;
        double tasa=0,total=0;
        Conversor convertidor;
        Scanner entrada=new Scanner(System.in);
        String local="", foranea="";
        String menu = """
                \n**************************
                *** Sea bienvenido al Conversor de Monedas ***
                1) Dolar(USD)->Peso argentino(ARS)
                2) peso argentino(ARS)->Dolar(USD)
                3) Dolar(USD)->Real brasileño(BRL)
                4) Real brasielño(BRL)->Dolar(USD)
                5) Dolar(USD) ->Peso Mexicano(MEX)
                6) Peso mexicano(MEX)-> Dolar(USD)
                7) Otra opción de conversión
                8) Salir
                **************************
                Seleccione una opcion:
                """;

        while(opc!=8){
            try {
                System.out.print(menu);
                opc=Integer.parseInt(entrada.next());
                switch(opc){
                    case 1:
                        tasa=ConsultaAPi.consultaCambio("USD","ARS");
                        convertidor=new Conversor("USD","ARS");
                        total=convertidor.convertir(tasa);
                        break;
                    case 2:
                        tasa=ConsultaAPi.consultaCambio("ARS","USD");
                        convertidor=new Conversor("ARS","USD");
                        total=convertidor.convertir(tasa);
                        break;
                    case 3:;
                        tasa=ConsultaAPi.consultaCambio("USD","BRL");
                        convertidor=new Conversor("USD","BRL");
                        total=convertidor.convertir(tasa);
                    case 4:
                        tasa=ConsultaAPi.consultaCambio("BRL","USD");
                        convertidor=new Conversor("BRL","USD");
                        total=convertidor.convertir(tasa);
                        break;
                    case  5:
                        tasa=ConsultaAPi.consultaCambio("USD","MXN");
                        convertidor=new Conversor("USD","MXN");
                        total=convertidor.convertir(tasa);
                        break;
                    case 6:
                        tasa=ConsultaAPi.consultaCambio("MXN","USD");
                        convertidor=new Conversor("MXN","USD");
                        total=convertidor.convertir(tasa);
                        break;
                    case 7:
                        System.out.println("Ingresa la moneda qui deseas compartir en formato ISO");
                        local=entrada.next();
                        System.out.println("Ingresa la moneda a la que deseas compartir en formato ISO");
                        foranea=entrada.next();
                        tasa=ConsultaAPi.consultaCambio(local,foranea);
                        convertidor=new Conversor("MEX","USD");
                        total=convertidor.convertir(tasa);
                        break;
                    case 8:
                        System.out.println("Gracias por usar el conversor"); break;
                    default:
                        System.out.println("Ingresa una opcion correcta");
                }
            }catch (NumberFormatException e){
                System.out.println("Ingresa un valor valido");
                opc=0;
            }
        }
        entrada.close();

    }
}