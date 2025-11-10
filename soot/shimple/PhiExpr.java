// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PhiExpr.java

package soot.shimple;

import java.util.List;
import soot.Unit;
import soot.Value;
import soot.toolkits.graph.Block;
import soot.toolkits.scalar.ValueUnitPair;

// Referenced classes of package soot.shimple:
//            ShimpleExpr

public interface PhiExpr
    extends ShimpleExpr
{

    public abstract List getArgs();

    public abstract List getValues();

    public abstract List getPreds();

    public abstract int getArgCount();

    public abstract ValueUnitPair getArgBox(int i);

    public abstract Value getValue(int i);

    public abstract Unit getPred(int i);

    public abstract int getArgIndex(Unit unit);

    public abstract ValueUnitPair getArgBox(Unit unit);

    public abstract Value getValue(Unit unit);

    public abstract int getArgIndex(Block block);

    public abstract ValueUnitPair getArgBox(Block block);

    public abstract Value getValue(Block block);

    public abstract boolean setArg(int i, Value value, Unit unit);

    public abstract boolean setArg(int i, Value value, Block block);

    public abstract boolean setValue(int i, Value value);

    public abstract boolean setValue(Unit unit, Value value);

    public abstract boolean setValue(Block block, Value value);

    public abstract boolean setPred(int i, Unit unit);

    public abstract boolean setPred(int i, Block block);

    public abstract boolean removeArg(int i);

    public abstract boolean removeArg(Unit unit);

    public abstract boolean removeArg(Block block);

    public abstract boolean removeArg(ValueUnitPair valueunitpair);

    public abstract boolean addArg(Value value, Block block);

    public abstract boolean addArg(Value value, Unit unit);

    public abstract void setBlockId(int i);

    public abstract int getBlockId();
}
