// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LookupSwitchInst.java

package soot.baf;

import java.util.List;

// Referenced classes of package soot.baf:
//            SwitchInst

public interface LookupSwitchInst
    extends SwitchInst
{

    public abstract void setLookupValue(int i, int j);

    public abstract int getLookupValue(int i);

    public abstract List getLookupValues();

    public abstract void setLookupValues(List list);
}
