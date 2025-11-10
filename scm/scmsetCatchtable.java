// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AutoProcs.java

package scm;

import jas.Catchtable;
import jas.CodeAttr;

// Referenced classes of package scm:
//            Procedure, SchemeError, primnode, Obj, 
//            Cell, Env

class scmsetCatchtable extends Procedure
    implements Obj
{

    scmsetCatchtable()
    {
    }

    Obj apply(Cell args, Env f)
        throws Exception
    {
        Cell t = args;
        if(t == null)
            throw new SchemeError("jas-set-catchtable expects 2 arguments");
        Obj tmp = t.car == null ? null : t.car.eval(f);
        t = t.cdr;
        if(tmp != null && !(tmp instanceof primnode))
            throw new SchemeError("jas-set-catchtable expects a CodeAttr for arg #1");
        if(tmp != null && !(((primnode)tmp).val instanceof CodeAttr))
            throw new SchemeError("jas-set-catchtable expects a CodeAttr for arg #1");
        CodeAttr arg0 = tmp == null ? null : (CodeAttr)(CodeAttr)((primnode)tmp).val;
        if(t == null)
            throw new SchemeError("jas-set-catchtable expects 2 arguments");
        tmp = t.car == null ? null : t.car.eval(f);
        t = t.cdr;
        if(tmp != null && !(tmp instanceof primnode))
            throw new SchemeError("jas-set-catchtable expects a Catchtable for arg #2");
        if(tmp != null && !(((primnode)tmp).val instanceof Catchtable))
        {
            throw new SchemeError("jas-set-catchtable expects a Catchtable for arg #2");
        } else
        {
            Catchtable arg1 = tmp == null ? null : (Catchtable)(Catchtable)((primnode)tmp).val;
            arg0.setCatchtable(arg1);
            return null;
        }
    }

    public String toString()
    {
        return "<#jas-set-catchtable#>";
    }
}
