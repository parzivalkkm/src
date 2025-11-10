// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StructuredAnalysis.java

package soot.dava.toolkits.base.AST.structuredAnalysis;

import java.io.PrintStream;
import java.util.*;
import soot.Local;
import soot.Value;
import soot.dava.internal.AST.*;
import soot.dava.internal.SET.SETNodeLabel;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.internal.javaRep.DAbruptStmt;
import soot.jimple.*;

// Referenced classes of package soot.dava.toolkits.base.AST.structuredAnalysis:
//            DavaFlowSet

public abstract class StructuredAnalysis
{

    public StructuredAnalysis()
    {
        NOPATH = emptyFlowSet();
        beforeSets = new HashMap();
        afterSets = new HashMap();
        MERGETYPE = 0;
        setMergeType();
        if(MERGETYPE == 0)
            throw new RuntimeException("MERGETYPE UNDEFINED");
        else
            return;
    }

    public abstract void setMergeType();

    public abstract DavaFlowSet newInitialFlow();

    public abstract DavaFlowSet emptyFlowSet();

    public abstract DavaFlowSet cloneFlowSet(DavaFlowSet davaflowset);

    public abstract DavaFlowSet processStatement(Stmt stmt, DavaFlowSet davaflowset);

    public abstract DavaFlowSet processUnaryBinaryCondition(ASTUnaryBinaryCondition astunarybinarycondition, DavaFlowSet davaflowset);

    public abstract DavaFlowSet processSynchronizedLocal(Local local, DavaFlowSet davaflowset);

    public abstract DavaFlowSet processSwitchKey(Value value, DavaFlowSet davaflowset);

    public void print(Object toPrint)
    {
        System.out.println(toPrint.toString());
    }

    public DavaFlowSet processCondition(ASTCondition cond, DavaFlowSet input)
    {
        if(cond instanceof ASTUnaryBinaryCondition)
            return processUnaryBinaryCondition((ASTUnaryBinaryCondition)cond, input);
        if(cond instanceof ASTAggregatedCondition)
        {
            ASTCondition left = ((ASTAggregatedCondition)cond).getLeftOp();
            DavaFlowSet output1 = processCondition(left, input);
            ASTCondition right = ((ASTAggregatedCondition)cond).getRightOp();
            DavaFlowSet output2 = processCondition(right, output1);
            return merge(output1, output2);
        } else
        {
            throw new RuntimeException("Unknown ASTCondition found in structred flow analysis");
        }
    }

    public DavaFlowSet process(Object body, DavaFlowSet input)
    {
        if(body instanceof ASTNode)
        {
            beforeSets.put(body, input);
            DavaFlowSet temp = processASTNode((ASTNode)body, input);
            afterSets.put(body, temp);
            return temp;
        }
        if(body instanceof Stmt)
        {
            beforeSets.put(body, input);
            DavaFlowSet result = processAbruptStatements((Stmt)body, input);
            afterSets.put(body, result);
            return result;
        }
        if(body instanceof AugmentedStmt)
        {
            AugmentedStmt as = (AugmentedStmt)body;
            Stmt s = as.get_Stmt();
            beforeSets.put(s, input);
            DavaFlowSet result = processAbruptStatements(s, input);
            afterSets.put(s, result);
            return result;
        }
        if(body instanceof List)
        {
            Iterator it = ((List)body).iterator();
            DavaFlowSet result = input;
            Object temp;
            for(; it.hasNext(); afterSets.put(temp, result))
            {
                temp = it.next();
                if(!(temp instanceof ASTNode))
                    throw new RuntimeException("Body sent to be processed by StructuredAnalysis contains a list which does not have ASTNodes");
                beforeSets.put(temp, result);
                result = processASTNode((ASTNode)temp, result);
            }

            return result;
        } else
        {
            throw new RuntimeException("Body sent to be processed by StructuredAnalysis is not a valid body");
        }
    }

