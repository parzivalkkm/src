// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Procedure.java

package scm;


// Referenced classes of package scm:
//            Procedure, Selfrep, Obj, Cell, 
//            Env

class Minus extends Procedure
    implements Obj
{

    Minus()
    {
    }

    Obj apply(Cell args, Env f)
        throws Exception
    {
        Obj l1 = args.car.eval(f);
        Obj l2 = args.cdr.car.eval(f);
        return new Selfrep(((Selfrep)l1).num - ((Selfrep)l2).num);
    }

    public String toString()
    {
        return "<#minus#>";
    }
}
