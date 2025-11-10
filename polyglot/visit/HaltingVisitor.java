// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HaltingVisitor.java

package polyglot.visit;

import java.util.*;
import polyglot.ast.Node;
import polyglot.util.Copy;
import polyglot.util.InternalCompilerError;

// Referenced classes of package polyglot.visit:
//            NodeVisitor

public abstract class HaltingVisitor extends NodeVisitor
    implements Copy
{

    public HaltingVisitor()
    {
    }

    public HaltingVisitor bypassChildren(Node n)
    {
        HaltingVisitor v = (HaltingVisitor)copy();
        v.bypassParent = n;
        return v;
    }

    public HaltingVisitor visitChildren()
    {
        HaltingVisitor v = (HaltingVisitor)copy();
        v.bypassParent = null;
        v.bypass = null;
        return v;
    }

    public HaltingVisitor bypass(Node n)
    {
        if(n == null)
            return this;
        HaltingVisitor v = (HaltingVisitor)copy();
        if(bypass == null)
        {
            v.bypass = Collections.singleton(n);
        } else
        {
            v.bypass = new ArrayList(bypass.size() + 1);
            v.bypass.addAll(bypass);
            v.bypass.add(n);
        }
        return v;
    }

    public HaltingVisitor bypass(Collection c)
    {
        if(c == null)
            return this;
        HaltingVisitor v = (HaltingVisitor)copy();
        if(bypass == null)
        {
            v.bypass = new ArrayList(c);
        } else
        {
            v.bypass = new ArrayList(bypass.size() + c.size());
            v.bypass.addAll(bypass);
            v.bypass.addAll(c);
        }
        return v;
    }

    public final Node override(Node parent, Node n)
    {
label0:
        {
            if(bypassParent != null && bypassParent == parent)
                return n;
            if(bypass == null)
                break label0;
            Iterator i = bypass.iterator();
            do
                if(!i.hasNext())
                    break label0;
            while(i.next() != n);
            return n;
        }
        return null;
    }

    public Object copy()
    {
        HaltingVisitor v = (HaltingVisitor)super.clone();
        return v;
        CloneNotSupportedException e;
        e;
        throw new InternalCompilerError("Java clone() weirdness.");
    }

    Node bypassParent;
    Collection bypass;
}
