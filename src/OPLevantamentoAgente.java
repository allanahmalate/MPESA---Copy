import java.io.*;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.text.DecimalFormat;

    /*
    System.out.println("Digita o numero do agente: \n"); //String  .lengh == 5 nao tem como saber se o codigo existe ou nao;
    System.out.println("Digita o valor: \n"); //float  -- valor minimo : 20mts; valor max: 25.000 mts(diario para contas basicas)
    System.out.println("Digita o PIN: \n"); //String talvez; se .lenght == 4 e/ou se pin_digitado == pin
    */
public class OPLevantamentoAgente implements Serializable 
{
    private Gerador g;
    private Tarifario t;
    private Validacoes val;
    private DecimalFormat mt;
    private SimpleDateFormat d,h;
    //Declaracao de atributos
    private float valorOP,taxa,valorTaxa, saldoActual, novoSaldo;
    private String codigo,tipoOP, pin_digitado, situacaoOP;
    private String numeroEmissor,codigoAgente, nomeAgente;
    private String data, hora;

    public OPLevantamentoAgente(String tipoOP)
    {
        g = new Gerador();
        t = new Tarifario();
        val = new Validacoes();
        d = new SimpleDateFormat("dd/MM/yyyy");
        h = new SimpleDateFormat("HH:mm a");
        this.tipoOP = tipoOP;
        codigo = g.gerarCodigo().toUpperCase();
        codigoAgente = val.validarStringSize((byte)5,"Digita o numero do agente: \n"); 
        valorOP = val.validarFloat(20, 25000, "Digita o valor: \n"); 
        pin_digitado = val.validarPIN("Digita o PIN: \n"); 
        taxa = t.levantamentoAgente(valorOP);
        valorTaxa = calcularValorComTaxa();
        situacaoOP = menu_situacaoOP();
        numeroEmissor = "844758723"; //TBC
        saldoActual = 250000; //TBC
        nomeAgente = "ALLEN DERICK"; //TBC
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
        ".\nAos " + data + " as " + hora + " levantaste " + mt.format(valorOP) + "MT no agente " + codigoAgente + " - " + nomeAgente + 
        ".\nO teu novo saldo M-Pesa e de " + mt.format(novoSaldo) + " e a taxa foi de " + mt.format(taxa) +
        ".\nEm caso de duvida, liga 100. M-Pesa e facil!";

        /*
            Confirmado DBG0J3OAQS0. 
            Aos 16/2/26  as 3:55 PM levantaste 570.00MT no agente 55870 - 1-BANCA SONIA MACAMO. 
            O novo saldo M-Pesa e de 1,680.12MT e a taxa foi de 10.00MT. 
            Em caso de duvida, liga 100. M-Pesa e facil!
         */
    }
}