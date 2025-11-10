// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Node.java

package polyglot.ast;

import java.util.List;
import polyglot.types.Type;
import polyglot.util.*;
import polyglot.visit.AscriptionVisitor;
import polyglot.visit.NodeVisitor;

// Referenced classes of package polyglot.ast:
//            JL, Ext, Expr

public interface Node
    extends JL, Copy
{

    public abstract Node del(JL jl);

    public abstract JL del();

    public abstract Node ext(Ext ext1);

    public abstract Ext ext();

    public abstract Node ext(int i, Ext ext1);

    public abstract Ext ext(int i);

    public abstract Position position();

    public abstract Node position(Position position1);

    public abstract Node visit(NodeVisitor nodevisitor);

    public abstract Node visitEdge(Node node, NodeVisitor nodevisitor);

    public abstract Node visitChild(Node node, NodeVisitor nodevisitor);

    public abstract List visitList(List list, NodeVisitor nodevisitor);

    public abstract Type childExpectedType(Expr expr, AscriptionVisitor ascriptionvisitor);

    public abstract void dump(CodeWriter codewriter);
}
