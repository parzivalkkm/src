// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ASTAndCondition.java

package soot.dava.internal.AST;

import soot.UnitPrinter;
import soot.dava.DavaUnitPrinter;
import soot.dava.toolkits.base.AST.analysis.Analysis;

// Referenced classes of package soot.dava.internal.AST:
//            ASTAggregatedCondition, ASTUnaryBinaryCondition, ASTCondition

public class ASTAndCondition extends ASTAggregatedCondition
{

    public ASTAndCondition(ASTCondition left, ASTCondition right)
    {
        super(left, right);
    }

    public void apply(Analysis a)
    {
        a.caseASTAndCondition(this);
    }

    public String toString()
    {
        if(left instanceof ASTUnaryBinaryCondition)
        {
            if(right instanceof ASTUnaryBinaryCondition)
                if(not)
                    return (new StringBuilder()).append("!(").append(left.toString()).append(" && ").append(right.toString()).append(")").toString();
                else
                    return (new StringBuilder()).append(left.toString()).append(" && ").append(right.toString()).toString();
            if(not)
                return (new StringBuilder()).append("!(").append(left.toString()).append(" && (").append(right.toString()).append(" ))").toString();
            else
                return (new StringBuilder()).append(left.toString()).append(" && (").append(right.toString()).append(" )").toString();
        }
        if(right instanceof ASTUnaryBinaryCondition)
            if(not)
                return (new StringBuilder()).append("!(( ").append(left.toString()).append(") && ").append(right.toString()).append(")").toString();
            else
                return (new StringBuilder()).append("( ").append(left.toString()).append(") && ").append(right.toString()).toString();
        if(not)
            return (new StringBuilder()).append("!(( ").append(left.toString()).append(") && (").append(right.toString()).append(" ))").toString();
        else
            return (new StringBuilder()).append("( ").append(left.toString()).append(") && (").append(right.toString()).append(" )").toString();
    }

    public void toString(UnitPrinter up)
    {
        if(up instanceof DavaUnitPrinter)
        {
            if(not)
            {
                ((DavaUnitPrinter)up).addNot();
                ((DavaUnitPrinter)up).addLeftParen();
            }
            if(left instanceof ASTUnaryBinaryCondition)
            {
                if(right instanceof ASTUnaryBinaryCondition)
                {
                    left.toString(up);
                    ((DavaUnitPrinter)up).addAggregatedAnd();
                    right.toString(up);
                } else
                {
                    left.toString(up);
                    ((DavaUnitPrinter)up).addAggregatedAnd();
                    ((DavaUnitPrinter)up).addLeftParen();
                    right.toString(up);
                    ((DavaUnitPrinter)up).addRightParen();
                }
            } else
            if(right instanceof ASTUnaryBinaryCondition)
            {
                ((DavaUnitPrinter)up).addLeftParen();
                left.toString(up);
                ((DavaUnitPrinter)up).addRightParen();
                ((DavaUnitPrinter)up).addAggregatedAnd();
                right.toString(up);
            } else
            {
                ((DavaUnitPrinter)up).addLeftParen();
                left.toString(up);
                ((DavaUnitPrinter)up).addRightParen();
                ((DavaUnitPrinter)up).addAggregatedAnd();
                ((DavaUnitPrinter)up).addLeftParen();
                right.toString(up);
                ((DavaUnitPrinter)up).addRightParen();
            }
            if(not)
                ((DavaUnitPrinter)up).addRightParen();
        } else
        {
            throw new RuntimeException();
        }
    }
}
