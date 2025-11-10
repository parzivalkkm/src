// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AutoTypes.java

package scm;

import jas.*;

// Referenced classes of package scm:
//            Procedure, SchemeError, Selfrep, primnode, 
//            Obj, Cell, Env

class scmVar extends Procedure
    implements Obj
{

    scmVar()
    {
    }

    Obj apply(Cell args, Env f)
        throws Exception
    {
        Cell t = args;
        if(t == null)
            throw new SchemeError("make-field expects 4 arguments");
        Obj tmp = t.car == null ? null : t.car.eval(f);
        t = t.cdr;
        if(!(tmp instanceof Selfrep))
            throw new SchemeError("make-field expects a number for arg #1");
        short arg0 = (short)(int)Math.round(((Selfrep)tmp).num);
        if(t == null)
            throw new SchemeError("make-field expects 4 arguments");
        tmp = t.car == null ? null : t.car.eval(f);
        t = t.cdr;
        if(tmp != null && !(tmp instanceof primnode))
            throw new SchemeError("make-field expects a CP for arg #2");
        if(tmp != null && !(((primnode)tmp).val instanceof CP))
            throw new SchemeError("make-field expects a CP for arg #2");
        CP arg1 = tmp == null ? null : (CP)(CP)((primnode)tmp).val;
        if(t == null)
            throw new SchemeError("make-field expects 4 arguments");
        tmp = t.car == null ? null : t.car.eval(f);
        t = t.cdr;
        if(tmp != null && !(tmp instanceof primnode))
            throw new SchemeError("make-field expects a CP for arg #3");
        if(tmp != null && !(((primnode)tmp).val instanceof CP))
            throw new SchemeError("make-field expects a CP for arg #3");
        CP arg2 = tmp == null ? null : (CP)(CP)((primnode)tmp).val;
        if(t == null)
            throw new SchemeError("make-field expects 4 arguments");
        tmp = t.car == null ? null : t.car.eval(f);
        t = t.cdr;
        if(tmp != null && !(tmp instanceof primnode))
            throw new SchemeError("make-field expects a ConstAttr for arg #4");
        if(tmp != null && !(((primnode)tmp).val instanceof ConstAttr))
        {
            throw new SchemeError("make-field expects a ConstAttr for arg #4");
        } else
        {
            ConstAttr arg3 = tmp == null ? null : (ConstAttr)(ConstAttr)((primnode)tmp).val;
            return new primnode(new Var(arg0, arg1, arg2, arg3));
        }
    }

    public String toString()
    {
        return "<#make-field#>";
    }
}
