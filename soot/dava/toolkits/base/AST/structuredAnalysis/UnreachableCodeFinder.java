// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnreachableCodeFinder.java

package soot.dava.toolkits.base.AST.structuredAnalysis;

import java.io.PrintStream;
import java.util.*;
import soot.Local;
import soot.Value;
import soot.dava.DecompilationException;
import soot.dava.internal.AST.*;
import soot.dava.internal.SET.SETNodeLabel;
import soot.dava.internal.javaRep.DAbruptStmt;
import soot.jimple.*;
import soot.toolkits.scalar.AbstractFlowSet;
import soot.toolkits.scalar.FlowSet;

// Referenced classes of package soot.dava.toolkits.base.AST.structuredAnalysis:
//            StructuredAnalysis, DavaFlowSet

public class UnreachableCodeFinder extends StructuredAnalysis
{
    public class UnreachableCodeFlowSet extends DavaFlowSet
    {

        public UnreachableCodeFlowSet clone()
        {
            if(size() != 1)
            {
                throw new DecompilationException("unreachableCodeFlow set size should always be 1");
            } else
            {
                Boolean temp = (Boolean)elements[0];
                UnreachableCodeFlowSet toReturn = new UnreachableCodeFlowSet();
                toReturn.add(new Boolean(temp.booleanValue()));
                toReturn.copyInternalDataFrom(this);
                return toReturn;
            }
        }

        public void intersection(FlowSet otherFlow, FlowSet destFlow)
        {
            if(UnreachableCodeFinder.DEBUG)
                System.out.println("In intersection");
            if(!(otherFlow instanceof UnreachableCodeFlowSet) || !(destFlow instanceof UnreachableCodeFlowSet))
            {
                super.intersection(otherFlow, destFlow);
                return;
            }
            UnreachableCodeFlowSet other = (UnreachableCodeFlowSet)otherFlow;
            UnreachableCodeFlowSet dest = (UnreachableCodeFlowSet)destFlow;
            UnreachableCodeFlowSet workingSet;
            if(dest == other || dest == this)
            {
                workingSet = new UnreachableCodeFlowSet();
            } else
            {
                workingSet = dest;
                workingSet.clear();
            }
            if(other.size() != 1 || size() != 1)
            {
                System.out.println((new StringBuilder()).append("Other size = ").append(other.size()).toString());
                System.out.println((new StringBuilder()).append("This size = ").append(size()).toString());
                throw new DecompilationException("UnreachableCodeFlowSet size should always be one");
            }
            Boolean thisPath = (Boolean)elements[0];
            Boolean otherPath = (Boolean)other.elements[0];
            if(!thisPath.booleanValue() && !otherPath.booleanValue())
                workingSet.add(new Boolean(false));
            else
                workingSet.add(new Boolean(true));
            workingSet.copyInternalDataFrom(this);
            if(otherFlow instanceof DavaFlowSet)
                workingSet.copyInternalDataFrom((DavaFlowSet)otherFlow);
            if(workingSet != dest)
                workingSet.copy(dest);
            if(UnreachableCodeFinder.DEBUG)
                System.out.println((new StringBuilder()).append("destFlow contains size:").append(((UnreachableCodeFlowSet)destFlow).size()).toString());
        }

        public volatile DavaFlowSet clone()
        {
            return clone();
        }

        public volatile AbstractFlowSet clone()
        {
            return clone();
        }

        public volatile FlowSet clone()
        {
            return clone();
        }

        public volatile Object clone()
            throws CloneNotSupportedException
        {
            return clone();
        }

        final UnreachableCodeFinder this$0;

        public UnreachableCodeFlowSet()
        {
            this.this$0 = UnreachableCodeFinder.this;
            super();
        }
    }


    public UnreachableCodeFinder(Object analyze)
    {
        DavaFlowSet temp = process(analyze, newInitialFlow());
    }

