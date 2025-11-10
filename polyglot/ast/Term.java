// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Term.java

package polyglot.ast;

import java.util.List;
import polyglot.util.SubtypeSet;
import polyglot.visit.CFGBuilder;

// Referenced classes of package polyglot.ast:
//            Node

public interface Term
    extends Node
{

    public abstract Term entry();

    public abstract List acceptCFG(CFGBuilder cfgbuilder, List list);

    public abstract boolean reachable();

    public abstract Term reachable(boolean flag);

    public abstract SubtypeSet exceptions();

    public abstract Term exceptions(SubtypeSet subtypeset);
}
