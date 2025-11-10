// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Lambda.java

package scm;


// Referenced classes of package scm:
//            Procedure, SchemeError, Cell, Obj, 
//            Env

class Lambda extends Procedure
    implements Obj
{

    Lambda()
    {
    }

    Obj apply(Cell args, Env f)
        throws Exception
    {
        Procedure ret = new Procedure();
        if(args == null)
        {
            throw new SchemeError("null args to Lambda");
        } else
        {
            ret.formals = (Cell)args.car;
            ret.body = args.cdr;
            ret.procenv = f;
            return ret;
        }
    }

    public String toString()
    {
        return "<#Lambda#>";
    }
}
