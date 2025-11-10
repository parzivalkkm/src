// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AutoTypes.java

package scm;

import jas.CP;
import jas.InvokeinterfaceInsn;

// Referenced classes of package scm:
//            Procedure, SchemeError, primnode, Selfrep, 
//            Obj, Cell, Env

class scmInvokeinterfaceInsn extends Procedure
    implements Obj
{

    scmInvokeinterfaceInsn()
    {
    }

    Obj apply(Cell args, Env f)
        throws Exception
    {
        Cell t = args;
        if(t == null)
            throw new SchemeError("invokeinterface expects 2 arguments");
        Obj tmp = t.car == null ? null : t.car.eval(f);
        t = t.cdr;
        if(tmp != null && !(tmp instanceof primnode))
            throw new SchemeError("invokeinterface expects a CP for arg #1");
        if(tmp != null && !(((primnode)tmp).val instanceof CP))
            throw new SchemeError("invokeinterface expects a CP for arg #1");
        CP arg0 = tmp == null ? null : (CP)(CP)((primnode)tmp).val;
        if(t == null)
            throw new SchemeError("invokeinterface expects 2 arguments");
        tmp = t.car == null ? null : t.car.eval(f);
        t = t.cdr;
        if(!(tmp instanceof Selfrep))
        {
            throw new SchemeError("invokeinterface expects a number for arg #2");
        } else
        {
            int arg1 = (int)Math.round(((Selfrep)tmp).num);
            return new primnode(new InvokeinterfaceInsn(arg0, arg1));
        }
    }

    public String toString()
    {
        return "<#invokeinterface#>";
    }
}
