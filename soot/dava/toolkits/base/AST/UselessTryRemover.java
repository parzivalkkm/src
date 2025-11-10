// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UselessTryRemover.java

package soot.dava.toolkits.base.AST;

import java.util.*;
import soot.G;
import soot.Singletons;
import soot.dava.internal.AST.ASTNode;
import soot.dava.internal.AST.ASTTryNode;

// Referenced classes of package soot.dava.toolkits.base.AST:
//            ASTAnalysis, TryContentsFinder

public class UselessTryRemover extends ASTAnalysis
{

    public UselessTryRemover(soot.Singletons.Global g)
    {
    }

    public static UselessTryRemover v()
    {
        return G.v().soot_dava_toolkits_base_AST_UselessTryRemover();
    }

    public int getAnalysisDepth()
    {
        return 0;
    }

    public void analyseASTNode(ASTNode n)
    {
        Iterator sbit = n.get_SubBodies().iterator();
        do
        {
            if(!sbit.hasNext())
                break;
            List subBody = null;
            List toRemove = new ArrayList();
            if(n instanceof ASTTryNode)
                subBody = (List)((soot.dava.internal.AST.ASTTryNode.container)sbit.next()).o;
            else
                subBody = (List)sbit.next();
            Iterator cit = subBody.iterator();
            do
            {
                if(!cit.hasNext())
                    break;
                Object child = cit.next();
                if(child instanceof ASTTryNode)
                {
                    ASTTryNode tryNode = (ASTTryNode)child;
                    tryNode.perform_Analysis(TryContentsFinder.v());
                    if(tryNode.get_CatchList().isEmpty() || tryNode.isEmpty())
                        toRemove.add(tryNode);
                }
            } while(true);
            ASTTryNode tryNode;
            for(Iterator trit = toRemove.iterator(); trit.hasNext(); subBody.remove(tryNode))
            {
                tryNode = (ASTTryNode)trit.next();
                subBody.addAll(subBody.indexOf(tryNode), tryNode.get_TryBody());
            }

            if(!toRemove.isEmpty())
                G.v().ASTAnalysis_modified = true;
        } while(true);
    }
}
