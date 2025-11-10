// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AutoTypes.java

package scm;

import jas.IincInsn;

// Referenced classes of package scm:
//            Procedure, SchemeError, Selfrep, primnode, 
//            Obj, Cell, Env

class scmIincInsn extends Procedure
    implements Obj
{

    scmIincInsn()
    {
    }

    Obj apply(Cell args, Env f)
        throws Exception
    {
        Cell t = args;
        if(t == null)
            throw new SchemeError("iinc expects 2 arguments");
        Obj tmp = t.car == null ? null : t.car.eval(f);
        t = t.cdr;
        if(!(tmp instanceof Selfrep))
            throw new SchemeError("iinc expects a number for arg #1");
        int arg0 = (int)Math.round(((Selfrep)tmp).num);
        if(t == null)
            throw new SchemeError("iinc expects 2 arguments");
        tmp = t.car == null ? null : t.car.eval(f);
        t = t.cdr;
        if(!(tmp instanceof Selfrep))
        {
            throw new SchemeError("iinc expects a number for arg #2");
        } else
        {
            int arg1 = (int)Math.round(((Selfrep)tmp).num);
            return new primnode(new IincInsn(arg0, arg1));
        }
    }

    public String toString()
    {
        return "<#iinc#>";
    }
}
