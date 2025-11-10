// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AlphaRenamer.java

package polyglot.visit;

import java.util.*;
import polyglot.ast.*;
import polyglot.util.InternalCompilerError;
import polyglot.util.UniqueID;

// Referenced classes of package polyglot.visit:
//            NodeVisitor

public class AlphaRenamer extends NodeVisitor
{

    public AlphaRenamer(NodeFactory nf)
    {
        this.nf = nf;
        setStack = new Stack();
        setStack.push(new HashSet());
        renamingMap = new HashMap();
        freshVars = new HashSet();
    }

    public NodeVisitor enter(Node n)
    {
        if(n instanceof Block)
            setStack.push(new HashSet());
        if(n instanceof LocalDecl)
        {
            LocalDecl l = (LocalDecl)n;
            String name = l.name();
            if(!freshVars.contains(name))
            {
                String name_ = UniqueID.newID(name);
                freshVars.add(name_);
                ((Set)setStack.peek()).add(name);
                renamingMap.put(name, name_);
            }
        }
        return this;
    }

    public Node leave(Node old, Node n, NodeVisitor v)
    {
        if(n instanceof Block)
        {
            Set s = (Set)setStack.pop();
            renamingMap.keySet().removeAll(s);
            return n;
        }
        if(n instanceof Local)
        {
            Local l = (Local)n;
            String name = l.name();
            if(!renamingMap.containsKey(name))
                return n;
            else
                return l.name((String)renamingMap.get(name));
        }
        if(n instanceof LocalDecl)
        {
            LocalDecl l = (LocalDecl)n;
            String name = l.name();
            if(freshVars.contains(name))
                return n;
            if(!renamingMap.containsKey(name))
                throw new InternalCompilerError("Unexpected error encountered while alpha-renaming.");
            else
                return l.name((String)renamingMap.get(name));
        } else
        {
            return n;
        }
    }

    protected NodeFactory nf;
    protected Stack setStack;
    protected Map renamingMap;
    protected Set freshVars;
}
