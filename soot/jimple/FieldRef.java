// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldRef.java

package soot.jimple;

import soot.SootField;
import soot.SootFieldRef;

// Referenced classes of package soot.jimple:
//            ConcreteRef

public interface FieldRef
    extends ConcreteRef
{

    public abstract SootFieldRef getFieldRef();

    public abstract void setFieldRef(SootFieldRef sootfieldref);

    public abstract SootField getField();
}
