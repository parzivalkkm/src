// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ThrowAnalysis.java

package soot.toolkits.exceptions;

import soot.Unit;
import soot.baf.ThrowInst;
import soot.jimple.ThrowStmt;

// Referenced classes of package soot.toolkits.exceptions:
//            ThrowableSet

public interface ThrowAnalysis
{

    public abstract ThrowableSet mightThrow(Unit unit);

    public abstract ThrowableSet mightThrowExplicitly(ThrowInst throwinst);

    public abstract ThrowableSet mightThrowExplicitly(ThrowStmt throwstmt);

    public abstract ThrowableSet mightThrowImplicitly(ThrowInst throwinst);

    public abstract ThrowableSet mightThrowImplicitly(ThrowStmt throwstmt);
}