    public DavaFlowSet processASTNode(ASTNode node, DavaFlowSet input)
    {
        if(node instanceof ASTDoWhileNode)
            return processASTDoWhileNode((ASTDoWhileNode)node, input);
        if(node instanceof ASTForLoopNode)
            return processASTForLoopNode((ASTForLoopNode)node, input);
        if(node instanceof ASTIfElseNode)
            return processASTIfElseNode((ASTIfElseNode)node, input);
        if(node instanceof ASTIfNode)
            return processASTIfNode((ASTIfNode)node, input);
        if(node instanceof ASTLabeledBlockNode)
            return processASTLabeledBlockNode((ASTLabeledBlockNode)node, input);
        if(node instanceof ASTMethodNode)
            return processASTMethodNode((ASTMethodNode)node, input);
        if(node instanceof ASTStatementSequenceNode)
            return processASTStatementSequenceNode((ASTStatementSequenceNode)node, input);
        if(node instanceof ASTSwitchNode)
            return processASTSwitchNode((ASTSwitchNode)node, input);
        if(node instanceof ASTSynchronizedBlockNode)
            return processASTSynchronizedBlockNode((ASTSynchronizedBlockNode)node, input);
        if(node instanceof ASTTryNode)
            return processASTTryNode((ASTTryNode)node, input);
        if(node instanceof ASTWhileNode)
            return processASTWhileNode((ASTWhileNode)node, input);
        if(node instanceof ASTUnconditionalLoopNode)
            return processASTUnconditionalLoopNode((ASTUnconditionalLoopNode)node, input);
        else
            throw new RuntimeException("processASTNode called using unknown node type");
    }

    public final DavaFlowSet processSingleSubBodyNode(ASTNode node, DavaFlowSet input)
    {
        List subBodies = node.get_SubBodies();
        if(subBodies.size() != 1)
        {
            throw new RuntimeException("processSingleSubBodyNode called with a node without one subBody");
        } else
        {
            List subBody = (List)subBodies.get(0);
            return process(subBody, input);
        }
    }

    public String getLabel(ASTNode node)
    {
        if(node instanceof ASTLabeledNode)
        {
            Object temp = ((ASTLabeledNode)node).get_Label();
            if(temp != null)
                return temp.toString();
        }
        return null;
    }

    public DavaFlowSet processAbruptStatements(Stmt s, DavaFlowSet input)
    {
        if((s instanceof ReturnStmt) || (s instanceof RetStmt) || (s instanceof ReturnVoidStmt))
            return NOPATH;
        if(s instanceof DAbruptStmt)
        {
            DAbruptStmt abStmt = (DAbruptStmt)s;
            if(!abStmt.is_Continue() && !abStmt.is_Break())
                throw new RuntimeException("Found a DAbruptStmt which is neither break nor continue!!");
            DavaFlowSet temp = NOPATH;
            SETNodeLabel nodeLabel = abStmt.getLabel();
            if(nodeLabel != null && nodeLabel.toString() != null)
            {
                if(abStmt.is_Continue())
                    temp.addToContinueList(nodeLabel.toString(), input);
                else
                if(abStmt.is_Break())
                    temp.addToBreakList(nodeLabel.toString(), input);
                else
                    throw new RuntimeException("Found abruptstmt which is neither break nor continue");
            } else
            if(abStmt.is_Continue())
                temp.addToImplicitContinues(abStmt, input);
            else
            if(abStmt.is_Break())
                temp.addToImplicitBreaks(abStmt, input);
            else
                throw new RuntimeException("Found abruptstmt which is neither break nor continue");
            return temp;
        } else
        {
            return processStatement(s, input);
        }
    }

    public DavaFlowSet processASTMethodNode(ASTMethodNode node, DavaFlowSet input)
    {
        DavaFlowSet temp = processSingleSubBodyNode(node, input);
        return temp;
    }

