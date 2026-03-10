import java.io.*;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.text.DecimalFormat;

public class OPTransferenciaCarteiraMovel implements Serializable 
{
    private Gerador g;
    private Tarifario t;
    private Validacoes val;
    private DecimalFormat mt;
    private SimpleDateFormat d,h;
    //Declaracao de atributos
    private long numero;
    private float valorOP,taxa,valorTaxa, saldoActual, novoSaldo;
    private String codigo,tipoOP, pin_digitado, situacaoOP;
    private String numeroEmissor,nomeNumero;
    private String data, hora;

    public OPTransferenciaCarteiraMovel(String tipoOP, int num_min, int num_max)
    {
        g = new Gerador();
        t = new Tarifario();
        val = new Validacoes();
        d = new SimpleDateFormat("dd/MM/yyyy");
        h = new SimpleDateFormat("HH:mm a");
        this.tipoOP = tipoOP;
        codigo = g.gerarCodigo().toUpperCase();
        numero = val.validarNumero(num_min, num_max, "Digita um numero valido"); 
        valorOP = val.validarFloat(1, 75000, "Digita o valor: "); 
        pin_digitado = val.validarPIN("Por favor introduza o PIN: "); 
        taxa = definirTaxa();
        valorTaxa = calcularValorComTaxa();
        situacaoOP = menu_situacaoOP();
        numeroEmissor = "844758723"; //TBC
        saldoActual = 250000; //TBC
        nomeNumero = "JOSE VAZ"; //TBC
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

    public float definirTaxa()
    {
        if(numero < 839999999 || numero > 860000000)
            taxa = t.transferenciaMpesa(valorOP);
        else
            taxa = t.transferenciaCarteiraMovel(valorOP);
        return taxa;
    }

    public float calcularValorComTaxa() { return valorOP+taxa; }

    public float calcularNovoSaldo() { return saldoActual - valorTaxa; }

    public String getNumeroEmissor() { return numeroEmissor; }
    public long getNumero() { return numero; }
    public float getValorOP() { return valorOP; }
    public String getPin_didgitado() { return pin_digitado; }
    public String getTipoOP() { return tipoOP; }

    public String toString()
    {
        return situacaoOP + " " + codigo +
        ".\nTransferiste " + mt.format(valorOP) + " e a taxa foi de "+ mt.format(taxa) + " para " + numero + " - " + nomeNumero + " aos " + data + " as " + hora +
        ".\nO teu novo saldo M-Pesa e de " + mt.format(novoSaldo) +
        ".\nContinua a transferir SEM TAXAS de M-Pesa para M-Pesa. Em caso de duvida, liga 100.";

        /*
            Confirmado CLN0IHS4567. 
            Transferiste 15,000.00MT e a taxa foi de 0.00MT para 849836525 - MOMADE aos 23/12/25 as 5:25 PM. 
            O teu novo saldo M-Pesa e de 235,000.00MT. 
            Continua a transferir SEM TAXAS de M-Pesa para M-Pesa. Em caso de duvida, liga 100.
         */
    }

    /*
    Introduzir informacao sobre codigo (1111-9999) e idade (18-65) de N trabalhadores e determinar a idade media arredondada de todos os trabalhadores. Utilizar POO.
    import java.io.*;
    public class Trabalhador
    {
    //Declaracao dos atributos
    private int codigo;
    private byte idade;
    
    //Metodo construtor
    public Trabalhador() throws IOException
    {
        System.out.println("Introduza o codigo(1111-9999):");
        codigo = validarInt(1111,9999);
        
        System.out.println("Introduza a idade(18-65):");
        idade = validarByte((byte)18,(byte)65);	
    }
    
    public int validarInt(int a, int b) throws IOException
    {
        int n;
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        do
        {
        n = Integer.parseInt(br.readLine());
        
        if(n<a || n>b)
            System.out.println("Erro!");
        } while(n<a || n>b);
        return n;
    }
    
    public byte validarByte(byte a, byte b) throws IOException
    {
        byte z;
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        do
        {
        z = Byte.parseByte(br.readLine());
        if(z<a || z>b)
            System.out.println("Erro!");
        } while(z<a || z>b);
        return z;
    }
    
    //Metodos de acesso
    public int getCodigo() { return codigo; }
    public byte getIdade() { return idade; }

    public String toString()
    {
        return "Codigo:"+codigo+" Idade:"+idade;
    }
    }
        */
}
