// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StronglyConnectedComponents.java

package soot.jimple.toolkits.typing.integer;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Referenced classes of package soot.jimple.toolkits.typing.integer:
//            TypeVariable, TypeException

class StronglyConnectedComponents
{

    public static void merge(List typeVariableList)
        throws TypeException
    {
        new StronglyConnectedComponents(typeVariableList);
    }

    private StronglyConnectedComponents(List typeVariableList)
        throws TypeException
    {
        current_tree = new LinkedList();
        List forest = typeVariableList.iterator();
        do
        {
            if(!forest.hasNext())
                break;
            TypeVariable var = (TypeVariable)forest.next();
            if(!black.contains(var))
            {
                black.add(var);
                dfsg_visit(var);
            }
        } while(true);
        black.clear();
        forest = new LinkedList();
        Iterator iterator = finished.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            TypeVariable var = (TypeVariable)iterator.next();
            if(!black.contains(var))
            {
                current_tree = new LinkedList();
                forest.add(current_tree);
                black.add(var);
                dfsgt_visit(var);
            }
        } while(true);
        for(Iterator iterator1 = forest.iterator(); iterator1.hasNext();)
        {
            List list = (List)iterator1.next();
            StringBuilder s = null;
            TypeVariable previous = null;
            Iterator iterator2 = list.iterator();
            while(iterator2.hasNext()) 
            {
                TypeVariable current = (TypeVariable)iterator2.next();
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

    private void dfsg_visit(TypeVariable var)
    {
        Iterator iterator = var.parents().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            TypeVariable parent = (TypeVariable)iterator.next();
            if(!black.contains(parent))
            {
                black.add(parent);
                dfsg_visit(parent);
            }
        } while(true);
        finished.add(0, var);
    }

    private void dfsgt_visit(TypeVariable var)
    {
        current_tree.add(var);
        Iterator iterator = var.children().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            TypeVariable child = (TypeVariable)iterator.next();
            if(!black.contains(child))
            {
                black.add(child);
                dfsgt_visit(child);
            }
        } while(true);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/typing/integer/StronglyConnectedComponents);
    private static final boolean DEBUG = false;
    private final Set black = new TreeSet();
    private final List finished = new LinkedList();
    private List current_tree;

}
