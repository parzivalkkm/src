// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EnterMonitorStmt.java

package soot.jimple;

import soot.Value;
import soot.ValueBox;

// Referenced classes of package soot.jimple:
//            MonitorStmt

public interface EnterMonitorStmt
    extends MonitorStmt
{

    public abstract Value getOp();

    public abstract void setOp(Value value);

    public abstract ValueBox getOpBox();
}
