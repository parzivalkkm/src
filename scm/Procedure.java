// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Procedure.java

package scm;


// Referenced classes of package scm:
//            Cell, SchemeError, Obj, Env

class Procedure
    implements Obj
{

    Procedure()
    {
    }

    Env extendargs(Cell args, Env f)
        throws Exception
    {
        Cell params = null;
        Cell tail = null;
        for(; args != null; args = args.cdr)
        {
            Obj now = args.car;
            if(now != null)
                now = now.eval(f);
            if(tail != null)
            {
                tail.cdr = new Cell(now, null);
                tail = tail.cdr;
            } else
            {
                params = new Cell(now, params);
                tail = params;
            }
        }

        return procenv.extendenv(formals, params);
    }

    Obj apply(Cell args, Env f)
        throws Exception
    {
        Env newEnv = extendargs(args, f);
        Cell expr = body;
        Obj ret = null;
        for(; expr != null; expr = expr.cdr)
        {
            ret = expr.car;
            if(ret != null)
                ret = ret.eval(newEnv);
        }

        return ret;
    }

    public Obj eval(Env e)
    {
        throw new SchemeError("Cant eval procedures directly");
    }

    public String toString()
    {
        return (new StringBuilder()).append("<lambda generated> ").append(body).toString();
    }

    Cell body;
    Cell formals;
    Env procenv;
}
