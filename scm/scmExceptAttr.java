// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AutoTypes.java

package scm;

import jas.ExceptAttr;

// Referenced classes of package scm:
//            Procedure, primnode, Obj, Cell, 
//            Env

class scmExceptAttr extends Procedure
    implements Obj
{

    scmExceptAttr()
    {
    }

    Obj apply(Cell args, Env f)
        throws Exception
    {
        Cell t = args;
        return new primnode(new ExceptAttr());
    }

    public String toString()
    {
        return "<#make-exception#>";
    }
}
