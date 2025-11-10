// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Obj.java

package scm;


// Referenced classes of package scm:
//            Env

interface Obj
{

    public abstract Obj eval(Env env)
        throws Exception;
}
