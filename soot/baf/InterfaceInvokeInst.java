// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InterfaceInvokeInst.java

package soot.baf;


// Referenced classes of package soot.baf:
//            MethodArgInst

public interface InterfaceInvokeInst
    extends MethodArgInst
{

    public abstract int getArgCount();

    public abstract void setArgCount(int i);
}
