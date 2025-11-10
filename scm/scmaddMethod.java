// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AutoProcs.java

package scm;

import jas.*;

// Referenced classes of package scm:
//            Procedure, SchemeError, primnode, Selfrep, 
//            Obj, Cell, Env

class scmaddMethod extends Procedure
    implements Obj
{

    scmaddMethod()
    {
    }

    Obj apply(Cell args, Env f)
        throws Exception
    {
        Cell t = args;
        if(t == null)
            throw new SchemeError("jas-class-addmethod expects 6 arguments");
        Obj tmp = t.car == null ? null : t.car.eval(f);
        t = t.cdr;
        if(tmp != null && !(tmp instanceof primnode))
            throw new SchemeError("jas-class-addmethod expects a ClassEnv for arg #1");
        if(tmp != null && !(((primnode)tmp).val instanceof ClassEnv))
            throw new SchemeError("jas-class-addmethod expects a ClassEnv for arg #1");
        ClassEnv arg0 = tmp == null ? null : (ClassEnv)(ClassEnv)((primnode)tmp).val;
        if(t == null)
            throw new SchemeError("jas-class-addmethod expects 6 arguments");
        tmp = t.car == null ? null : t.car.eval(f);
        t = t.cdr;
        if(!(tmp instanceof Selfrep))
            throw new SchemeError("jas-class-addmethod expects a number for arg #2");
        short arg1 = (short)(int)((Selfrep)tmp).num;
        if(t == null)
            throw new SchemeError("jas-class-addmethod expects 6 arguments");
        tmp = t.car == null ? null : t.car.eval(f);
        t = t.cdr;
        if(tmp != null && !(tmp instanceof Selfrep))
            throw new SchemeError("jas-class-addmethod expects a String for arg #3");
        String arg2 = tmp == null ? null : ((Selfrep)tmp).val;
        if(t == null)
            throw new SchemeError("jas-class-addmethod expects 6 arguments");
        tmp = t.car == null ? null : t.car.eval(f);
        t = t.cdr;
        if(tmp != null && !(tmp instanceof Selfrep))
            throw new SchemeError("jas-class-addmethod expects a String for arg #4");
        String arg3 = tmp == null ? null : ((Selfrep)tmp).val;
        if(t == null)
            throw new SchemeError("jas-class-addmethod expects 6 arguments");
        tmp = t.car == null ? null : t.car.eval(f);
        t = t.cdr;
        if(tmp != null && !(tmp instanceof primnode))
            throw new SchemeError("jas-class-addmethod expects a CodeAttr for arg #5");
        if(tmp != null && !(((primnode)tmp).val instanceof CodeAttr))
            throw new SchemeError("jas-class-addmethod expects a CodeAttr for arg #5");
        CodeAttr arg4 = tmp == null ? null : (CodeAttr)(CodeAttr)((primnode)tmp).val;
        if(t == null)
            throw new SchemeError("jas-class-addmethod expects 6 arguments");
        tmp = t.car == null ? null : t.car.eval(f);
        t = t.cdr;
        if(tmp != null && !(tmp instanceof primnode))
            throw new SchemeError("jas-class-addmethod expects a ExceptAttr for arg #6");
        if(tmp != null && !(((primnode)tmp).val instanceof ExceptAttr))
        {
            throw new SchemeError("jas-class-addmethod expects a ExceptAttr for arg #6");
        } else
        {
            ExceptAttr arg5 = tmp == null ? null : (ExceptAttr)(ExceptAttr)((primnode)tmp).val;
            arg0.addMethod(arg1, arg2, arg3, arg4, arg5);
            return null;
        }
    }

    public String toString()
    {
        return "<#jas-class-addmethod#>";
    }
}
