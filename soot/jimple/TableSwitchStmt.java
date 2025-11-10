// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TableSwitchStmt.java

package soot.jimple;

import java.util.List;

// Referenced classes of package soot.jimple:
//            SwitchStmt

public interface TableSwitchStmt
    extends SwitchStmt
{

    public abstract void setLowIndex(int i);

    public abstract void setHighIndex(int i);

    public abstract int getLowIndex();

    public abstract int getHighIndex();

    public abstract void setTargets(List list);
}
