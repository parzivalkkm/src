// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SETNode.java

package soot.dava.internal.SET;

import java.io.PrintStream;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.G;
import soot.dava.DavaBody;
import soot.dava.internal.AST.ASTNode;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.toolkits.base.finders.*;
import soot.util.IterableSet;
import soot.util.UnmodifiableIterableSet;

// Referenced classes of package soot.dava.internal.SET:
//            SETNodeLabel

public abstract class SETNode
{

    public abstract IterableSet get_NaturalExits();

    public abstract ASTNode emit_AST();

    public abstract AugmentedStmt get_EntryStmt();

    protected abstract boolean resolve(SETNode setnode);

    public SETNode(IterableSet body)
    {
        this.body = body;
        parent = null;
        subBodies = new LinkedList();
        body2childChain = new HashMap();
        predecessors = new IterableSet();
        successors = new IterableSet();
    }

    public void add_SubBody(IterableSet body)
    {
        subBodies.add(body);
        body2childChain.put(body, new IterableSet());
    }

    public Map get_Body2ChildChain()
    {
        return body2childChain;
    }

    public List get_SubBodies()
    {
        return subBodies;
    }

    public IterableSet get_Body()
    {
        return body;
    }

    public SETNodeLabel get_Label()
    {
        return label;
    }

    public SETNode get_Parent()
    {
        return parent;
    }

    public boolean contains(Object o)
    {
        return body.contains(o);
    }

    public IterableSet get_Successors()
    {
        return successors;
    }

    public IterableSet get_Predecessors()
    {
        return predecessors;
    }

    public boolean add_Child(SETNode child, IterableSet children)
    {
        if(this == child || children.contains(child))
        {
            return false;
        } else
        {
            children.add(child);
            child.parent = this;
            return true;
        }
    }

    public boolean remove_Child(SETNode child, IterableSet children)
    {
        if(this == child || !children.contains(child))
        {
            return false;
        } else
        {
            children.remove(child);
            child.parent = null;
            return true;
        }
    }

    public boolean insert_ChildBefore(SETNode child, SETNode point, IterableSet children)
    {
        if(this == child || this == point || !children.contains(point))
        {
            return false;
        } else
        {
            children.insertBefore(child, point);
            child.parent = this;
            return true;
        }
    }

    public List emit_ASTBody(IterableSet children)
    {
        LinkedList l = new LinkedList();
        Iterator cit = children.iterator();
        do
        {
            if(!cit.hasNext())
                break;
            ASTNode astNode = ((SETNode)cit.next()).emit_AST();
            if(astNode != null)
                l.addLast(astNode);
        } while(true);
        return l;
    }

    public IterableSet get_IntersectionWith(SETNode other)
    {
        return body.intersection(other.get_Body());
    }

    public boolean has_IntersectionWith(SETNode other)
    {
        for(Iterator iterator = other.get_Body().iterator(); iterator.hasNext();)
        {
            AugmentedStmt as = (AugmentedStmt)iterator.next();
            if(body.contains(as))
                return true;
        }

        return false;
    }

    public boolean is_SupersetOf(SETNode other)
    {
        return body.isSupersetOf(other.get_Body());
    }

    public boolean is_StrictSupersetOf(SETNode other)
    {
        return body.isStrictSubsetOf(other.get_Body());
    }

    public void find_SmallestSETNode(AugmentedStmt as)
    {
        Iterator sbit = subBodies.iterator();
        SETNode child;
label0:
        do
            if(sbit.hasNext())
            {
                Iterator it = ((IterableSet)body2childChain.get(sbit.next())).iterator();
                do
                {
                    if(!it.hasNext())
                        continue label0;
                    child = (SETNode)it.next();
                } while(!child.contains(as));
                break;
            } else
            {
                as.myNode = this;
                return;
            }
        while(true);
        child.find_SmallestSETNode(as);
    }

    public void find_LabeledBlocks(LabeledBlockFinder lbf)
    {
        for(Iterator sbit = subBodies.iterator(); sbit.hasNext();)
        {
            Iterator cit = ((IterableSet)body2childChain.get(sbit.next())).iterator();
            while(cit.hasNext()) 
                ((SETNode)cit.next()).find_LabeledBlocks(lbf);
        }

        lbf.perform_ChildOrder(this);
        lbf.find_LabeledBlocks(this);
    }

    public void find_StatementSequences(SequenceFinder sf, DavaBody davaBody)
    {
        IterableSet body;
        HashSet childUnion;
        for(Iterator sbit = subBodies.iterator(); sbit.hasNext(); sf.find_StatementSequences(this, body, childUnion, davaBody))
        {
            body = (IterableSet)sbit.next();
            IterableSet children = (IterableSet)body2childChain.get(body);
            childUnion = new HashSet();
            SETNode child;
            for(Iterator cit = children.iterator(); cit.hasNext(); childUnion.addAll(child.get_Body()))
            {
                child = (SETNode)cit.next();
                child.find_StatementSequences(sf, davaBody);
            }

        }

    }

    public void find_AbruptEdges(AbruptEdgeFinder aef)
    {
        Iterator sbit;
        IterableSet body;
        IterableSet children;
        for(sbit = subBodies.iterator(); sbit.hasNext(); aef.find_Continues(this, body, children))
        {
            body = (IterableSet)sbit.next();
            children = (IterableSet)body2childChain.get(body);
            for(Iterator cit = children.iterator(); cit.hasNext(); ((SETNode)cit.next()).find_AbruptEdges(aef));
        }

        sbit = subBodies.iterator();
        do
        {
            if(!sbit.hasNext())
                break;
            IterableSet children = (IterableSet)body2childChain.get(sbit.next());
            Iterator cit = children.iterator();
            if(cit.hasNext())
            {
                SETNode cur = (SETNode)cit.next();
                SETNode prev = null;
                while(cit.hasNext()) 
                {
                    prev = cur;
                    cur = (SETNode)cit.next();
                    aef.find_Breaks(prev, cur);
                }
            }
        } while(true);
    }

