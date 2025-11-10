// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AutoTypes.java

package scm;

import jas.ClassEnv;

// Referenced classes of package scm:
//            Procedure, primnode, Obj, Cell, 
//            Env

class scmClassEnv extends Procedure
    implements Obj
{

    scmClassEnv()
    {
    }

    Obj apply(Cell args, Env f)
        throws Exception
    {
        Cell t = args;
        return new primnode(new ClassEnv());
    }

    public String toString()
    {
        return "<#make-class-env#>";
    }
}
