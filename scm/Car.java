// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Procedure.java

package scm;


// Referenced classes of package scm:
//            Procedure, Cell, Obj, Env

class Car extends Procedure
    implements Obj
{

    Car()
    {
    }

    Obj apply(Cell args, Env f)
        throws Exception
    {
        Cell tmp = (Cell)args.car.eval(f);
        return tmp.car;
    }

    public String toString()
    {
        return "<#car#>";
    }
}
