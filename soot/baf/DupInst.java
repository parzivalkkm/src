// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DupInst.java

package soot.baf;

import java.util.List;

// Referenced classes of package soot.baf:
//            Inst

public interface DupInst
    extends Inst
{

    public abstract List getOpTypes();

    public abstract List getUnderTypes();
}
