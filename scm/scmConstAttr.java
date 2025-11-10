// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AutoTypes.java

package scm;

import jas.CP;
import jas.ConstAttr;

// Referenced classes of package scm:
//            Procedure, SchemeError, primnode, Obj, 
//            Cell, Env

class scmConstAttr extends Procedure
    implements Obj
{

    scmConstAttr()
    {
    }

    Obj apply(Cell args, Env f)
        throws Exception
    {
        Cell t = args;
        if(t == null)
            throw new SchemeError("make-const expects 1 arguments");
        Obj tmp = t.car == null ? null : t.car.eval(f);
        t = t.cdr;
        if(tmp != null && !(tmp instanceof primnode))
            throw new SchemeError("make-const expects a CP for arg #1");
        if(tmp != null && !(((primnode)tmp).val instanceof CP))
        {
            throw new SchemeError("make-const expects a CP for arg #1");
        } else
        {
            CP arg0 = tmp == null ? null : (CP)(CP)((primnode)tmp).val;
            return new primnode(new ConstAttr(arg0));
        }
    }

    public String toString()
    {
        return "<#make-const#>";
    }
}
