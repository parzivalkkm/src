// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeCastingError.java

package soot.dava.toolkits.base.AST.transformations;

import java.io.PrintStream;
import java.util.Iterator;
import java.util.List;
import soot.*;
import soot.dava.internal.AST.ASTStatementSequenceNode;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.toolkits.base.AST.analysis.DepthFirstAdapter;
import soot.grimp.internal.GCastExpr;
import soot.jimple.DefinitionStmt;
import soot.jimple.Stmt;

public class TypeCastingError extends DepthFirstAdapter
{

    public TypeCastingError()
    {
        myDebug = false;
    }

    public TypeCastingError(boolean verbose)
    {
        super(verbose);
        myDebug = false;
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
                if(myDebug)
                    System.out.println((new StringBuilder()).append("Definition stmt").append(ds).toString());
                ValueBox rightBox = ds.getRightOpBox();
                ValueBox leftBox = ds.getLeftOpBox();
                Value right = rightBox.getValue();
                Value left = leftBox.getValue();
                if(!(left.getType() instanceof PrimType) || !(right.getType() instanceof PrimType))
                {
                    if(myDebug)
                        System.out.println("\tDefinition stmt does not contain prims no need to modify");
                } else
                {
                    Type leftType = left.getType();
                    Type rightType = right.getType();
                    if(myDebug)
                        System.out.println((new StringBuilder()).append("Left type is: ").append(leftType).toString());
                    if(myDebug)
                        System.out.println((new StringBuilder()).append("Right type is: ").append(rightType).toString());
                    if(leftType.equals(rightType))
                    {
                        if(myDebug)
                            System.out.println("\tTypes are the same");
                        if(myDebug)
                            System.out.println((new StringBuilder()).append("Right value is of instance").append(right.getClass()).toString());
                    }
                    if(!leftType.equals(rightType))
                    {
                        if(myDebug)
                            System.out.println("\tDefinition stmt has to be modified");
                        if((leftType instanceof ByteType) && ((rightType instanceof DoubleType) || (rightType instanceof FloatType) || (rightType instanceof IntType) || (rightType instanceof LongType) || (rightType instanceof ShortType)))
                        {
                            if(DEBUG)
                                System.out.println("Explicit casting to BYTE required");
                            rightBox.setValue(new GCastExpr(right, ByteType.v()));
                            if(DEBUG)
                                System.out.println((new StringBuilder()).append("New right expr is ").append(rightBox.getValue().toString()).toString());
                        } else
                        if((leftType instanceof ShortType) && ((rightType instanceof DoubleType) || (rightType instanceof FloatType) || (rightType instanceof IntType) || (rightType instanceof LongType)))
                        {
                            if(DEBUG)
                                System.out.println("Explicit casting to SHORT required");
                            rightBox.setValue(new GCastExpr(right, ShortType.v()));
                            if(DEBUG)
                                System.out.println((new StringBuilder()).append("New right expr is ").append(rightBox.getValue().toString()).toString());
                        } else
                        if((leftType instanceof IntType) && ((rightType instanceof DoubleType) || (rightType instanceof FloatType) || (rightType instanceof LongType)))
                        {
                            if(myDebug)
                                System.out.println("Explicit casting to INT required");
                            rightBox.setValue(new GCastExpr(right, IntType.v()));
                            if(myDebug)
                                System.out.println((new StringBuilder()).append("New right expr is ").append(rightBox.getValue().toString()).toString());
                        } else
                        if((leftType instanceof LongType) && ((rightType instanceof DoubleType) || (rightType instanceof FloatType)))
                        {
                            if(DEBUG)
                                System.out.println("Explicit casting to LONG required");
                            rightBox.setValue(new GCastExpr(right, LongType.v()));
                            if(DEBUG)
                                System.out.println((new StringBuilder()).append("New right expr is ").append(rightBox.getValue().toString()).toString());
                        } else
                        if((leftType instanceof FloatType) && (rightType instanceof DoubleType))
                        {
                            if(DEBUG)
                                System.out.println("Explicit casting to FLOAT required");
                            rightBox.setValue(new GCastExpr(right, FloatType.v()));
                            if(DEBUG)
                                System.out.println((new StringBuilder()).append("New right expr is ").append(rightBox.getValue().toString()).toString());
                        }
                    }
                }
            }
        } while(true);
    }

    public boolean myDebug;
}
