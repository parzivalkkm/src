// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SourceCollection_c.java

package polyglot.ext.jl.ast;

import java.util.Iterator;
import java.util.List;
import polyglot.ast.*;
import polyglot.util.*;
import polyglot.visit.NodeVisitor;
import polyglot.visit.PrettyPrinter;

// Referenced classes of package polyglot.ext.jl.ast:
//            Node_c

public class SourceCollection_c extends Node_c
    implements SourceCollection
{

    public SourceCollection_c(Position pos, List sources)
    {
        super(pos);
        this.sources = TypedList.copyAndCheck(sources, polyglot.ast.SourceFile.class, true);
    }

    public String toString()
    {
        return sources.toString();
    }

    public List sources()
    {
        return sources;
    }

    public SourceCollection sources(List sources)
    {
        SourceCollection_c n = (SourceCollection_c)copy();
        n.sources = TypedList.copyAndCheck(sources, polyglot.ast.SourceFile.class, true);
        return n;
    }

    protected SourceCollection_c reconstruct(List sources)
    {
        if(!CollectionUtil.equals(sources, this.sources))
        {
            SourceCollection_c n = (SourceCollection_c)copy();
            n.sources = TypedList.copyAndCheck(sources, polyglot.ast.SourceFile.class, true);
            return n;
        } else
        {
            return this;
        }
    }

    public Node visitChildren(NodeVisitor v)
    {
        List sources = visitList(this.sources, v);
        return reconstruct(sources);
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        for(Iterator i = sources.iterator(); i.hasNext(); w.newline(0))
        {
            SourceFile s = (SourceFile)i.next();
            print(s, w, tr);
        }

    }

    protected List sources;
}
