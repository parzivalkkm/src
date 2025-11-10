// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LookupSwitchStmt.java

package soot.jimple;

import java.util.List;
import soot.Unit;

// Referenced classes of package soot.jimple:
//            SwitchStmt

public interface LookupSwitchStmt
    extends SwitchStmt
{

    public abstract void setLookupValues(List list);

    public abstract void setLookupValue(int i, int j);

    public abstract int getLookupValue(int i);

    public abstract List getLookupValues();

    public abstract int getTargetCount();

    public abstract void setTargets(Unit aunit[]);
}
