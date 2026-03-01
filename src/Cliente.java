/// Esta Classe ainda naao e importante

//import java.text.*;
//
//public class Cliente
//{
//
//    private int id;
//    private String nome;
//    private long numero;
//    private float saldo;
//    private int pin, pinDigitado;
//    private boolean ativa;
//
//    private DecimalFormat mt;
//
//    public String[] historico;
//
//    private int tentativasPin;
//
//    private int totalTransacoes;
//
//    public Cliente(int id, String nome, long numero, float saldo, int pin, boolean ativa)
//    {
//        this.id = id;
//        this.nome = nome;
//        this.numero = numero;
//        this.saldo = saldo;
//        this.pin = pin;
//        this.ativa = ativa;
//        this.tentativasPin = 0;
//        this.historico = new String[100]; // Espaco para o historico
//        totalTransacoes = 0;
//        mt = new DecimalFormat("###,###.00Mts");
//    }
//
//
//    /// ============ LOGIN =========
//    // False - Conta Bloqueada - Login Falhou
//    // True - Pin Correcto - Login foi um sucesso
//    public boolean autenticar()
//    {
//        if (tentativasPin >= 3)
//        {
//            System.out.println("Conta Bloqueada");
//            return ativa = false;
//        } else
//        {
//            if (this.pin == pinDigitado)
//            {
//                tentativasPin = 0;
//                return ativa = true;
//            } else
//            {
//                tentativasPin++; // Volta incrementar o numero de tentativas
//                System.out.println("Pin esta incorrecto Tentativa " + tentativasPin);
//
//                if (tentativasPin >= 3)
//                {
//                    System.out.println("A conta esta bloqueada por 3 tentativas erradas");
//                }
//            }
//        }
//        return ativa;
//    }
//
//    ///  ====================== Historico ==============================
//
//    ///  Adiciona uma entrada ao historico
//    public void adicionarHistorico(String descricao)
//    {
//        if (totalTransacoes < historico.length)
//        {
//            historico[totalTransacoes] = descricao;
//            totalTransacoes++;
//        }
//    }
//
//    public void verHistorico()
//    {
//        System.out.println("===== Historico =====");
//        for (int i = 0; i < totalTransacoes; i++)
//        {
//            System.out.println((i + 1) + ". " + historico[i]);
//        }
//    }
//
/////  ======= OPERACAOES ==============
//
//    ///  Depositar Valor
//    public void depositar(float valor)
//    {
//        if (valor > 0 && tentativasPin < 3 && ativa)
//        {
//            saldo += valor;
//        } else
//        {
//            if (valor <= 0)
//            {
//                System.out.println("Nao tem nenhum valor para depositar");
//            } else
//            {
//                System.out.println("A sua conta esta Bloqueada");
//            }
//        }
//
//    }
//
//    ///  Levantar Valor
//    public float levantar(float valor)
//    {
//        if (valor > 0 && saldo >= valor && ativa)
//        {
//            saldo -= valor;
//            adicionarHistorico("Levantamento -" + valor);
//            System.out.println("Lenvantamento foi de:" + mt.format(valor));
//        } else
//        {
//            if (valor <= 0 && saldo <= 0 && ativa)
//            {
//                System.out.println("Saldo Insuficiente");
//            } else
//                System.out.println("A sua conta esta bloqueada");
//        }
//        return saldo;
//    }
//
//
//
//
//    public String toString()
//    {
//        return "| ID: " + id +
//               " | Nome: " + nome +
//               " | Numero: " + numero +
//               " | Saldo: " + mt.format(saldo) +
//               " | Pin: " + pin +
//               " | Ativa: " + ativa + " |";
//    }
//
//
//
//}
