import java.util.Locale;
import java.util.Objects;

public class Jogo {
    private String nome;
    private int totalConquistas;
    private int minhasConquistas;
    private double horasJogadas;
    private boolean instalado;

    public Jogo(String nome, int totalConquistas, int minhasConquistas, double horasJogadas, boolean instalado)
    {
        this.nome = nome;
        this.totalConquistas = totalConquistas;
        this.minhasConquistas = minhasConquistas;
        this.horasJogadas = horasJogadas;
        this.instalado = instalado;

    }

    public String getNome()
    {
        return this.nome;
    }

    public int getMinhasConquistas()
    {
        return this.minhasConquistas;
    }

    public int getTotalConquistas()
    {
        return this.totalConquistas;
    }

    public double getHorasJogadas()
    {
        return this.horasJogadas;
    }

    public boolean getInstalado()
    {
        return this.instalado;
    }

    public void setNome(String nome)
    {
        this.nome = nome;
    }

    public void setTotalConquistas(int totalConquistas)
    {
        this.totalConquistas = totalConquistas;
    }

    public void setMinhasConquistas(int minhasConquistas)
    {
        this.minhasConquistas = minhasConquistas;
    }

    public void setHorasJogadas(double horasJogadas)
    {
        this.horasJogadas = horasJogadas;
    }

    public void setInstalado(boolean instalado)
    {
        this.instalado = instalado;
    }

    public String toString()
    {
        if(this.instalado)
        {
            return this.nome +"; "+ this.minhasConquistas+"/"+ this.totalConquistas +" conquistas; "+ this.horasJogadas +" horas jogadas; instalado";
        }
        else
        {
            return this.nome +"; "+ this.minhasConquistas+"/"+ this.totalConquistas +" conquistas; "+ this.horasJogadas +" horas jogadas; não instalado";
        }

    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Jogo jogo = (Jogo) o;
        return Objects.equals(nome, jogo.nome);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nome);
    }

}
