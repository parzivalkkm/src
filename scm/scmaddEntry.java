// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AutoProcs.java

package scm;

import jas.CatchEntry;
import jas.Catchtable;

// Referenced classes of package scm:
//            Procedure, SchemeError, primnode, Obj, 
//            Cell, Env

class scmaddEntry extends Procedure
    implements Obj
{

    scmaddEntry()
    {
    }

    Obj apply(Cell args, Env f)
        throws Exception
    {
        Cell t = args;
        if(t == null)
            throw new SchemeError("jas-add-catch-entry expects 2 arguments");
        Obj tmp = t.car == null ? null : t.car.eval(f);
        t = t.cdr;
        if(tmp != null && !(tmp instanceof primnode))
            throw new SchemeError("jas-add-catch-entry expects a Catchtable for arg #1");
        if(tmp != null && !(((primnode)tmp).val instanceof Catchtable))
            throw new SchemeError("jas-add-catch-entry expects a Catchtable for arg #1");
        Catchtable arg0 = tmp == null ? null : (Catchtable)(Catchtable)((primnode)tmp).val;
        if(t == null)
            throw new SchemeError("jas-add-catch-entry expects 2 arguments");
        tmp = t.car == null ? null : t.car.eval(f);
        t = t.cdr;
        if(tmp != null && !(tmp instanceof primnode))
            throw new SchemeError("jas-add-catch-entry expects a CatchEntry for arg #2");
        if(tmp != null && !(((primnode)tmp).val instanceof CatchEntry))
        {
            throw new SchemeError("jas-add-catch-entry expects a CatchEntry for arg #2");
        } else
        {
            CatchEntry arg1 = tmp == null ? null : (CatchEntry)(CatchEntry)((primnode)tmp).val;
            arg0.addEntry(arg1);
            return null;
        }
    }

    public String toString()
    {
        return "<#jas-add-catch-entry#>";
    }
}
