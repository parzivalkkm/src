// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Selfrep.java

package scm;


// Referenced classes of package scm:
//            Obj, Env

class Selfrep
    implements Obj
{

    public Obj eval(Env e)
    {
        return this;
    }

    Selfrep(double num)
    {
        this.num = num;
        val = null;
    }

    Selfrep(String s)
    {
        val = s;
    }

    public String toString()
    {
        if(val == null)
            return (new StringBuilder()).append("Number: ").append(num).toString();
        else
            return (new StringBuilder()).append("String: ").append(val).toString();
    }

    String val;
    double num;
}
