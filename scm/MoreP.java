// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Procedure.java

package scm;


// Referenced classes of package scm:
//            Procedure, SchemeError, Selfrep, Obj, 
//            Cell, Env

class MoreP extends Procedure
    implements Obj
{

    MoreP()
    {
    }

    Obj apply(Cell args, Env f)
        throws Exception
    {
        if(args == null)
            throw new SchemeError("> expects a pair of arguments");
        Obj target1 = args.car;
        if(target1 != null)
            target1 = target1.eval(f);
        args = args.cdr;
        Obj target2 = args.car;
        if(target2 != null)
            target2 = target2.eval(f);
        if(target1 == null || target2 == null)
            throw new SchemeError("> expects a pair of arguments");
        if(!(target1 instanceof Selfrep) || !(target2 instanceof Selfrep))
            throw new SchemeError("> expects a pair of numbers as args");
        if(((Selfrep)target1).num > ((Selfrep)target2).num)
            return target1;
        else
            return null;
    }

    public String toString()
    {
        return "<#>#>";
    }
}
