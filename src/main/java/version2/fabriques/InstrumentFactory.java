package version2.fabriques;


import version2.instruments.*;

public class InstrumentFactory {

    public static Instrument createInstrument (String numeroDeSerie, double price, InstrumentSpec specs){
        if (specs instanceof MandolinSpec){
            Mandolin instrument = new Mandolin(numeroDeSerie,price,(MandolinSpec) specs);
            return instrument;
        }
        else if (specs instanceof GuitarSpec){
            Guitar instrument = new Guitar(numeroDeSerie,price,(GuitarSpec) specs);
            return instrument;
        }
        return null;
    }
}
