// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Procedure.java

package scm;


// Referenced classes of package scm:
//            Procedure, SchemeError, Cell, Obj, 
//            Env

class Cond extends Procedure
    implements Obj
{

    Cond()
    {
    }

    Obj apply(Cell args, Env f)
        throws Exception
    {
        for(Cell t = args; t != null;)
        {
            if(t.car == null)
                throw new SchemeError("null clause for cond");
            Obj clause = t.car;
            if(!(clause instanceof Cell))
                throw new SchemeError("need a condition body for cond clause");
            Obj result = ((Cell)clause).car;
            if(result != null)
                result = result.eval(f);
            if(result == null)
            {
                t = t.cdr;
            } else
            {
                Obj body = ((Cell)clause).cdr.car;
                return body.eval(f);
            }
        }

        return null;
    }

    public String toString()
    {
        return "<#cond#>";
    }
}
