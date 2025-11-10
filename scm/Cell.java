// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Cell.java

package scm;


// Referenced classes of package scm:
//            SchemeError, Procedure, Obj, Env

class Cell
    implements Obj
{

    public Obj eval(Env e)
        throws Exception
    {
        if(car == null)
            throw new SchemeError((new StringBuilder()).append("null car cell trying to eval ").append(this).toString());
        Procedure p;
        if(car instanceof Procedure)
            p = (Procedure)car;
        else
            p = (Procedure)car.eval(e);
        return p.apply(cdr, e);
    }

    Cell(Obj a, Cell b)
    {
        car = a;
        cdr = b;
    }

    public String toString()
    {
        return toString("");
    }

    public String toString(String s)
    {
        if(car == null)
            s = (new StringBuilder()).append(s).append("()").toString();
        else
            s = (new StringBuilder()).append(s).append(car.toString()).toString();
        if(cdr == null)
            return (new StringBuilder()).append("(").append(s).append(")").toString();
        else
            return cdr.toString((new StringBuilder()).append(s).append(" ").toString());
    }

    Obj car;
    Cell cdr;
}
