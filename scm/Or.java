// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Procedure.java

package scm;


// Referenced classes of package scm:
//            Procedure, Selfrep, Obj, Cell, 
//            Env

class Or extends Procedure
    implements Obj
{

    Or()
    {
    }

    Obj apply(Cell args, Env f)
        throws Exception
    {
        Obj l1 = args.car.eval(f);
        Obj l2 = args.cdr.car.eval(f);
        return new Selfrep((int)Math.round(((Selfrep)l1).num) | (int)Math.round(((Selfrep)l2).num));
    }

    public String toString()
    {
        return "<#or#>";
    }
}
