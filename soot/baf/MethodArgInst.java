// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodArgInst.java

package soot.baf;

import soot.SootMethod;
import soot.SootMethodRef;

// Referenced classes of package soot.baf:
//            Inst

public interface MethodArgInst
    extends Inst
{

    public abstract SootMethodRef getMethodRef();

    public abstract SootMethod getMethod();
}