    public void setMergeType()
    {
        MERGETYPE = 2;
    }

    public DavaFlowSet newInitialFlow()
    {
        DavaFlowSet newSet = emptyFlowSet();
        newSet.add(new Boolean(true));
        return newSet;
    }

    public DavaFlowSet emptyFlowSet()
    {
        return new UnreachableCodeFlowSet();
    }

    public UnreachableCodeFlowSet cloneFlowSet(DavaFlowSet flowSet)
    {
        if(flowSet instanceof UnreachableCodeFlowSet)
            return ((UnreachableCodeFlowSet)flowSet).clone();
        else
            throw new RuntimeException("Clone only implemented for UnreachableCodeFlowSet");
    }

    public DavaFlowSet processUnaryBinaryCondition(ASTUnaryBinaryCondition cond, DavaFlowSet input)
    {
        return input;
    }

    public DavaFlowSet processSynchronizedLocal(Local local, DavaFlowSet input)
    {
        return input;
    }

    public DavaFlowSet processSwitchKey(Value key, DavaFlowSet input)
    {
        return input;
    }

    public DavaFlowSet processStatement(Stmt s, DavaFlowSet input)
    {
        return input;
    }

    public DavaFlowSet processAbruptStatements(Stmt s, DavaFlowSet input)
    {
        if(DEBUG)
            System.out.println((new StringBuilder()).append("processing stmt ").append(s).toString());
        if((s instanceof ReturnStmt) || (s instanceof RetStmt) || (s instanceof ReturnVoidStmt))
        {
            UnreachableCodeFlowSet toReturn = new UnreachableCodeFlowSet();
            toReturn.add(new Boolean(false));
            toReturn.copyInternalDataFrom(input);
            if(DEBUG)
                System.out.println("\tstmt is a return stmt. Hence sending forward false");
            return toReturn;
        }
        if(s instanceof DAbruptStmt)
        {
            DAbruptStmt abStmt = (DAbruptStmt)s;
            if(!abStmt.is_Continue() && !abStmt.is_Break())
                throw new RuntimeException("Found a DAbruptStmt which is neither break nor continue!!");
            DavaFlowSet temp = new UnreachableCodeFlowSet();
            SETNodeLabel nodeLabel = abStmt.getLabel();
            if(abStmt.is_Break())
                if(nodeLabel != null && nodeLabel.toString() != null)
                    temp.addToBreakList(nodeLabel.toString(), input);
                else
                    temp.addToImplicitBreaks(abStmt, input);
            temp.add(new Boolean(false));
            temp.copyInternalDataFrom(input);
            if(DEBUG)
                System.out.println("\tstmt is an abrupt stmt. Hence sending forward false");
            return temp;
        }
        if(DEBUG)
            System.out.println("\tstmt is not an abrupt stmt.");
        return processStatement(s, input);
    }

    public DavaFlowSet handleBreak(String label, DavaFlowSet output, ASTNode node)
    {
        if(DEBUG)
            System.out.println((new StringBuilder()).append("Handling break. Output contains").append(((UnreachableCodeFlowSet)output).size()).toString());
        if(!(output instanceof UnreachableCodeFlowSet))
            throw new RuntimeException("handleBreak is only implemented for UnreachableCodeFlowSet type");
        DavaFlowSet out = output;
        List explicitSet = out.getBreakSet(label);
        if(node == null)
            throw new RuntimeException("ASTNode sent to handleBreak was null");
        List implicitSet = out.getImplicitlyBrokenSets(node);
        DavaFlowSet toReturn = emptyFlowSet();
        toReturn.copyInternalDataFrom(output);
        if(explicitSet != null && explicitSet.size() > 0 || implicitSet != null && implicitSet.size() > 0)
        {
            if(DEBUG)
                System.out.println("\tBreak sets (implicit and explicit are nonempty hence forwarding true");
            toReturn.add(new Boolean(true));
            return toReturn;
        }
        toReturn.add(new Boolean(false));
        if(DEBUG)
            System.out.println("\tBreak sets (implicit and explicit are empty hence forwarding merge of false with inset");
        return merge(toReturn, output);
    }

