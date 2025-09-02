public class Equipamento {
    private int codigo;
    private String descricao;
    private Usuario usuario; // associação com Usuario

    public Equipamento(int codigo, String descricao, Usuario usuario) {
        this.codigo = codigo;
        this.descricao = descricao;
        this.usuario = usuario;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}
