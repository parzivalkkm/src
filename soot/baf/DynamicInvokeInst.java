// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DynamicInvokeInst.java

package soot.baf;

import java.util.List;
import soot.SootMethodRef;

// Referenced classes of package soot.baf:
//            MethodArgInst

public interface DynamicInvokeInst
    extends MethodArgInst
{

    public abstract SootMethodRef getBootstrapMethodRef();

    public abstract List getBootstrapArgs();

    public abstract int getHandleTag();
}
