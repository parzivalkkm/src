// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Procedure.java

package scm;


// Referenced classes of package scm:
//            Procedure, Cell, Obj, Env

class Cons extends Procedure
    implements Obj
{

    Cons()
    {
    }

    Obj apply(Cell args, Env f)
        throws Exception
    {
        Obj ncar = args.car.eval(f);
        Obj ncdr = args.cdr.car.eval(f);
        return new Cell(ncar, (Cell)ncdr);
    }

    public String toString()
    {
        return "<#cons#>";
    }
}
