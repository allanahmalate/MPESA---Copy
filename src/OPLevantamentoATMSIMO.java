import java.io.*;

    /*
    System.out.println("Digita 1 para Confirmar ou 2 para Cancelar o levantamento na ATM");
    System.out.println("1. Confirmar \n2.Cancelar");
    System.out.println("Caro Cliente, o codigo para efectuar levantamento \nna conta M-Pesa e 990249. Tens 15mins para usa-lo \nna ATM SIMO antes que expire.");
    */
public class OPLevantamentoATMSIMO implements Serializable 
{
    private Gerador g;
    private Validacoes val;
    //Declaracao de atributos
    private String codigoLevantar, situacaoOP, tipoOP;
    private String numeroEmissor;

    public OPLevantamentoATMSIMO(String tipoOP)
    {
        g = new Gerador();
        val = new Validacoes();
        this.tipoOP = tipoOP;
        situacaoOP = menu_situacaoOP();
        codigoLevantar = g.gerarCodigo().toUpperCase(); //TBC
        numeroEmissor = "844758723"; //TBC
    }

    public String menu_situacaoOP() 
    {
        byte op;
        System.out.println("Digita 1 para Confirmar ou 2 para Cancelar o levantamento na ATM\n");
        System.out.println("1. Confirmar");
        System.out.println("2. Cancelar");
        System.out.println("* Prima ENTER para Cancelar, mantendo o console limpo");
        op = val.validarByte((byte)1, (byte)2);
                
        if(op == 1)
        {
            System.out.println("O teu pedido foi confirmado"); 
            return "Confirmado";
        }
        else
        {
            System.out.println("O teu pedido foi cancelado"); 
            return "Cancelado";
        }
    }

    public String getNumeroEmissor() { return numeroEmissor; }
    public String getSituacaoOP() { return situacaoOP; }
    public String getTipoOP() { return tipoOP; }

    public String toString()
    {
        return "Caro Cliente, o codigo para efectuar levantamento na conta M-Pesa e " + codigoLevantar + 
        ". Tens 15mins para usa-lo na ATM SIMO antes que expire.";
    }
}