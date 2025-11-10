// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ITypingStrategy.java

package soot.jimple.toolkits.typing.fast;

import java.util.List;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.typing.fast:
//            Typing, IHierarchy

public interface ITypingStrategy
{

    public abstract Typing createTyping(Chain chain);

    public abstract Typing createTyping(Typing typing);

    public abstract void minimize(List list, IHierarchy ihierarchy);

    public abstract void finalizeTypes(Typing typing);
}
