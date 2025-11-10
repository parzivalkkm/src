// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AutoProcs.java

package scm;

import jas.CodeAttr;
import jas.Insn;

// Referenced classes of package scm:
//            Procedure, SchemeError, primnode, Obj, 
//            Cell, Env

class scmaddInsn extends Procedure
    implements Obj
{

    scmaddInsn()
    {
    }

    Obj apply(Cell args, Env f)
        throws Exception
    {
        Cell t = args;
        if(t == null)
            throw new SchemeError("jas-code-addinsn expects 2 arguments");
        Obj tmp = t.car == null ? null : t.car.eval(f);
        t = t.cdr;
        if(tmp != null && !(tmp instanceof primnode))
            throw new SchemeError("jas-code-addinsn expects a CodeAttr for arg #1");
        if(tmp != null && !(((primnode)tmp).val instanceof CodeAttr))
            throw new SchemeError("jas-code-addinsn expects a CodeAttr for arg #1");
        CodeAttr arg0 = tmp == null ? null : (CodeAttr)(CodeAttr)((primnode)tmp).val;
        if(t == null)
            throw new SchemeError("jas-code-addinsn expects 2 arguments");
        tmp = t.car == null ? null : t.car.eval(f);
        t = t.cdr;
        if(tmp != null && !(tmp instanceof primnode))
            throw new SchemeError("jas-code-addinsn expects a Insn for arg #2");
        if(tmp != null && !(((primnode)tmp).val instanceof Insn))
        {
            throw new SchemeError("jas-code-addinsn expects a Insn for arg #2");
        } else
        {
            Insn arg1 = tmp == null ? null : (Insn)(Insn)((primnode)tmp).val;
            arg0.addInsn(arg1);
            return null;
        }
    }

    public String toString()
    {
        return "<#jas-code-addinsn#>";
    }
}
