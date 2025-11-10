// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NodeScrambler.java

package polyglot.visit;

import java.io.PrintStream;
import java.util.*;
import polyglot.ast.*;
import polyglot.util.CodeWriter;

// Referenced classes of package polyglot.visit:
//            NodeVisitor

public class NodeScrambler extends NodeVisitor
{
    public class FirstPass extends NodeVisitor
    {

        public NodeVisitor enter(Node n)
        {
            pairs.put(n, currentParents.clone());
            nodes.add(n);
            currentParents.add(n);
            return this;
        }

        public Node leave(Node old, Node n, NodeVisitor v)
        {
            currentParents.remove(n);
            return n;
        }

        public FirstPass()
        {
        }
    }


    public NodeScrambler()
    {
        scrambled = false;
        fp = new FirstPass();
        pairs = new HashMap();
        nodes = new LinkedList();
        currentParents = new LinkedList();
        cw = new CodeWriter(System.err, 72);
        Random ran = new Random();
        seed = ran.nextLong();
        System.err.println("Using seed: " + seed);
        this.ran = new Random(seed);
    }

    public NodeScrambler(long seed)
    {
        scrambled = false;
        fp = new FirstPass();
        pairs = new HashMap();
        nodes = new LinkedList();
        currentParents = new LinkedList();
        cw = new CodeWriter(System.err, 72);
        this.seed = seed;
        ran = new Random(seed);
    }

    public long getSeed()
    {
        return seed;
    }

    public Node override(Node n)
    {
        if(coinFlip())
        {
            Node m = potentialScramble(n);
            if(m == null)
                return null;
            scrambled = true;
            try
            {
                System.err.println("Replacing:");
                n.dump(cw);
                cw.newline();
                cw.flush();
                System.err.println("With:");
                m.dump(cw);
                cw.newline();
                cw.flush();
            }
            catch(Exception e)
            {
                e.printStackTrace();
                return null;
            }
            return m;
        } else
        {
            return null;
        }
    }

    protected boolean coinFlip()
    {
        if(scrambled)
            return false;
        return ran.nextDouble() > 0.90000000000000002D;
    }

    protected Node potentialScramble(Node n)
    {
        Class required = polyglot.ast.Node.class;
        if(n instanceof SourceFile)
            return null;
        if(n instanceof Import)
            required = polyglot.ast.Import.class;
        else
        if(n instanceof TypeNode)
            required = polyglot.ast.TypeNode.class;
        else
        if(n instanceof ClassDecl)
            required = polyglot.ast.ClassDecl.class;
        else
        if(n instanceof ClassMember)
            required = polyglot.ast.ClassMember.class;
        else
        if(n instanceof Formal)
            required = polyglot.ast.Formal.class;
        else
        if(n instanceof Expr)
            required = polyglot.ast.Expr.class;
        else
        if(n instanceof Block)
            required = polyglot.ast.Block.class;
        else
        if(n instanceof Catch)
            required = polyglot.ast.Catch.class;
        else
        if(n instanceof LocalDecl)
            required = polyglot.ast.LocalDecl.class;
        else
        if(n instanceof Stmt)
            required = polyglot.ast.Stmt.class;
        LinkedList parents = (LinkedList)pairs.get(n);
        for(Iterator iter1 = nodes.iterator(); iter1.hasNext();)
        {
            Node m = (Node)iter1.next();
            if(required.isAssignableFrom(m.getClass()))
            {
                boolean isParent = false;
                Iterator iter2 = parents.iterator();
                do
                {
                    if(!iter2.hasNext())
                        break;
                    if(m == iter2.next())
                        isParent = true;
                } while(true);
                if(!isParent && m != n)
                    return m;
            }
        }

        return null;
    }

    public FirstPass fp;
    protected HashMap pairs;
    protected LinkedList nodes;
    protected LinkedList currentParents;
    protected long seed;
    protected Random ran;
    protected boolean scrambled;
    protected CodeWriter cw;
}
