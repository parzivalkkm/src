// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Disamb.java

package polyglot.ast;

import polyglot.types.SemanticException;
import polyglot.util.Position;
import polyglot.visit.ContextVisitor;

// Referenced classes of package polyglot.ast:
//            Ambiguous, Prefix, Node

public interface Disamb
{

    public abstract Node disambiguate(Ambiguous ambiguous, ContextVisitor contextvisitor, Position position, Prefix prefix, String s)
        throws SemanticException;
}