    public boolean isReachable(Object input)
    {
        if(!(input instanceof UnreachableCodeFlowSet))
            throw new DecompilationException("Implemented only for UnreachableCodeFlowSet");
        UnreachableCodeFlowSet checking = (UnreachableCodeFlowSet)input;
        if(checking.size() != 1)
            throw new DecompilationException("unreachableCodeFlow set size should always be 1");
        if(((Boolean)checking.elements[0]).booleanValue())
        {
            if(DEBUG)
                System.out.println("\t Reachable");
            return true;
        }
        if(DEBUG)
            System.out.println("\t NOT Reachable");
        return false;
    }

    public DavaFlowSet processASTStatementSequenceNode(ASTStatementSequenceNode node, DavaFlowSet input)
    {
        if(DEBUG)
            System.out.println("Processing statement sequence node");
        if(!isReachable(input))
            return input;
        else
            return super.processASTStatementSequenceNode(node, input);
    }

    public DavaFlowSet processASTLabeledBlockNode(ASTLabeledBlockNode node, DavaFlowSet input)
    {
        if(DEBUG)
            System.out.println("Processing labeled block node node");
        if(!isReachable(input))
            return input;
        else
            return super.processASTLabeledBlockNode(node, input);
    }

    public DavaFlowSet processASTSynchronizedBlockNode(ASTSynchronizedBlockNode node, DavaFlowSet input)
    {
        if(DEBUG)
            System.out.println("Processing synchronized block node");
        if(!isReachable(input))
            return input;
        else
            return super.processASTSynchronizedBlockNode(node, input);
    }

    public DavaFlowSet processASTIfElseNode(ASTIfElseNode node, DavaFlowSet input)
    {
        if(DEBUG)
            System.out.println("Processing ifelse node");
        if(!isReachable(input))
            return input;
        else
            return super.processASTIfElseNode(node, input);
    }

    public DavaFlowSet ifNotReachableReturnInputElseProcessBodyAndReturnTrue(ASTNode node, DavaFlowSet input)
    {
        if(DEBUG)
            System.out.println((new StringBuilder()).append("Processing ").append(node.getClass()).append(" node").toString());
        if(!isReachable(input))
        {
            return input;
        } else
        {
            DavaFlowSet output = processSingleSubBodyNode(node, input);
            UnreachableCodeFlowSet toReturn = new UnreachableCodeFlowSet();
            toReturn.add(new Boolean(true));
            toReturn.copyInternalDataFrom(output);
            return toReturn;
        }
    }

    public DavaFlowSet processASTIfNode(ASTIfNode node, DavaFlowSet input)
    {
        return ifNotReachableReturnInputElseProcessBodyAndReturnTrue(node, input);
    }

    public DavaFlowSet processASTWhileNode(ASTWhileNode node, DavaFlowSet input)
    {
        return ifNotReachableReturnInputElseProcessBodyAndReturnTrue(node, input);
    }

    public DavaFlowSet processASTDoWhileNode(ASTDoWhileNode node, DavaFlowSet input)
    {
        return ifNotReachableReturnInputElseProcessBodyAndReturnTrue(node, input);
    }

    public DavaFlowSet processASTUnconditionalLoopNode(ASTUnconditionalLoopNode node, DavaFlowSet input)
    {
        return ifNotReachableReturnInputElseProcessBodyAndReturnTrue(node, input);
    }

    public DavaFlowSet processASTForLoopNode(ASTForLoopNode node, DavaFlowSet input)
    {
        return ifNotReachableReturnInputElseProcessBodyAndReturnTrue(node, input);
    }

