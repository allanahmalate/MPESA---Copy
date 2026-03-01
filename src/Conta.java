import java.io.*;

public class Conta
{
    private int id;
    private String nome;
    private long numero;
    private float saldo;
    private int pin, pinDigitado, tentativasPin;
    private boolean ativa;

    public Conta(int i, String n, long num, float s, int p, int pd, boolean a)
    {
        id = i;
        numero = num;
        saldo = s;
        pin = p;
        pinDigitado = pd;
        ativa = a;
    }

//    ///  Login
//    public boolean autenticar()
//    {
//        if (pinDigitado >= 3)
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

    ///  Getters
    public int getId()
    {
        return id;
    }

    public int getPin()
    {
        return pin;
    }

    public boolean getAtiva()
    {
        return ativa;
    }

    public long getNumero()
    {
        return numero;
    }

    public String getNome()
    {
        return nome;
    }

    public float getSaldo()
    {
        return saldo;
    }



}
