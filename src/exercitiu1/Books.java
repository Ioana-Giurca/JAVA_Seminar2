package exercitiu1;

public class Books {
    private String denumire;
    private int nrPagini;
    private String autor;

    Books() //avem nevoie de constructor fara parametrii pentru ca daca avem constructor cu parametrii, compilatorul nu mai face by default unu.
    {
        this.denumire = "N/A";
        this.nrPagini = 0;
        this.autor = "N/A";
    }
    Books(String denumire, int nrPagini, String autor)
    {
        this.denumire = denumire;
        this.nrPagini = nrPagini;
        this.autor = autor;
    }

    public String getDenumire() {
        return denumire;
    }

    public void setDenumire(String denumire) {
        this.denumire = denumire;
    }

    public int getNrPagini() {
        return nrPagini;
    }

    public void setNrPagini(int nrPagini) {
        this.nrPagini = nrPagini;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }
}
