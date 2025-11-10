// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Procedure.java

package scm;


// Referenced classes of package scm:
//            Procedure, SchemeError, Symbol, Obj, 
//            Cell, Env

class Define extends Procedure
    implements Obj
{

    Define()
    {
    }

    Obj apply(Cell args, Env f)
        throws Exception
    {
        if(args == null)
            throw new SchemeError("null args to define");
        Symbol v;
        if(args.car instanceof Symbol)
            v = (Symbol)args.car;
        else
            throw new SchemeError((new StringBuilder()).append("bad argtype to define").append(args.car).toString());
        if(v == null)
            throw new SchemeError("null symbol value");
        Cell val = args.cdr;
        if(val == null)
            throw new SchemeError("not enough args to define");
        Obj ret = val.car;
        if(ret != null)
            ret = ret.eval(f);
        f.definevar(v, ret);
        return ret;
    }

    public String toString()
    {
        return "<#define#>";
    }
}
