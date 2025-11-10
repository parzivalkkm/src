// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Procedure.java

package scm;


// Referenced classes of package scm:
//            Procedure, Selfrep, Obj, Cell, 
//            Env

class StringP extends Procedure
    implements Obj
{

    StringP()
    {
    }

    Obj apply(Cell args, Env f)
        throws Exception
    {
        if(args == null)
            return null;
        Obj target = args.car;
        if(target != null)
            target = target.eval(f);
        if(target == null)
            return null;
        if((target instanceof Selfrep) && ((Selfrep)target).val != null)
            return target;
        else
            return null;
    }

    public String toString()
    {
        return "<#string?#>";
    }
}
