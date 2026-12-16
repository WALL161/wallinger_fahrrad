public class Fahrrad
{
    private String marke;
    private int gaenge;
    private boolean elektrisch;
    
    public Fahrrad(String marke, int gaenge, boolean elektrisch)
    {
        setMarke(marke);
        setGaenge(gaenge);
        setElektrisch(elektrisch);
    }
    
    public Fahrrad(String marke, int gaenge)
    {
        setMarke(marke);
        setGaenge(gaenge);
        setElektrisch(false);
    }
    
    public Fahrrad(String marke, boolean elektrisch)
    {
        setMarke(marke);
        setGaenge(0);
        setElektrisch(elektrisch);
    }
    
    public Fahrrad(int gaenge, boolean elektrisch)
    {
        setMarke("UNKN");
        setGaenge(gaenge);
        setElektrisch(elektrisch);
    }
    
    public Fahrrad(String marke)
    {
        setMarke(marke);
        setGaenge(0);
        setElektrisch(false);
    }
    
    public Fahrrad(int gaenge)
    {
        setMarke("UNKN");
        setGaenge(gaenge);
        setElektrisch(false);
    }
    
    public Fahrrad(boolean elektrisch)
    {
        setMarke("UNKN");
        setGaenge(0);
        setElektrisch(elektrisch);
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
    
    public String toString()
    {
        return marke + " Fahrrad: " + gaenge + " Gaenge - " + elektrisch;
    }
}