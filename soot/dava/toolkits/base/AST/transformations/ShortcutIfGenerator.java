// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShortcutIfGenerator.java

package soot.dava.toolkits.base.AST.transformations;

import java.io.PrintStream;
import java.util.Iterator;
import java.util.List;
import soot.*;
import soot.dava.internal.AST.ASTStatementSequenceNode;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.internal.javaRep.DShortcutIf;
import soot.dava.toolkits.base.AST.analysis.DepthFirstAdapter;
import soot.jimple.*;
import soot.jimple.internal.ImmediateBox;

public class ShortcutIfGenerator extends DepthFirstAdapter
{

    public ShortcutIfGenerator()
    {
    }

    public ShortcutIfGenerator(boolean verbose)
    {
        super(verbose);
    }

    public void inASTStatementSequenceNode(ASTStatementSequenceNode node)
    {
        Iterator iterator = node.getStatements().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            AugmentedStmt as = (AugmentedStmt)iterator.next();
            Stmt s = as.get_Stmt();
            if(s instanceof DefinitionStmt)
            {
                DefinitionStmt ds = (DefinitionStmt)s;
                ValueBox rightBox = ds.getRightOpBox();
                Value right = rightBox.getValue();
                Type rightType = null;
                ValueBox OpBox = null;
                if(right instanceof CastExpr)
                {
                    rightType = ((CastExpr)right).getCastType();
                    OpBox = ((CastExpr)right).getOpBox();
                } else
                {
                    rightType = ds.getLeftOp().getType();
                    OpBox = rightBox;
                }
                if(rightType instanceof IntType)
                {
                    Value Op = OpBox.getValue();
                    if(Op.getType() instanceof BooleanType)
                    {
                        ImmediateBox trueBox = new ImmediateBox(IntConstant.v(1));
                        ImmediateBox falseBox = new ImmediateBox(IntConstant.v(0));
                        DShortcutIf shortcut = new DShortcutIf(OpBox, trueBox, falseBox);
                        if(DEBUG)
                            System.out.println((new StringBuilder()).append("created: ").append(shortcut).toString());
                        rightBox.setValue(shortcut);
                    }
                }
            }
        } while(true);
    }
}
