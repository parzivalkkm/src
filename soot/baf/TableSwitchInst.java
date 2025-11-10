// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TableSwitchInst.java

package soot.baf;


// Referenced classes of package soot.baf:
//            SwitchInst

public interface TableSwitchInst
    extends SwitchInst
{

    public abstract int getLowIndex();

    public abstract void setLowIndex(int i);

    public abstract int getHighIndex();

    public abstract void setHighIndex(int i);
}
