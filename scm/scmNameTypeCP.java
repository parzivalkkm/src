// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AutoTypes.java

package scm;

import jas.NameTypeCP;

// Referenced classes of package scm:
//            Procedure, SchemeError, Selfrep, primnode, 
//            Obj, Cell, Env

class scmNameTypeCP extends Procedure
    implements Obj
{

    scmNameTypeCP()
    {
    }

    Obj apply(Cell args, Env f)
        throws Exception
    {
        Cell t = args;
        if(t == null)
            throw new SchemeError("make-name-type-cpe expects 2 arguments");
        Obj tmp = t.car == null ? null : t.car.eval(f);
        t = t.cdr;
        if(tmp != null && !(tmp instanceof Selfrep))
            throw new SchemeError("make-name-type-cpe expects a String for arg #1");
        String arg0 = tmp == null ? null : ((Selfrep)tmp).val;
        if(t == null)
            throw new SchemeError("make-name-type-cpe expects 2 arguments");
        tmp = t.car == null ? null : t.car.eval(f);
        t = t.cdr;
        if(tmp != null && !(tmp instanceof Selfrep))
        {
            throw new SchemeError("make-name-type-cpe expects a String for arg #2");
        } else
        {
            String arg1 = tmp == null ? null : ((Selfrep)tmp).val;
            return new primnode(new NameTypeCP(arg0, arg1));
        }
    }

    public String toString()
    {
        return "<#make-name-type-cpe#>";
    }
}
