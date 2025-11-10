// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   primnode.java

package scm;


// Referenced classes of package scm:
//            Obj, Env

class primnode
    implements Obj
{

    public Obj eval(Env e)
    {
        return this;
    }

    primnode(Object thing)
    {
        val = thing;
    }

    public String toString()
    {
        return val.toString();
    }

    Object val;
}
