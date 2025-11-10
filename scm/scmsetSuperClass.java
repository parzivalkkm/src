// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AutoProcs.java

package scm;

import jas.CP;
import jas.ClassEnv;

// Referenced classes of package scm:
//            Procedure, SchemeError, primnode, Obj, 
//            Cell, Env

class scmsetSuperClass extends Procedure
    implements Obj
{

    scmsetSuperClass()
    {
    }

    Obj apply(Cell args, Env f)
        throws Exception
    {
        Cell t = args;
        if(t == null)
            throw new SchemeError("jas-class-setsuperclass expects 2 arguments");
        Obj tmp = t.car == null ? null : t.car.eval(f);
        t = t.cdr;
        if(tmp != null && !(tmp instanceof primnode))
            throw new SchemeError("jas-class-setsuperclass expects a ClassEnv for arg #1");
        if(tmp != null && !(((primnode)tmp).val instanceof ClassEnv))
            throw new SchemeError("jas-class-setsuperclass expects a ClassEnv for arg #1");
        ClassEnv arg0 = tmp == null ? null : (ClassEnv)(ClassEnv)((primnode)tmp).val;
        if(t == null)
            throw new SchemeError("jas-class-setsuperclass expects 2 arguments");
        tmp = t.car == null ? null : t.car.eval(f);
        t = t.cdr;
        if(tmp != null && !(tmp instanceof primnode))
            throw new SchemeError("jas-class-setsuperclass expects a CP for arg #2");
        if(tmp != null && !(((primnode)tmp).val instanceof CP))
        {
            throw new SchemeError("jas-class-setsuperclass expects a CP for arg #2");
        } else
        {
            CP arg1 = tmp == null ? null : (CP)(CP)((primnode)tmp).val;
            arg0.setSuperClass(arg1);
            return null;
        }
    }

    public String toString()
    {
        return "<#jas-class-setsuperclass#>";
    }
}
