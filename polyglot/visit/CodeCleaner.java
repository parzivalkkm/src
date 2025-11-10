// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CodeCleaner.java

package polyglot.visit;

import java.util.*;
import polyglot.ast.*;

// Referenced classes of package polyglot.visit:
//            NodeVisitor, AlphaRenamer

public class CodeCleaner extends NodeVisitor
{

    public CodeCleaner(NodeFactory nf)
    {
        this.nf = nf;
        alphaRen = new AlphaRenamer(nf);
    }

    public Node leave(Node old, Node n, NodeVisitor v)
    {
        if(!(n instanceof Block) && !(n instanceof Labeled))
            return n;
        if(n instanceof Labeled)
        {
            Labeled l = (Labeled)n;
            if(!(l.statement() instanceof Block))
                return n;
            Block b = (Block)l.statement();
            if(b.statements().size() != 1)
            {
                if(labelRefs(b).contains(l.label()))
                    return n;
                else
                    return nf.Block(b.position(), clean(flattenBlock(b)));
            } else
            {
                b = (Block)b.visit(alphaRen);
                return nf.Labeled(l.position(), l.label(), (Stmt)b.statements().get(0));
            }
        }
        Block b = (Block)n;
        List stmtList = clean(flattenBlock(b));
        if(b instanceof SwitchBlock)
            return nf.SwitchBlock(b.position(), stmtList);
        else
            return nf.Block(b.position(), stmtList);
    }

    protected List flattenBlock(Block b)
    {
        List stmtList = new LinkedList();
        for(Iterator it = b.statements().iterator(); it.hasNext();)
        {
            Stmt stmt = (Stmt)it.next();
            if(stmt instanceof Block)
            {
                stmt = (Stmt)stmt.visit(alphaRen);
                stmtList.addAll(((Block)stmt).statements());
            } else
            {
                stmtList.add(stmt);
            }
        }

        return stmtList;
    }

    protected List clean(List l)
    {
        List stmtList = new LinkedList();
        for(Iterator it = l.iterator(); it.hasNext();)
        {
            Stmt stmt = (Stmt)it.next();
            stmtList.add(stmt);
            if((stmt instanceof Branch) || (stmt instanceof Return) || (stmt instanceof Throw))
                return stmtList;
        }

        return l;
    }

    protected Set labelRefs(Block b)
    {
        final Set result = new HashSet();
        b.visit(new NodeVisitor() {

            public Node leave(Node old, Node n, NodeVisitor v)
            {
                if(n instanceof Branch)
                    result.add(((Branch)n).label());
                return n;
            }

        }
);
        return result;
    }

    protected NodeFactory nf;
    protected AlphaRenamer alphaRen;
}
