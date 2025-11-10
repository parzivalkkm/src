// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AutoTypes.java

package scm;

import jas.*;

// Referenced classes of package scm:
//            Procedure, SchemeError, primnode, Obj, 
//            Cell, Env

class scmCatchEntry extends Procedure
    implements Obj
{

    scmCatchEntry()
    {
    }

    Obj apply(Cell args, Env f)
        throws Exception
    {
        Cell t = args;
        if(t == null)
            throw new SchemeError("make-catch-entry expects 4 arguments");
        Obj tmp = t.car == null ? null : t.car.eval(f);
        t = t.cdr;
        if(tmp != null && !(tmp instanceof primnode))
            throw new SchemeError("make-catch-entry expects a Label for arg #1");
        if(tmp != null && !(((primnode)tmp).val instanceof Label))
            throw new SchemeError("make-catch-entry expects a Label for arg #1");
        Label arg0 = tmp == null ? null : (Label)(Label)((primnode)tmp).val;
        if(t == null)
            throw new SchemeError("make-catch-entry expects 4 arguments");
        tmp = t.car == null ? null : t.car.eval(f);
        t = t.cdr;
        if(tmp != null && !(tmp instanceof primnode))
            throw new SchemeError("make-catch-entry expects a Label for arg #2");
        if(tmp != null && !(((primnode)tmp).val instanceof Label))
            throw new SchemeError("make-catch-entry expects a Label for arg #2");
        Label arg1 = tmp == null ? null : (Label)(Label)((primnode)tmp).val;
        if(t == null)
            throw new SchemeError("make-catch-entry expects 4 arguments");
        tmp = t.car == null ? null : t.car.eval(f);
        t = t.cdr;
        if(tmp != null && !(tmp instanceof primnode))
            throw new SchemeError("make-catch-entry expects a Label for arg #3");
        if(tmp != null && !(((primnode)tmp).val instanceof Label))
            throw new SchemeError("make-catch-entry expects a Label for arg #3");
        Label arg2 = tmp == null ? null : (Label)(Label)((primnode)tmp).val;
        if(t == null)
            throw new SchemeError("make-catch-entry expects 4 arguments");
        tmp = t.car == null ? null : t.car.eval(f);
        t = t.cdr;
        if(tmp != null && !(tmp instanceof primnode))
            throw new SchemeError("make-catch-entry expects a CP for arg #4");
        if(tmp != null && !(((primnode)tmp).val instanceof CP))
        {
            throw new SchemeError("make-catch-entry expects a CP for arg #4");
        } else
        {
            CP arg3 = tmp == null ? null : (CP)(CP)((primnode)tmp).val;
            return new primnode(new CatchEntry(arg0, arg1, arg2, arg3));
        }
    }

    public String toString()
    {
        return "<#make-catch-entry#>";
    }
}
