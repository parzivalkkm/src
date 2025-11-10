// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FlattenVisitor.java

package polyglot.visit;

import java.util.LinkedList;
import java.util.List;
import polyglot.ast.*;
import polyglot.types.Flags;
import polyglot.types.TypeSystem;

// Referenced classes of package polyglot.visit:
//            NodeVisitor

public class FlattenVisitor extends NodeVisitor
{

    public FlattenVisitor(TypeSystem ts, NodeFactory nf)
    {
        noFlatten = null;
        this.ts = ts;
        this.nf = nf;
        stack = new LinkedList();
    }

    public Node override(Node n)
    {
        if((n instanceof FieldDecl) || (n instanceof ConstructorCall))
            return n;
        else
            return null;
    }

    protected static String newID()
    {
        return "flat$$$" + count++;
    }

    public NodeVisitor enter(Node n)
    {
        if(n instanceof Block)
            stack.addFirst(new LinkedList());
        if(n instanceof Eval)
        {
            Eval s = (Eval)n;
            noFlatten = s.expr();
        }
        return this;
    }

    public Node leave(Node old, Node n, NodeVisitor v)
    {
        if(n == noFlatten)
        {
            noFlatten = null;
            return n;
        }
        if(n instanceof Block)
        {
            List l = (List)stack.removeFirst();
            return ((Block)n).statements(l);
        }
        if((n instanceof Stmt) && !(n instanceof LocalDecl))
        {
            List l = (List)stack.getFirst();
            l.add(n);
            return n;
        }
        if((n instanceof Expr) && !(n instanceof Lit) && !(n instanceof Special) && !(n instanceof Local))
        {
            Expr e = (Expr)n;
            if(e instanceof Assign)
            {
                return n;
            } else
            {
                String name = newID();
                LocalDecl def = nf.LocalDecl(e.position(), Flags.FINAL, nf.CanonicalTypeNode(e.position(), e.type()), name, e);
                def = def.localInstance(ts.localInstance(e.position(), Flags.FINAL, e.type(), name));
                List l = (List)stack.getFirst();
                l.add(def);
                Local use = nf.Local(e.position(), name);
                use = (Local)use.type(e.type());
                use = use.localInstance(ts.localInstance(e.position(), Flags.FINAL, e.type(), name));
                return use;
            }
        } else
        {
            return n;
        }
    }

    protected TypeSystem ts;
    protected NodeFactory nf;
    protected LinkedList stack;
    static int count = 0;
    protected Node noFlatten;

}
