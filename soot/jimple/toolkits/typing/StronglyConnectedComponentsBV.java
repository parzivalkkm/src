// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StronglyConnectedComponentsBV.java

package soot.jimple.toolkits.typing;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.util.BitSetIterator;
import soot.util.BitVector;

// Referenced classes of package soot.jimple.toolkits.typing:
//            TypeVariableBV, TypeException, TypeResolverBV

/**
 * @deprecated Class StronglyConnectedComponentsBV is deprecated
 */

class StronglyConnectedComponentsBV
{

    public StronglyConnectedComponentsBV(BitVector typeVariableList, TypeResolverBV resolver)
        throws TypeException
    {
        forest = new LinkedList();
        this.resolver = resolver;
        variables = typeVariableList;
        black = new TreeSet();
        finished = new LinkedList();
        BitSetIterator i = variables.iterator();
        do
        {
            if(!i.hasNext())
                break;
            TypeVariableBV var = resolver.typeVariableForId(i.next());
            if(!black.contains(var))
            {
                black.add(var);
                dfsg_visit(var);
            }
        } while(true);
        black = new TreeSet();
        i = finished.iterator();
        do
        {
            if(!i.hasNext())
                break;
            TypeVariableBV var = (TypeVariableBV)i.next();
            if(!black.contains(var))
            {
                current_tree = new LinkedList();
                forest.add(current_tree);
                black.add(var);
                dfsgt_visit(var);
            }
        } while(true);
        for(i = forest.iterator(); i.hasNext();)
        {
            LinkedList list = (LinkedList)i.next();
            TypeVariableBV previous = null;
            StringBuffer s = null;
            Iterator j = list.iterator();
            while(j.hasNext()) 
            {
                TypeVariableBV current = (TypeVariableBV)j.next();
                if(previous == null)
                    previous = current;
                else
                    try
                    {
                        previous = previous.union(current);
                    }
                    catch(TypeException e)
                    {
                        throw e;
                    }
            }
        }

    }

    private void dfsg_visit(TypeVariableBV var)
    {
        BitVector parents = var.parents();
        BitSetIterator i = parents.iterator();
        do
        {
            if(!i.hasNext())
                break;
            TypeVariableBV parent = resolver.typeVariableForId(i.next());
            if(!black.contains(parent))
            {
                black.add(parent);
                dfsg_visit(parent);
            }
        } while(true);
        finished.add(0, var);
    }

    private void dfsgt_visit(TypeVariableBV var)
    {
        current_tree.add(var);
        BitVector children = var.children();
        BitSetIterator i = children.iterator();
        do
        {
            if(!i.hasNext())
                break;
            TypeVariableBV child = resolver.typeVariableForId(i.next());
            if(!black.contains(child))
            {
                black.add(child);
                dfsgt_visit(child);
            }
        } while(true);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/typing/StronglyConnectedComponentsBV);
    BitVector variables;
    Set black;
    LinkedList finished;
    TypeResolverBV resolver;
    LinkedList forest;
    LinkedList current_tree;
    private static final boolean DEBUG = false;

}
