public class Tarifario 
{
    public Tarifario()
    {
        //FALTA: AS PRIMEIRAS 2 LINHAS DA TABELA DE TARIFARIO
    }

    public float transferenciaMpesa(float valor)
    {
        final int V1=75000, V2=50000, V3=25000, V4=10000, V5=4000, V6=2750, V7=2000, V8=1000, V9=500, V10=100, V11=50;
        if(valor <= V1 && valor >= (V2+1))
            return 60;
        else
            if(valor <= V2 && valor >= (V3+1))
                return 45;
            else
                if(valor <= V3 && valor >= (V4+1))
                    return 30;
                else
                    if(valor <= V4 && valor >= (V5+1))
                        return 20;
                    else
                        if(valor <= V5 && valor >= (V6+1))
                            return 15;
                        else
                            if(valor <= V6 && valor >= (V7+1))
                                return 12;
                            else
                                if(valor <= V7 && valor >= (V8+1))
                                    return 10;
                                else
                                    if(valor <= V8 && valor >= (V9+1))
                                        return 8;
                                    else
                                        if(valor <= V9 && valor >= (V10+1))
                                            return 4;
                                        else
                                            if(valor <= V10 && valor >= (V11+1))
                                                return 2;
                                            else
                                                return 1;
    }

    public float transferenciaCarteiraMovel(float valor)
    {
        final float V1=75000, V2=50000, V3=25000, V4=10000, V5=5000, V6=4000, V7=2750, V8=2000, V9=1000, V10=500, V11=100, V12=50, V13=19.99f;
        if(valor <= V1 && valor >= (V2+0.01))  //MAX = 75000
            return 150;
        else
            if(valor <= V2 && valor >= (V3+0.01)) //MAX = 50000
                return 90;
            else
                if(valor <= V3 && valor >= (V4+0.01)) //MAX = 25000
                    return 45;
                else
                    if(valor <= V4 && valor >= (V5+0.01)) //MAX = 10000
                        return 35;
                    else
                        if(valor <= V5 && valor >= (V6+0.01)) //MAX = 5000
                            return 26;
                        else
                            if(valor <= V6 && valor >= (V7+0.01)) //MAX = 4000
                                return 21;
                            else
                                if(valor <= V7 && valor >= (V8+0.01)) //MAX = 2750
                                    return 18;
                                else
                                    if(valor <= V8 && valor >= (V9+0.01)) //MAX = 2000
                                        return 14;
                                    else
                                        if(valor <= V9 && valor >= (V10+0.01)) //MAX = 1000
                                            return 11;
                                        else
                                            if(valor <= V10 && valor >= (V11+0.01)) //MAX = 500
                                                return 7;
                                            else
                                                if(valor <= V11 && valor >= (V12+0.01)) //MAX = 100 
                                                    return 3;
                                                else
                                                    if(valor <= V12 && valor >= (V13+0.01)) //MAX = 50 
                                                        return 2;
                                                    else
                                                        return 1; //MAX = 19.99
    }

    public float levantamentoAgente(float valor)
    {
        final int V1=75000, V2=50000, V3=25000, V4=20000, V5=15000, V6=10000, V7=5000, V8=2000, V9=1000, V10=100;

        if(valor <= V1 && valor >= (V2+1)) //MAX = 75.000
            return 450;
        else
            if(valor <= V2 && valor >= (V3+1)) //MAX = 50.000
                return 300;
            else
                if(valor <= V3 && valor >= (V4+1)) //MAX = 25.000
                    return 150;
                else
                    if(valor <= V4 && valor >= (V5+1)) //MAX = 20.000
                        return 120;
                    else
                        if(valor <= V5 && valor >= (V6+1)) //MAX = 15.000
                            return 100;
                        else
                            if(valor <= V6 && valor >= (V7+1)) //MAX = 10.000
                                return 80;
                            else
                                if(valor <= V7 && valor >= (V8+1)) //MAX = 5.000
                                    return 40;
                                else
                                    if(valor <= V8 && valor >= (V9+1)) //MAX = 2.000
                                        return 20;
                                    else
                                        if(valor <= V9 && valor >= (V10+1)) //MAX = 1.000
                                            return 10;
                                        else 
                                            return 4;
    }

    public float TransferenciaContaBancaria(float valor)
    {
        final int V1=75000, V2=50000, V3=25000, V4=20000, V5=15000, V6=10000, V7=5000, V8=2000, V9=1000, V10=100;

        if(valor <= V1 && valor >= (V2+1)) //MAX = 75.000
            return 450;
        else
            if(valor <= V2 && valor >= (V3+1)) //MAX = 50.000
                return 300;
            else
                if(valor <= V3 && valor >= (V4+1)) //MAX = 25.000
                    return 150;
                else
                    if(valor <= V4 && valor >= (V5+1)) //MAX = 20.000
                        return 120;
                    else
                        if(valor <= V5 && valor >= (V6+1)) //MAX = 15.000
                            return 100;
                        else
                            if(valor <= V6 && valor >= (V7+1)) //MAX = 10.000
                                return 80;
                            else
                                if(valor <= V7 && valor >= (V8+1)) //MAX = 5.000
                                    return 40;
                                else
                                    if(valor <= V8 && valor >= (V9+1)) //MAX = 2.000
                                        return 20;
                                    else
                                        if(valor <= V9 && valor >= (V10+1)) //MAX = 1.000
                                            return 10;
                                        else 
                                            return 4;
    }

    public float pagamentoPassagensLAM(float valor)
    {
        final float TARIFA = 2/100f;
        return valor * TARIFA;
    }

    public float reversaoCulpaCliente(float valor)
    {
        final int V1=75000, V2=100;
        if(valor <= V1 && valor >= (V2+1))
            return 50;
        else 
            return 0;
    }

    public float XitiqueContribuicao() { return 2; }

    public float CancelarXitique() { return 0; }

    public float pagamentoComerciante(float valor) 
    {
        final int V1=75000, V2=1;
        if(valor <= V1 && valor >= V2)
            return 0;
        else 
            return 0;
    }
}