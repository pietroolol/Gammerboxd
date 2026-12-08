import Exceptions.JogoJaExisteException;
import Exceptions.JogoNaoEncontradoException;
import java.util.ArrayList;
import java.util.List;

public class CatalogoJogos implements GerenciadorJogos {
    private List<Jogo> jogos = new ArrayList<>();

    public CatalogoJogos()
    {
        this.jogos = new ArrayList<>();

    }

    public void adicionarJogo(Jogo jogo) throws JogoJaExisteException
    {
        for(Jogo jo: this.jogos)
        {
            if(jo.getNome().equalsIgnoreCase(jogo.getNome()))
            {
                throw new JogoJaExisteException("Um jogo com esse nome já existe");

            }
        }
        this.jogos.add(jogo);
    }

    public void removerJogo(Jogo j) throws JogoNaoEncontradoException
    {
        for(Jogo jo: this.jogos)
        {
            if(jo.getNome().equalsIgnoreCase(j.getNome()))
            {
                this.jogos.remove(j);
                return;
            }
        }
        throw new JogoNaoEncontradoException("Não há um jogo com esse nome");

    }

    public Jogo pesquisarJogoPorNome(String nome) throws JogoNaoEncontradoException
    {
        for(Jogo jo : this.jogos) {
            if(jo.getNome().equalsIgnoreCase(nome))
            {
                return jo;
            }
        }
        throw new JogoNaoEncontradoException("Não há um jogo com esse nome");

    }

    public List<Jogo> listarJogos()
    {
        return this.jogos;
    }

    public List<Jogo> buscarJogosPlatinados()
    {
        List<Jogo> platinados = new ArrayList<>();
        for (Jogo j : this.jogos)
        {
            if (j.getMinhasConquistas() == j.getTotalConquistas())
            {
                platinados.add(j);
            }

        }
        return platinados;

    }

    public void limparJogos()
    {
        this.jogos.clear();
    }

}