    protected void remove_AugmentedStmt(AugmentedStmt as)
    {
        IterableSet childChain = (IterableSet)body2childChain.remove(body);
        if(body instanceof UnmodifiableIterableSet)
            ((UnmodifiableIterableSet)body).forceRemove(as);
        else
            body.remove(as);
        if(childChain != null)
            body2childChain.put(body, childChain);
        for(Iterator iterator = subBodies.iterator(); iterator.hasNext();)
        {
            IterableSet subBody = (IterableSet)iterator.next();
            if(subBody.contains(as))
            {
                childChain = (IterableSet)body2childChain.remove(subBody);
                if(subBody instanceof UnmodifiableIterableSet)
                    ((UnmodifiableIterableSet)subBody).forceRemove(as);
                else
                    subBody.remove(as);
                if(childChain != null)
                    body2childChain.put(subBody, childChain);
                return;
            }
        }

    }

    public boolean nest(SETNode other)
    {
        if(!other.resolve(this))
            return false;
        IterableSet otherBody = other.get_Body();
        Iterator sbit = subBodies.iterator();
        do
        {
            if(!sbit.hasNext())
                break;
            IterableSet subBody = (IterableSet)sbit.next();
            if(subBody.intersects(otherBody))
            {
                IterableSet childChain = (IterableSet)body2childChain.get(subBody);
                Iterator ccit = childChain.snapshotIterator();
label0:
                do
                {
                    if(!ccit.hasNext())
                        break;
                    SETNode curChild = (SETNode)ccit.next();
                    IterableSet childBody = curChild.get_Body();
                    if(!childBody.intersects(otherBody))
                        continue;
                    if(childBody.isSupersetOf(otherBody))
                        return curChild.nest(other);
                    remove_Child(curChild, childChain);
                    Iterator osbit = other.subBodies.iterator();
                    IterableSet otherSubBody;
                    do
                    {
                        if(!osbit.hasNext())
                            continue label0;
                        otherSubBody = (IterableSet)osbit.next();
                    } while(!otherSubBody.isSupersetOf(childBody));
                    other.add_Child(curChild, (IterableSet)other.get_Body2ChildChain().get(otherSubBody));
                } while(true);
                add_Child(other, childChain);
            }
        } while(true);
        return true;
    }

    public void dump()
    {
        dump(G.v().out);
    }

    public void dump(PrintStream out)
    {
        dump(out, "");
    }

    private void dump(PrintStream out, String indentation)
    {
        String TOP = ".---";
        String TAB = "|  ";
        String MID = "+---";
        String BOT = "`---";
        out.println(indentation);
        out.println((new StringBuilder()).append(indentation).append(TOP).toString());
        out.println((new StringBuilder()).append(indentation).append(TAB).append(getClass()).toString());
        out.println((new StringBuilder()).append(indentation).append(TAB).toString());
        for(Iterator it = body.iterator(); it.hasNext(); out.println((new StringBuilder()).append(indentation).append(TAB).append(((AugmentedStmt)it.next()).toString()).toString()));
        for(Iterator sbit = subBodies.iterator(); sbit.hasNext();)
        {
            IterableSet subBody = (IterableSet)sbit.next();
            out.println((new StringBuilder()).append(indentation).append(MID).toString());
            for(Iterator bit = subBody.iterator(); bit.hasNext(); out.println((new StringBuilder()).append(indentation).append(TAB).append(((AugmentedStmt)bit.next()).toString()).toString()));
            out.println((new StringBuilder()).append(indentation).append(TAB).toString());
            Iterator cit = ((IterableSet)body2childChain.get(subBody)).iterator();
            while(cit.hasNext()) 
                ((SETNode)cit.next()).dump(out, (new StringBuilder()).append(TAB).append(indentation).toString());
        }

        out.println((new StringBuilder()).append(indentation).append(BOT).toString());
    }

    public void verify()
    {
        for(Iterator sbit = subBodies.iterator(); sbit.hasNext();)
        {
            IterableSet body = (IterableSet)sbit.next();
            Iterator bit = body.iterator();
            do
            {
                if(!bit.hasNext())
                    break;
                if(!(bit.next() instanceof AugmentedStmt))
                    logger.debug((new StringBuilder()).append("Error in body: ").append(getClass()).toString());
            } while(true);
            Iterator cit = ((IterableSet)body2childChain.get(body)).iterator();
            while(cit.hasNext()) 
                ((SETNode)cit.next()).verify();
        }

    }

    public boolean equals(Object other)
    {
        if(!(other instanceof SETNode))
            return false;
        SETNode typed_other = (SETNode)other;
        return body.equals(typed_other.body) && subBodies.equals(typed_other.subBodies) && body2childChain.equals(typed_other.body2childChain);
    }

    public int hashCode()
    {
        return 1;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/dava/internal/SET/SETNode);
    private IterableSet body;
    private final SETNodeLabel label = new SETNodeLabel();
    protected SETNode parent;
    protected AugmentedStmt entryStmt;
    protected IterableSet predecessors;
    protected IterableSet successors;
    protected LinkedList subBodies;
    protected Map body2childChain;

}
