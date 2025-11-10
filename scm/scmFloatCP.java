// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AutoTypes.java

package scm;

import jas.FloatCP;

// Referenced classes of package scm:
//            Procedure, SchemeError, Selfrep, primnode, 
//            Obj, Cell, Env

class scmFloatCP extends Procedure
    implements Obj
{

    scmFloatCP()
    {
    }

    Obj apply(Cell args, Env f)
        throws Exception
    {
        Cell t = args;
        if(t == null)
            throw new SchemeError("make-float-cpe expects 1 arguments");
        Obj tmp = t.car == null ? null : t.car.eval(f);
        t = t.cdr;
        if(!(tmp instanceof Selfrep))
        {
            throw new SchemeError("make-float-cpe expects a number for arg #1");
        } else
        {
            float arg0 = (float)((Selfrep)tmp).num;
            return new primnode(new FloatCP(arg0));
        }
    }

    public String toString()
    {
        return "<#make-float-cpe#>";
    }
}
