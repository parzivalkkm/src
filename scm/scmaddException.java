// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AutoProcs.java

package scm;

import jas.CP;
import jas.ExceptAttr;

// Referenced classes of package scm:
//            Procedure, SchemeError, primnode, Obj, 
//            Cell, Env

class scmaddException extends Procedure
    implements Obj
{

    scmaddException()
    {
    }

    Obj apply(Cell args, Env f)
        throws Exception
    {
        Cell t = args;
        if(t == null)
            throw new SchemeError("jas-exception-add expects 2 arguments");
        Obj tmp = t.car == null ? null : t.car.eval(f);
        t = t.cdr;
        if(tmp != null && !(tmp instanceof primnode))
            throw new SchemeError("jas-exception-add expects a ExceptAttr for arg #1");
        if(tmp != null && !(((primnode)tmp).val instanceof ExceptAttr))
            throw new SchemeError("jas-exception-add expects a ExceptAttr for arg #1");
        ExceptAttr arg0 = tmp == null ? null : (ExceptAttr)(ExceptAttr)((primnode)tmp).val;
        if(t == null)
            throw new SchemeError("jas-exception-add expects 2 arguments");
        tmp = t.car == null ? null : t.car.eval(f);
        t = t.cdr;
        if(tmp != null && !(tmp instanceof primnode))
            throw new SchemeError("jas-exception-add expects a CP for arg #2");
        if(tmp != null && !(((primnode)tmp).val instanceof CP))
        {
            throw new SchemeError("jas-exception-add expects a CP for arg #2");
        } else
        {
            CP arg1 = tmp == null ? null : (CP)(CP)((primnode)tmp).val;
            arg0.addException(arg1);
            return null;
        }
    }

    public String toString()
    {
        return "<#jas-exception-add#>";
    }
}