    public DavaFlowSet processASTSwitchNode(ASTSwitchNode node, DavaFlowSet input)
    {
        if(DEBUG)
            System.out.println("Processing switch node");
        if(!isReachable(input))
            return input;
        List indexList = node.getIndexList();
        Map index2BodyList = node.getIndex2BodyList();
        DavaFlowSet initialIn = cloneFlowSet(input);
        DavaFlowSet out = null;
        DavaFlowSet defaultOut = null;
        List toMergeBreaks = new ArrayList();
        Iterator it = indexList.iterator();
        do
        {
            if(!it.hasNext())
                break;
            Object currentIndex = it.next();
            List body = (List)index2BodyList.get(currentIndex);
            if(body != null)
            {
                out = process(body, cloneFlowSet(initialIn));
                toMergeBreaks.add(cloneFlowSet(out));
                if(currentIndex instanceof String)
                    defaultOut = out;
            }
        } while(true);
        DavaFlowSet output = initialIn;
        if(out != null)
            if(defaultOut != null)
                output = merge(defaultOut, out);
            else
                output = merge(initialIn, out);
        String label = getLabel(node);
        List outList = new ArrayList();
        DavaFlowSet tmb;
        for(Iterator iterator = toMergeBreaks.iterator(); iterator.hasNext(); outList.add(handleBreak(label, tmb, node)))
            tmb = (DavaFlowSet)iterator.next();

        DavaFlowSet finalOut = output;
        for(Iterator iterator1 = outList.iterator(); iterator1.hasNext();)
        {
            DavaFlowSet fo = (DavaFlowSet)iterator1.next();
            finalOut = merge(finalOut, fo);
        }

        return finalOut;
    }

    public DavaFlowSet processASTTryNode(ASTTryNode node, DavaFlowSet input)
    {
        if(DEBUG)
            System.out.println("Processing try node");
        if(!isReachable(input))
            return input;
        List tryBody = node.get_TryBody();
        DavaFlowSet tryBodyOutput = process(tryBody, input);
        DavaFlowSet inputCatch = newInitialFlow();
        List catchList = node.get_CatchList();
        Iterator it = catchList.iterator();
        List catchOutput = new ArrayList();
        DavaFlowSet tempResult;
        for(; it.hasNext(); catchOutput.add(tempResult))
        {
            soot.dava.internal.AST.ASTTryNode.container catchBody = (soot.dava.internal.AST.ASTTryNode.container)it.next();
            List body = (List)catchBody.o;
            tempResult = process(body, cloneFlowSet(inputCatch));
        }

        String label = getLabel(node);
        List outList = new ArrayList();
        outList.add(handleBreak(label, tryBodyOutput, node));
        DavaFlowSet temp;
        for(Iterator iterator = catchOutput.iterator(); iterator.hasNext(); outList.add(temp))
        {
            DavaFlowSet co = (DavaFlowSet)iterator.next();
            temp = handleBreak(label, co, node);
        }

        DavaFlowSet out = tryBodyOutput;
        for(Iterator iterator1 = outList.iterator(); iterator1.hasNext();)
        {
            DavaFlowSet oe = (DavaFlowSet)iterator1.next();
            out = merge(out, oe);
        }

        for(Iterator iterator2 = catchOutput.iterator(); iterator2.hasNext();)
        {
            DavaFlowSet ce = (DavaFlowSet)iterator2.next();
            out = merge(out, ce);
        }

        return out;
    }

    public boolean isConstructReachable(Object construct)
    {
        Object temp = getBeforeSet(construct);
        if(temp == null)
            return true;
        if(DEBUG)
            System.out.println("Have before set");
        Boolean reachable = (Boolean)((UnreachableCodeFlowSet)temp).elements[0];
        return reachable.booleanValue();
    }

    public volatile DavaFlowSet cloneFlowSet(DavaFlowSet davaflowset)
    {
        return cloneFlowSet(davaflowset);
    }

    public static boolean DEBUG = false;

}
