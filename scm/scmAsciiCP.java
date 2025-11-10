// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AutoTypes.java

package scm;

import jas.AsciiCP;

// Referenced classes of package scm:
//            Procedure, SchemeError, Selfrep, primnode, 
//            Obj, Cell, Env

class scmAsciiCP extends Procedure
    implements Obj
{

    scmAsciiCP()
    {
    }

    Obj apply(Cell args, Env f)
        throws Exception
    {
        Cell t = args;
        if(t == null)
            throw new SchemeError("make-ascii-cpe expects 1 arguments");
        Obj tmp = t.car == null ? null : t.car.eval(f);
        t = t.cdr;
        if(tmp != null && !(tmp instanceof Selfrep))
        {
            throw new SchemeError("make-ascii-cpe expects a String for arg #1");
        } else
        {
            String arg0 = tmp == null ? null : ((Selfrep)tmp).val;
            return new primnode(new AsciiCP(arg0));
        }
    }

    public String toString()
    {
        return "<#make-ascii-cpe#>";
    }
}
