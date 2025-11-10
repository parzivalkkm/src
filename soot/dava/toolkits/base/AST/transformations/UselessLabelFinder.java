// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UselessLabelFinder.java

package soot.dava.toolkits.base.AST.transformations;

import java.io.PrintStream;
import java.util.Iterator;
import java.util.List;
import soot.G;
import soot.Singletons;
import soot.dava.internal.AST.*;
import soot.dava.internal.SET.SETNodeLabel;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.internal.javaRep.DAbruptStmt;
import soot.jimple.Stmt;

public class UselessLabelFinder
{

    public UselessLabelFinder(soot.Singletons.Global g)
    {
    }

    public static UselessLabelFinder v()
    {
        return G.v().soot_dava_toolkits_base_AST_transformations_UselessLabelFinder();
    }

    public boolean findAndKill(ASTNode node)
    {
        if(!(node instanceof ASTLabeledNode))
        {
            if(DEBUG)
                System.out.println((new StringBuilder()).append("Returning from findAndKill for node of type ").append(node.getClass()).toString());
            return false;
        }
        if(DEBUG)
            System.out.println((new StringBuilder()).append("FindAndKill continuing for node fo type").append(node.getClass()).toString());
        String label = ((ASTLabeledNode)node).get_Label().toString();
        if(label == null)
            return false;
        if(DEBUG)
            System.out.println((new StringBuilder()).append("dealing with labeled node").append(label).toString());
        List subBodies = node.get_SubBodies();
        for(Iterator it = subBodies.iterator(); it.hasNext();)
        {
            List subBodyTemp = null;
            if(node instanceof ASTTryNode)
            {
                soot.dava.internal.AST.ASTTryNode.container subBody = (soot.dava.internal.AST.ASTTryNode.container)it.next();
                subBodyTemp = (List)subBody.o;
            } else
            {
                subBodyTemp = (List)it.next();
            }
            if(checkForBreak(subBodyTemp, label))
                return false;
        }

        ((ASTLabeledNode)node).set_Label(new SETNodeLabel());
        if(DEBUG)
            System.out.println("USELESS LABEL DETECTED");
        return true;
    }

    private boolean checkForBreak(List ASTNodeBody, String outerLabel)
    {
label0:
        {
            Iterator it = ASTNodeBody.iterator();
label1:
            do
            {
                ASTNode temp;
label2:
                {
label3:
                    do
                    {
                        if(!it.hasNext())
                            break label0;
                        temp = (ASTNode)it.next();
                        if(temp instanceof ASTStatementSequenceNode)
                        {
                            ASTStatementSequenceNode stmtSeq = (ASTStatementSequenceNode)temp;
                            Iterator iterator = stmtSeq.getStatements().iterator();
                            String labelBroken;
                            do
                            {
                                if(!iterator.hasNext())
                                    continue label3;
                                AugmentedStmt as = (AugmentedStmt)iterator.next();
                                Stmt s = as.get_Stmt();
                                labelBroken = breaksLabel(s);
                            } while(labelBroken == null || outerLabel == null || labelBroken.compareTo(outerLabel) != 0);
                            break;
                        }
                        break label2;
                    } while(true);
                    return true;
                }
                List subBodies = temp.get_SubBodies();
                Iterator subIt = subBodies.iterator();
                List subBodyTemp;
                do
                {
                    if(!subIt.hasNext())
                        continue label1;
                    subBodyTemp = null;
                    if(temp instanceof ASTTryNode)
                    {
                        soot.dava.internal.AST.ASTTryNode.container subBody = (soot.dava.internal.AST.ASTTryNode.container)subIt.next();
                        subBodyTemp = (List)subBody.o;
                    } else
                    {
                        subBodyTemp = (List)subIt.next();
                    }
                } while(!checkForBreak(subBodyTemp, outerLabel));
                break;
            } while(true);
            return true;
        }
        return false;
    }

    private String breaksLabel(Stmt stmt)
    {
        if(!(stmt instanceof DAbruptStmt))
            return null;
        DAbruptStmt abStmt = (DAbruptStmt)stmt;
        if(abStmt.is_Break() || abStmt.is_Continue())
        {
            SETNodeLabel label = abStmt.getLabel();
            return label.toString();
        } else
        {
            return null;
        }
    }

    public static boolean DEBUG = false;

}