    public DavaFlowSet processASTStatementSequenceNode(ASTStatementSequenceNode node, DavaFlowSet input)
    {
        DavaFlowSet output = cloneFlowSet(input);
        Iterator iterator = node.getStatements().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            AugmentedStmt as = (AugmentedStmt)iterator.next();
            Stmt s = as.get_Stmt();
            output = process(s, output);
            if(DEBUG_STATEMENTS)
                System.out.println((new StringBuilder()).append("After Processing statement ").append(s).append(output.toString()).toString());
        } while(true);
        return output;
    }

    public DavaFlowSet processASTLabeledBlockNode(ASTLabeledBlockNode node, DavaFlowSet input)
    {
        DavaFlowSet output1 = processSingleSubBodyNode(node, input);
        String label = getLabel(node);
        return handleBreak(label, output1, node);
    }

    public DavaFlowSet processASTSynchronizedBlockNode(ASTSynchronizedBlockNode node, DavaFlowSet input)
    {
        input = processSynchronizedLocal(node.getLocal(), input);
        DavaFlowSet output = processSingleSubBodyNode(node, input);
        String label = getLabel(node);
        return handleBreak(label, output, node);
    }

    public DavaFlowSet processASTIfNode(ASTIfNode node, DavaFlowSet input)
    {
        input = processCondition(node.get_Condition(), input);
        DavaFlowSet output1 = processSingleSubBodyNode(node, input);
        DavaFlowSet output2 = merge(input, output1);
        String label = getLabel(node);
        DavaFlowSet temp = handleBreak(label, output2, node);
        if(DEBUG_IF)
            System.out.println((new StringBuilder()).append("Exiting if node").append(temp.toString()).toString());
        return temp;
    }

    public DavaFlowSet processASTIfElseNode(ASTIfElseNode node, DavaFlowSet input)
    {
        List subBodies = node.get_SubBodies();
        if(subBodies.size() != 2)
        {
            throw new RuntimeException("processASTIfElseNode called with a node without two subBodies");
        } else
        {
            List subBodyOne = (List)subBodies.get(0);
            List subBodyTwo = (List)subBodies.get(1);
            input = processCondition(node.get_Condition(), input);
            DavaFlowSet clonedInput = cloneFlowSet(input);
            DavaFlowSet output1 = process(subBodyOne, clonedInput);
            clonedInput = cloneFlowSet(input);
            DavaFlowSet output2 = process(subBodyTwo, clonedInput);
            DavaFlowSet temp = merge(output1, output2);
            String label = getLabel(node);
            output1 = handleBreak(label, temp, node);
            return output1;
        }
    }

    public DavaFlowSet processASTWhileNode(ASTWhileNode node, DavaFlowSet input)
    {
        DavaFlowSet lastin = null;
        DavaFlowSet initialInput = cloneFlowSet(input);
        String label = getLabel(node);
        DavaFlowSet output = null;
        input = processCondition(node.get_Condition(), input);
        if(DEBUG_WHILE)
            System.out.println((new StringBuilder()).append("Going int while (condition processed): ").append(input.toString()).toString());
        do
        {
            lastin = cloneFlowSet(input);
            output = processSingleSubBodyNode(node, input);
            output = handleContinue(label, output, node);
            input = merge(initialInput, output);
            input = processCondition(node.get_Condition(), input);
        } while(isDifferent(lastin, input));
        DavaFlowSet temp = handleBreak(label, input, node);
        if(DEBUG_WHILE)
            System.out.println((new StringBuilder()).append("Going out of while: ").append(temp.toString()).toString());
        return temp;
    }

    public DavaFlowSet processASTDoWhileNode(ASTDoWhileNode node, DavaFlowSet input)
    {
        DavaFlowSet lastin = null;
        DavaFlowSet output = null;
        DavaFlowSet initialInput = cloneFlowSet(input);
        String label = getLabel(node);
        if(DEBUG_WHILE)
            System.out.println((new StringBuilder()).append("Going into do-while: ").append(initialInput.toString()).toString());
        do
        {
            lastin = cloneFlowSet(input);
            output = processSingleSubBodyNode(node, input);
            output = handleContinue(label, output, node);
            output = processCondition(node.get_Condition(), output);
            input = merge(initialInput, output);
        } while(isDifferent(lastin, input));
        DavaFlowSet temp = handleBreak(label, output, node);
        if(DEBUG_WHILE)
            System.out.println((new StringBuilder()).append("Going out of do-while: ").append(temp.toString()).toString());
        return temp;
    }

    public DavaFlowSet processASTUnconditionalLoopNode(ASTUnconditionalLoopNode node, DavaFlowSet input)
    {
        DavaFlowSet initialInput = cloneFlowSet(input);
        DavaFlowSet lastin = null;
        if(DEBUG_WHILE)
            System.out.println((new StringBuilder()).append("Going into while(true): ").append(initialInput.toString()).toString());
        String label = getLabel(node);
        DavaFlowSet output = null;
        do
        {
            lastin = cloneFlowSet(input);
            output = processSingleSubBodyNode(node, input);
            output = handleContinue(label, output, node);
            input = merge(initialInput, output);
        } while(isDifferent(lastin, input));
        DavaFlowSet temp = getMergedBreakList(label, output, node);
        if(DEBUG_WHILE)
            System.out.println((new StringBuilder()).append("Going out of while(true): ").append(temp.toString()).toString());
        return temp;
    }

    public DavaFlowSet processASTForLoopNode(ASTForLoopNode node, DavaFlowSet input)
    {
        for(Iterator iterator = node.getInit().iterator(); iterator.hasNext();)
        {
            AugmentedStmt as = (AugmentedStmt)iterator.next();
            Stmt s = as.get_Stmt();
            input = process(s, input);
        }

        DavaFlowSet initialInput = cloneFlowSet(input);
        input = processCondition(node.get_Condition(), input);
        DavaFlowSet lastin = null;
        String label = getLabel(node);
        DavaFlowSet output2 = null;
        do
        {
            lastin = cloneFlowSet(input);
            DavaFlowSet output1 = processSingleSubBodyNode(node, input);
            output1 = handleContinue(label, output1, node);
            output2 = cloneFlowSet(output1);
            for(Iterator iterator1 = node.getUpdate().iterator(); iterator1.hasNext();)
            {
                AugmentedStmt as = (AugmentedStmt)iterator1.next();
                Stmt s = as.get_Stmt();
                output2 = process(s, output2);
            }

            input = merge(initialInput, output2);
            input = processCondition(node.get_Condition(), input);
        } while(isDifferent(lastin, input));
        return handleBreak(label, input, node);
    }

    public DavaFlowSet processASTSwitchNode(ASTSwitchNode node, DavaFlowSet input)
    {
        if(DEBUG)
            System.out.println((new StringBuilder()).append("Going into switch: ").append(input.toString()).toString());
        List indexList = node.getIndexList();
        Map index2BodyList = node.getIndex2BodyList();
        Iterator it = indexList.iterator();
        input = processSwitchKey(node.get_Key(), input);
        DavaFlowSet initialIn = cloneFlowSet(input);
        DavaFlowSet out = null;
        DavaFlowSet defaultOut = null;
        List toMergeBreaks = new ArrayList();
        do
        {
            if(!it.hasNext())
                break;
            Object currentIndex = it.next();
            List body = (List)index2BodyList.get(currentIndex);
            if(body != null)
            {
                out = process(body, input);
                toMergeBreaks.add(cloneFlowSet(out));
                if(currentIndex instanceof String)
                    defaultOut = out;
                input = merge(out, initialIn);
            }
        } while(true);
        DavaFlowSet output = null;
        if(out != null)
        {
            if(defaultOut != null)
                output = merge(defaultOut, out);
            else
                output = merge(initialIn, out);
        } else
        {
            output = initialIn;
        }
        String label = getLabel(node);
        List outList = new ArrayList();
        DavaFlowSet mset;
        for(Iterator iterator = toMergeBreaks.iterator(); iterator.hasNext(); outList.add(handleBreak(label, mset, node)))
            mset = (DavaFlowSet)iterator.next();

        DavaFlowSet finalOut = output;
        for(Iterator iterator1 = outList.iterator(); iterator1.hasNext();)
        {
            DavaFlowSet outIt = (DavaFlowSet)iterator1.next();
            finalOut = merge(finalOut, outIt);
        }

        if(DEBUG)
            System.out.println((new StringBuilder()).append("Going out of switch: ").append(finalOut.toString()).toString());
        return finalOut;
    }

    public DavaFlowSet processASTTryNode(ASTTryNode node, DavaFlowSet input)
    {
        if(DEBUG_TRY)
            System.out.println((new StringBuilder()).append("TRY START is:").append(input).toString());
        List tryBody = node.get_TryBody();
        DavaFlowSet tryBodyOutput = process(tryBody, input);
        DavaFlowSet inputCatch = newInitialFlow();
        if(DEBUG_TRY)
            System.out.println((new StringBuilder()).append("TRY initialFLOW is:").append(inputCatch).toString());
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
            if(DEBUG_TRY)
                System.out.println((new StringBuilder()).append("TRY handling breaks is:").append(temp).toString());
        }

        DavaFlowSet out = tryBodyOutput;
        for(Iterator iterator1 = outList.iterator(); iterator1.hasNext();)
        {
            DavaFlowSet co = (DavaFlowSet)iterator1.next();
            out = merge(out, co);
        }

        if(DEBUG_TRY)
            System.out.println((new StringBuilder()).append("TRY after merge outList is:").append(out).toString());
        for(Iterator iterator2 = catchOutput.iterator(); iterator2.hasNext();)
        {
            DavaFlowSet co = (DavaFlowSet)iterator2.next();
            out = merge(out, co);
        }

        if(DEBUG_TRY)
            System.out.println((new StringBuilder()).append("TRY END RESULT is:").append(out).toString());
        return out;
    }

    public DavaFlowSet merge(DavaFlowSet in1, DavaFlowSet in2)
    {
        if(MERGETYPE == 0)
            throw new RuntimeException("Use the setMergeType method to set the type of merge used in the analysis");
        DavaFlowSet out;
        if(in1 == NOPATH && in2 != NOPATH)
        {
            out = in2.clone();
            out.copyInternalDataFrom(in1);
            return out;
        }
        if(in1 != NOPATH && in2 == NOPATH)
        {
            out = in1.clone();
            out.copyInternalDataFrom(in2);
            return out;
        }
        if(in1 == NOPATH && in2 == NOPATH)
        {
            out = in1.clone();
            out.copyInternalDataFrom(in2);
            return out;
        }
        out = emptyFlowSet();
        if(MERGETYPE == 1)
            in1.union(in2, out);
        else
        if(MERGETYPE == 2)
            in1.intersection(in2, out);
        else
            throw new RuntimeException((new StringBuilder()).append("Merge type value").append(MERGETYPE).append(" not recognized").toString());
        out.copyInternalDataFrom(in1);
        out.copyInternalDataFrom(in2);
        return out;
    }

    public DavaFlowSet mergeExplicitAndImplicit(String label, DavaFlowSet output, List explicitSet, List implicitSet)
    {
        DavaFlowSet toReturn = output.clone();
        if(label != null && explicitSet != null && explicitSet.size() != 0)
        {
            Iterator it = explicitSet.iterator();
            for(toReturn = merge(output, (DavaFlowSet)it.next()); it.hasNext(); toReturn = merge(toReturn, (DavaFlowSet)it.next()));
        }
        if(implicitSet != null)
        {
            for(Iterator it = implicitSet.iterator(); it.hasNext();)
                toReturn = merge(toReturn, (DavaFlowSet)it.next());

        }
        return toReturn;
    }

    public DavaFlowSet handleBreak(String label, DavaFlowSet out, ASTNode node)
    {
        List explicitSet = out.getBreakSet(label);
        if(node == null)
        {
            throw new RuntimeException("ASTNode sent to handleBreak was null");
        } else
        {
            List implicitSet = out.getImplicitlyBrokenSets(node);
            return mergeExplicitAndImplicit(label, out, explicitSet, implicitSet);
        }
    }

    public DavaFlowSet handleContinue(String label, DavaFlowSet out, ASTNode node)
    {
        List explicitSet = out.getContinueSet(label);
        if(node == null)
        {
            throw new RuntimeException("ASTNode sent to handleContinue was null");
        } else
        {
            List implicitSet = out.getImplicitlyContinuedSets(node);
            return mergeExplicitAndImplicit(label, out, explicitSet, implicitSet);
        }
    }

    private DavaFlowSet getMergedBreakList(String label, DavaFlowSet output, ASTNode node)
    {
        List breakSet = output.getBreakSet(label);
        DavaFlowSet toReturn = null;
        if(breakSet == null)
            toReturn = NOPATH;
        else
        if(breakSet.size() == 0)
        {
            toReturn = NOPATH;
        } else
        {
            Iterator it = breakSet.iterator();
            for(toReturn = (DavaFlowSet)it.next(); it.hasNext(); toReturn = merge(toReturn, (DavaFlowSet)it.next()));
        }
        List implicitSet = output.getImplicitlyBrokenSets(node);
        if(implicitSet != null)
        {
            Iterator it = implicitSet.iterator();
            if(implicitSet.size() > 0)
                toReturn = (DavaFlowSet)it.next();
            while(it.hasNext()) 
                toReturn = merge(toReturn, (DavaFlowSet)it.next());
        }
        return toReturn;
    }

    public boolean isDifferent(DavaFlowSet oldObj, DavaFlowSet newObj)
    {
        return !oldObj.equals(newObj) || !oldObj.internalDataMatchesTo(newObj);
    }

    public DavaFlowSet getBeforeSet(Object beforeThis)
    {
        return (DavaFlowSet)beforeSets.get(beforeThis);
    }

    public DavaFlowSet getAfterSet(Object afterThis)
    {
        return (DavaFlowSet)afterSets.get(afterThis);
    }

    public void debug(String methodName, String debug)
    {
        if(DEBUG)
            System.out.println((new StringBuilder()).append("Class: StructuredAnalysis MethodName: ").append(methodName).append("    DEBUG: ").append(debug).toString());
    }

    public void debug(String debug)
    {
        if(DEBUG)
            System.out.println((new StringBuilder()).append("Class: StructuredAnalysis DEBUG: ").append(debug).toString());
    }

    public static boolean DEBUG = false;
    public static boolean DEBUG_IF = false;
    public static boolean DEBUG_WHILE = false;
    public static boolean DEBUG_STATEMENTS = false;
    public static boolean DEBUG_TRY = false;
    DavaFlowSet NOPATH;
    public int MERGETYPE;
    final int UNDEFINED = 0;
    final int UNION = 1;
    final int INTERSECTION = 2;
    HashMap beforeSets;
    HashMap afterSets;

}
