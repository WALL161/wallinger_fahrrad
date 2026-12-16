public class Fahrrad
{
    private String marke;
    private int gaenge;
    private boolean elektrisch;
    private boolean gefedert;
    private int preis;
    
    /*│ + Fahrrad(neuMarke, neuElektrisch, neuGefedert, neuGaenge, neuPreis)                                  │
│ + Fahrrad(neuMarke, neuElektrisch, neuGaenge)                                                         │
│ + Fahrrad(neuMarke, neuElektrisch)                                                                    │
│ + Fahrrad(neuMarke, neuGefedert, neuGaenge)                                                           │
│ + Fahrrad(neuMarke, neuGaenge, neuGefedert)                                                           │
│ + Fahrrad(neuMarke)                                                                                   │
│ + Fahrrad()      */

    public Fahrrad( String marke,
                    boolean elektrisch,
                    boolean gefedert,
                    int gaenge,
                    int preis)       
    {
        setMarke(marke);
        setElektrisch(elektrisch);
        setGefedert(gefedert);
        setGaenge(gaenge);
        setPreis(preis);
    }
    
    public Fahrrad( String marke,
                    boolean elektrisch,
                    int gaenge)       
    {
        setMarke(marke);
        setElektrisch(elektrisch);
        setGefedert(false);
        setGaenge(gaenge);
        setPreis(250);
    }
    
    public Fahrrad( String marke,
                    boolean elektrisch)       
    {
        setMarke(marke);
        setElektrisch(elektrisch);
        setGefedert(false);
        setGaenge(1);
        setPreis(250);
    }
    
    public Fahrrad( String marke,
                    int gaenge,
                    boolean gefedert)       
    {
        setMarke(marke);
        setElektrisch(false);
        setGefedert(gefedert);
        setGaenge(gaenge);
        setPreis(250);
    }
    
    public Fahrrad( String marke)       
    {
        setMarke(marke);
        setElektrisch(false);
        setGefedert(false);
        setGaenge(1);
        setPreis(250);
    }
    
    public Fahrrad()       
    {
        setMarke("UNKN");
        setElektrisch(false);
        setGefedert(false);
        setGaenge(1);
        setPreis(250);
    }
    
    public void setMarke(String marke)
    {
        this.marke = marke;
    }
    
    public void setGaenge(int gaenge)
    {
        this.gaenge = gaenge;
    }
    
    public void setElektrisch(boolean elektrisch)
    {
        this.elektrisch = elektrisch;
    }
    
    public void setGefedert(boolean gefedert)
    {
        this.gefedert = gefedert;
    }
    
    public void setPreis(int preis)
    {
        this.preis = preis;
    }
    
    public String getMarke()
    {
        return marke;
    }
    
    public int getGaenge()
    {
        return gaenge;
    }
    
    public boolean getElektrisch()
    {
        return elektrisch;
    }
    
    public boolean getGefedert()
    {
        return gefedert;
    }
    
    public int getPreis()
    {
        return preis;
    }
    
    public String toString()
    {
        if(elektrisch == true)
        {
            return " Fahrrad: " + marke + " - " + gaenge + " Gaenge - elektrisch";
        }
        else
        {
            return " Fahrrad: " + marke + " - " + gaenge + " Gaenge - ohne Motor";
        }
    }
    
    public void printFahrrad()
    {
        System.out.println(toString());
    }
}