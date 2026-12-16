public class Fahrrad
{
    private String marke;
    private int gaenge;
    private boolean elektrisch;
    
    public void setMarke(String marke)
    {
        this.marke = marke;
    }
    
    public void setGaenge(int gaenge)
    {
        this.gaenge = gaenge;
    }
    
    public void setElektisch(boolean elektrisch)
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
}