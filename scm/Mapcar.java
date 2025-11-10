// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Procedure.java

package scm;


// Referenced classes of package scm:
//            Procedure, SchemeError, Cell, Obj, 
//            Env

class Mapcar extends Procedure
    implements Obj
{

    Mapcar()
    {
    }

    Obj apply(Cell args, Env f)
        throws Exception
    {
        Obj ftmp = args.car;
        if(ftmp != null)
            ftmp = ftmp.eval(f);
        if(ftmp == null)
            throw new SchemeError("null function for mapcar");
        if(!(ftmp instanceof Procedure))
            throw new SchemeError("expected a procedure for mapcar");
        Procedure fn = (Procedure)ftmp;
        Cell t = (Cell)(Cell)args.cdr.car.eval(f);
        Cell res = null;
        Cell tail = null;
        for(; t != null; t = t.cdr)
            if(tail == null)
            {
                res = new Cell(fn.apply(new Cell(t.car, null), f), null);
                tail = res;
            } else
            {
                tail.cdr = new Cell(fn.apply(new Cell(t.car, null), f), null);
            }

        return res;
    }
}
