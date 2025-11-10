// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldArgInst.java

package soot.baf;

import soot.SootField;
import soot.SootFieldRef;

// Referenced classes of package soot.baf:
//            Inst

public interface FieldArgInst
    extends Inst
{

    public abstract SootFieldRef getFieldRef();

    public abstract SootField getField();
}
