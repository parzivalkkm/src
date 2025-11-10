// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InsnProcedure.java

package scm;

import jas.*;

// Referenced classes of package scm:
//            Procedure, primnode, Selfrep, SchemeError, 
//            Obj, Cell, Env

class InsnProcedure extends Procedure
    implements Obj, RuntimeConstants
{

    Obj apply(Cell args, Env f)
        throws Exception
    {
        if(args == null)
            return new primnode(new Insn(opc));
        Obj t = args.car.eval(f);
        if(t instanceof Selfrep)
        {
            int val = (int)((Selfrep)t).num;
            return new primnode(new Insn(opc, val));
        }
        if(t instanceof primnode)
        {
            Object tprime = ((primnode)t).val;
            if(tprime instanceof CP)
                return new primnode(new Insn(opc, (CP)tprime));
            if(tprime instanceof Label)
                return new primnode(new Insn(opc, (Label)tprime));
        }
        throw new SchemeError((new StringBuilder()).append("Sorry, not yet implemented ").append(toString()).toString());
    }

    InsnProcedure(int opc)
    {
        this.opc = opc;
    }

    public String toString()
    {
        return (new StringBuilder()).append("<#insn ").append(opcNames[opc]).append("#>").toString();
    }

    int opc;
}
