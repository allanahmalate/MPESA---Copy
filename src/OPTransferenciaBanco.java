import java.io.*;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.text.DecimalFormat;

public class OPTransferenciaBanco implements Serializable 
{
    private Gerador g;
    private Tarifario t;
    private Validacoes val;
    private DecimalFormat mt;
    private SimpleDateFormat d,h;
    //Declaracao de atributos]
    private float valorOP,taxa,valorTaxa, saldoActual, novoSaldo;
    private String codigo,tipoOP, pin_digitado, situacaoOP;
    private String numeroEmissor, digita_NIB, nomeBanco;
    private String data, hora;

            /*
            - se os primeiros caracteres do NIB forem == aos mandados por parametro; cada banco tem seus 4 bancos 
            System.out.println("Digita o NIB: \n"); //String  .lengh == 21 nao tem como saber se o NIB existe ou nao;
            System.out.println("Digita o valor: \n"); //float  -- valor minimo : 100mts; valor max: 75.000 mts
            System.out.println("Digita o PIN: \n"); //String talvez; se .lenght == 4 e/ou se pin_digitado == pin
         */
    public OPTransferenciaBanco(String tipoOP, String inicioNIB, String nomeBanco)
    {
        g = new Gerador();
        t = new Tarifario();
        val = new Validacoes();
        d = new SimpleDateFormat("dd/MM/yyyy");
        h = new SimpleDateFormat("HH:mm a");
        this.tipoOP = tipoOP;
        this.nomeBanco = nomeBanco;
        codigo = g.gerarCodigo().toUpperCase();
        digita_NIB =  val.validarNIB(inicioNIB, "Digita o NIB: \n");
        valorOP = val.validarFloat(100, 75000, "Digita o valor: \n"); //TBC
        pin_digitado = val.validarPIN("Digita o PIN: \n"); //TBC
        taxa = t.TransferenciaContaBancaria(valorOP);
        valorTaxa = calcularValorComTaxa();
        situacaoOP = menu_situacaoOP();
        numeroEmissor = "844758723"; //TBC
        saldoActual = 250000; //TBC
        data = d.format(new Date());
        hora = h.format(new Date());
        novoSaldo = calcularNovoSaldo();
        mt = new DecimalFormat("###,###.00MT");
    }

    public String menu_situacaoOP() 
    {
        byte op;
        //System.out.println("Enviar " + v + "MT para " + nome_destino); ex: "Enviar 10MT para JONAS M****E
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

    public float calcularValorComTaxa() { return valorOP+taxa; }

    public float calcularNovoSaldo() { return saldoActual - valorTaxa; }

    public String getNumeroEmissor() { return numeroEmissor; }
    public float getValorOP() { return valorOP; }
    public String getPin_didgitado() { return pin_digitado; }
    public String getTipoOP() { return tipoOP; }

    public String toString()
    {
        return situacaoOP + " " + codigo +
        ".\nTransferiste " + mt.format(valorTaxa) + " e a taxa foi de "+ mt.format(taxa) + " para o NIB " + digita_NIB + " (" + nomeBanco + ") aos " + data + " as " + hora +
        ".\nO teu novo saldo M-Pesa e de " + mt.format(novoSaldo) +
        ".\nContinua a transferir SEM TAXAS de M-Pesa para M-Pesa. Em caso de duvida, liga 100.";

        /*
            Confirmado CLN0IHS4567. 
            Transferiste 15,000.00MT e a taxa foi de 0.00MT para 000100000012345678901 (StandardBank) aos 23/12/25 as 5:25 PM. 
            O teu novo saldo M-Pesa e de 235,000.00MT. 
            Continua a transferir SEM TAXAS de M-Pesa para M-Pesa. Em caso de duvida, liga 100.
         */
    }
}
