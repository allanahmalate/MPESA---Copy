import java.io.*;
import java.text.DecimalFormat;

    /*
    System.out.println("Digita o teu PIN");
    System.out.println("Digita 1 para Confirmar ou 2 para Cancelar o levantamento Ponto24");
    System.out.println("1. Confirmar \n2.Cancelar");
    */
public class OPLevantamentoATMPonto24 implements Serializable 
{
    private Gerador g;
    private Validacoes val;
    private DecimalFormat mt;
    //Declaracao de atributos
    private float saldoActual;
    private String codigo,codigoLevantar, pin_digitado, situacaoOP, tipoOP;
    private String numeroEmissor;

    public OPLevantamentoATMPonto24(String tipoOP)
    {
        g = new Gerador();
        val = new Validacoes();
        this.tipoOP = tipoOP;
        pin_digitado = val.validarPIN("Digita o teu PIN: \n"); 
        situacaoOP = menu_situacaoOP();
        codigo = g.gerarCodigo().toUpperCase(); //TBC
        codigoLevantar = g.gerarCodigo().toUpperCase(); //TBC
        saldoActual = 250000; //TBC
        numeroEmissor = "844758723"; //TBC
        mt = new DecimalFormat("###,###.00MT");
    }

    public String menu_situacaoOP() 
    {
        byte op;
        System.out.println("Digita 1 para Confirmar ou 2 para Cancelar o levantamento Ponto24\n");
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
    public String getPinDigitado() { return pin_digitado; }

    public String toString()
    {
        return codigo + ". Caro Cliente, o codigo para efectuar levantamento na conta M-Pesa e " + codigoLevantar +
        ".\nTens 15min para usa-lo na ATM-Ponto24 antes que expire. O teu saldo e de " + mt.format(saldoActual) +
        "\nM-Pesa e facil!";
    }

    /*
        DCA0JDP0XR8. Caro Cliente, o codigo para efectuar levantamento na conta M-Pesa e 990249. 
        Tens 15min para usa-lo na ATM-Ponto24 antes que expire. O teu saldo e de 0.00 MT. 
        M-Pesa e facil!
     */
}