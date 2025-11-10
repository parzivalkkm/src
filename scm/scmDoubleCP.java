// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AutoTypes.java

package scm;

import jas.DoubleCP;

// Referenced classes of package scm:
//            Procedure, SchemeError, Selfrep, primnode, 
//            Obj, Cell, Env

class scmDoubleCP extends Procedure
    implements Obj
{

    scmDoubleCP()
    {
    }

    Obj apply(Cell args, Env f)
        throws Exception
    {
        Cell t = args;
        if(t == null)
            throw new SchemeError("make-double-cpe expects 1 arguments");
        Obj tmp = t.car == null ? null : t.car.eval(f);
        t = t.cdr;
        if(!(tmp instanceof Selfrep))
        {
            throw new SchemeError("make-double-cpe expects a number for arg #1");
        } else
        {
            double arg0 = ((Selfrep)tmp).num;
            return new primnode(new DoubleCP(arg0));
        }
    }

    public String toString()
    {
        return "<#make-double-cpe#>";
    }
}
