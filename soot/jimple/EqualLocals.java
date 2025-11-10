// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EqualLocals.java

package soot.jimple;

import java.util.List;
import soot.Local;

// Referenced classes of package soot.jimple:
//            Stmt

public interface EqualLocals
{

    public abstract boolean isLocalEqualToAt(Local local, Local local1, Stmt stmt);

    public abstract List getCopiesAt(Stmt stmt);
}
