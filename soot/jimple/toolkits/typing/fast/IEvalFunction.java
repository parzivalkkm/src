// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IEvalFunction.java

package soot.jimple.toolkits.typing.fast;

import java.util.Collection;
import soot.Value;
import soot.jimple.Stmt;

// Referenced classes of package soot.jimple.toolkits.typing.fast:
//            Typing

public interface IEvalFunction
{

    public abstract Collection eval(Typing typing, Value value, Stmt stmt);
}
