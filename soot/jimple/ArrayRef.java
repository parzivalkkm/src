// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayRef.java

package soot.jimple;

import soot.*;
import soot.util.Switch;

// Referenced classes of package soot.jimple:
//            ConcreteRef

public interface ArrayRef
    extends ConcreteRef
{

    public abstract Value getBase();

    public abstract void setBase(Local local);

    public abstract ValueBox getBaseBox();

    public abstract Value getIndex();

    public abstract void setIndex(Value value);

    public abstract ValueBox getIndexBox();

    public abstract Type getType();

    public abstract void apply(Switch switch1);
}
