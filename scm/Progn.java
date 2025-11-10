// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Procedure.java

package scm;


// Referenced classes of package scm:
//            Procedure, Obj, Cell, Env

class Progn extends Procedure
    implements Obj
{

    Progn()
    {
    }

    Obj apply(Cell args, Env f)
        throws Exception
    {
        Cell t = args;
        Obj result = null;
        for(; t != null; t = t.cdr)
            if(t.car == null)
                result = null;
            else
                result = t.car.eval(f);

        return result;
    }

    public String toString()
    {
        return "<#progn#>";
    }
}
