// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Procedure.java

package scm;


// Referenced classes of package scm:
//            Procedure, SchemeError, Obj, Cell, 
//            Env

class Quote extends Procedure
    implements Obj
{

    Quote()
    {
    }

    Obj apply(Cell args, Env f)
        throws Exception
    {
        if(args == null)
            throw new SchemeError("null args to Quote");
        else
            return args.car;
    }

    public String toString()
    {
        return "<#Quote#>";
    }
}
