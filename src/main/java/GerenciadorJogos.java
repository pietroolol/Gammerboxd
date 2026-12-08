import Exceptions.JogoJaExisteException;
import Exceptions.JogoNaoEncontradoException;
import java.util.List;

public interface GerenciadorJogos {
    public void adicionarJogo(Jogo jogo) throws JogoJaExisteException;
    public void removerJogo(Jogo jogo) throws JogoNaoEncontradoException;
    public Jogo pesquisarJogoPorNome(String nome) throws JogoNaoEncontradoException;
    public List<Jogo> listarJogos();
    public List<Jogo> buscarJogosPlatinados();
    public void limparJogos();
}
