// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CP.java

package soot.dava.toolkits.base.AST.structuredAnalysis;

import java.io.PrintStream;
import java.util.*;
import soot.*;
import soot.dava.DavaBody;
import soot.dava.DavaFlowAnalysisException;
import soot.dava.internal.AST.*;
import soot.dava.internal.javaRep.DNotExpr;
import soot.dava.toolkits.base.AST.interProcedural.ConstantFieldValueFinder;
import soot.jimple.*;

// Referenced classes of package soot.dava.toolkits.base.AST.structuredAnalysis:
//            StructuredAnalysis, CPFlowSet, CPVariable, CPTuple, 
//            DavaFlowSet, CPHelper

public class CP extends StructuredAnalysis
{

    public CP(ASTMethodNode analyze, HashMap constantFields, HashMap classNameFieldNameToSootFieldMapping)
    {
        constantFieldTuples = null;
        formals = null;
        locals = null;
        initialInput = null;
        methodNode = null;
        localClassName = null;
        methodNode = analyze;
        localClassName = analyze.getDavaBody().getMethod().getDeclaringClass().getName();
        createConstantFieldsList(constantFields, classNameFieldNameToSootFieldMapping);
        createInitialInput();
        CPFlowSet initialSet = new CPFlowSet();
        for(Iterator it = initialInput.iterator(); it.hasNext(); initialSet.add(it.next()));
        CPFlowSet result = (CPFlowSet)process(analyze, initialSet);
    }

    public void createInitialInput()
    {
        initialInput = new ArrayList();
        initialInput.addAll(constantFieldTuples);
        formals = new ArrayList();
        Collection col = methodNode.getDavaBody().get_ParamMap().values();
        Iterator it = col.iterator();
        do
        {
            if(!it.hasNext())
                break;
            Object temp = it.next();
            if(temp instanceof Local)
            {
                Local tempLocal = (Local)temp;
                if(tempLocal.getType() instanceof PrimType)
                {
                    CPVariable newVar = new CPVariable(tempLocal);
                    CPTuple newTuple = new CPTuple(localClassName, newVar, true);
                    initialInput.add(newTuple);
                    formals.add(newTuple);
                }
            }
        } while(true);
        List decLocals = methodNode.getDeclaredLocals();
        it = decLocals.iterator();
        locals = new ArrayList();
        do
        {
            if(!it.hasNext())
                break;
            Object temp = it.next();
            if(temp instanceof Local)
            {
                Local tempLocal = (Local)temp;
                Type localType = tempLocal.getType();
                if(localType instanceof PrimType)
                {
                    CPVariable newVar = new CPVariable(tempLocal);
                    Object value;
                    if(localType instanceof BooleanType)
                        value = new Boolean(false);
                    else
                    if(localType instanceof ByteType)
                        value = new Integer(0);
                    else
                    if(localType instanceof CharType)
                        value = new Integer(0);
                    else
                    if(localType instanceof DoubleType)
                        value = new Double(0.0D);
                    else
                    if(localType instanceof FloatType)
                        value = new Float(0.0F);
                    else
                    if(localType instanceof IntType)
                        value = new Integer(0);
                    else
                    if(localType instanceof LongType)
                        value = new Long(0L);
                    else
                    if(localType instanceof ShortType)
                        value = new Integer(0);
                    else
                        throw new DavaFlowAnalysisException("Unknown PrimType");
                    CPTuple newTuple = new CPTuple(localClassName, newVar, value);
                    locals.add(newTuple);
                }
            }
        } while(true);
    }

    private void createConstantFieldsList(HashMap constantFields, HashMap classNameFieldNameToSootFieldMapping)
    {
        constantFieldTuples = new ArrayList();
        for(Iterator it = constantFields.keySet().iterator(); it.hasNext();)
        {
            String combined = (String)it.next();
            int temp = combined.indexOf(ConstantFieldValueFinder.combiner, 0);
            if(temp > 0)
            {
                String className = combined.substring(0, temp);
                SootField field = (SootField)classNameFieldNameToSootFieldMapping.get(combined);
                if(field.getType() instanceof PrimType)
                {
                    Object value = constantFields.get(combined);
                    CPVariable var = new CPVariable(field);
                    CPTuple newTuples = new CPTuple(className, var, value);
                    constantFieldTuples.add(newTuples);
                }
            } else
            {
                throw new DavaFlowAnalysisException("Second argument of VariableValuePair not a variable");
            }
        }

    }

    public DavaFlowSet emptyFlowSet()
    {
        return new CPFlowSet();
    }

    public void setMergeType()
    {
        MERGETYPE = 2;
    }

    public DavaFlowSet newInitialFlow()
    {
        CPFlowSet flowSet = new CPFlowSet();
        ArrayList localsAndFormals = new ArrayList();
        localsAndFormals.addAll(formals);
        localsAndFormals.addAll(locals);
        CPTuple tempTuple;
        for(Iterator it = localsAndFormals.iterator(); it.hasNext(); flowSet.add(tempTuple))
        {
            tempTuple = ((CPTuple)it.next()).clone();
            if(!tempTuple.isTop())
                tempTuple.setTop();
        }

        for(Iterator it = constantFieldTuples.iterator(); it.hasNext(); flowSet.add(it.next()));
        return flowSet;
    }

    public DavaFlowSet cloneFlowSet(DavaFlowSet flowSet)
    {
        if(flowSet instanceof CPFlowSet)
            return ((CPFlowSet)flowSet).clone();
        else
            throw new RuntimeException((new StringBuilder()).append("cloneFlowSet not implemented for other flowSet types").append(flowSet.toString()).toString());
    }

    public DavaFlowSet processUnaryBinaryCondition(ASTUnaryBinaryCondition cond, DavaFlowSet input)
    {
        if(!(input instanceof CPFlowSet))
        {
            throw new RuntimeException((new StringBuilder()).append("processCondition is not implemented for other flowSet types").append(input.toString()).toString());
        } else
        {
            CPFlowSet inSet = (CPFlowSet)input;
            return inSet;
        }
    }

    public DavaFlowSet processSynchronizedLocal(Local local, DavaFlowSet input)
    {
        if(!(input instanceof CPFlowSet))
        {
            throw new RuntimeException((new StringBuilder()).append("processSynchronized  is not implemented for other flowSet types").append(input.toString()).toString());
        } else
        {
            DavaFlowSet inSet = input;
            return inSet;
        }
    }

    public DavaFlowSet processSwitchKey(Value key, DavaFlowSet input)
    {
        if(!(input instanceof CPFlowSet))
        {
            throw new RuntimeException((new StringBuilder()).append("processCondition is not implemented for other flowSet types").append(input.toString()).toString());
        } else
        {
            CPFlowSet inSet = (CPFlowSet)input;
            return inSet;
        }
    }

    public DavaFlowSet processStatement(Stmt s, DavaFlowSet input)
    {
        if(!(input instanceof CPFlowSet))
            throw new RuntimeException("processStatement is not implemented for other flowSet types");
        CPFlowSet inSet = (CPFlowSet)input;
        if(inSet == NOPATH || !(s instanceof DefinitionStmt))
            return inSet;
        DefinitionStmt defStmt = (DefinitionStmt)s;
        Value left = defStmt.getLeftOp();
        if(!(left instanceof Local) || !(((Local)left).getType() instanceof PrimType))
            return inSet;
        CPFlowSet toReturn = (CPFlowSet)cloneFlowSet(inSet);
        Object killedValue = killButGetValueForUse((Local)left, toReturn);
        Value right = defStmt.getRightOp();
        Object value = CPHelper.isAConstantValue(right);
        if(value != null)
        {
            if(left.getType() instanceof BooleanType)
            {
                Integer tempValue = (Integer)value;
                if(tempValue.intValue() == 0)
                    value = new Boolean(false);
                else
                    value = new Boolean(true);
            }
            addOrUpdate(toReturn, (Local)left, value);
        } else
        {
            handleMathematical(toReturn, (Local)left, right, killedValue);
        }
        return toReturn;
    }

    public Object killButGetValueForUse(Local left, CPFlowSet toReturn)
    {
        for(Iterator iterator = toReturn.iterator(); iterator.hasNext();)
        {
            CPTuple tempTuple = (CPTuple)iterator.next();
            if(tempTuple.getSootClassName().equals(localClassName) && tempTuple.containsLocal())
            {
                Local tempLocal = tempTuple.getVariable().getLocal();
                if(left.getName().equals(tempLocal.getName()))
                {
                    Object killedValue = tempTuple.getValue();
                    tempTuple.setTop();
                    return killedValue;
                }
            }
        }

        CPVariable newVar = new CPVariable(left);
        CPTuple newTuple = new CPTuple(localClassName, newVar, false);
        toReturn.add(newTuple);
        return null;
    }

    private void addOrUpdate(CPFlowSet toReturn, Local left, Object val)
    {
        CPVariable newVar = new CPVariable(left);
        CPTuple newTuple = new CPTuple(localClassName, newVar, val);
        toReturn.addIfNotPresent(newTuple);
    }

    private void handleMathematical(CPFlowSet toReturn, Local left, Value right, Object killedValue)
    {
        Object value = isANotTopConstantInInputSet(toReturn, right);
        if(value != null)
        {
            Object toSend = CPHelper.wrapperClassCloner(value);
            if(toSend != null)
                addOrUpdate(toReturn, left, toSend);
            return;
        }
        if(right instanceof BinopExpr)
        {
            Value op1 = ((BinopExpr)right).getOp1();
            Value op2 = ((BinopExpr)right).getOp2();
            Object op1Val = CPHelper.isAConstantValue(op1);
            Object op2Val = CPHelper.isAConstantValue(op2);
            if(op1Val == null)
                op1Val = isANotTopConstantInInputSet(toReturn, op1);
            if(op2Val == null)
                op2Val = isANotTopConstantInInputSet(toReturn, op2);
            if(op1 == left)
                op1Val = killedValue;
            if(op2 == left)
                op2Val = killedValue;
            if(op1Val != null && op2Val != null && (left.getType() instanceof IntType) && (op1Val instanceof Integer) && (op2Val instanceof Integer))
            {
                int op1IntValue = ((Integer)op1Val).intValue();
                int op2IntValue = ((Integer)op2Val).intValue();
                String tempStr = ((BinopExpr)right).getSymbol();
                if(tempStr.length() > 1)
                {
                    char symbol = tempStr.charAt(1);
                    int newValue = 0;
                    boolean set = false;
                    switch(symbol)
                    {
                    case 43: // '+'
                        newValue = op1IntValue + op2IntValue;
                        set = true;
                        break;

                    case 45: // '-'
                        newValue = op1IntValue - op2IntValue;
                        set = true;
                        break;

                    case 42: // '*'
                        newValue = op1IntValue * op2IntValue;
                        set = true;
                        break;
                    }
                    if(set)
                    {
                        Integer newValueObject = new Integer(newValue);
                        addOrUpdate(toReturn, left, newValueObject);
                        return;
                    }
                }
            }
        }
    }

    private Object isANotTopConstantInInputSet(CPFlowSet set, Value toCheck)
    {
label0:
        {
            if(!(toCheck instanceof Local) && !(toCheck instanceof FieldRef))
                break label0;
            String toCheckClassName = null;
            if(toCheck instanceof Local)
                toCheckClassName = localClassName;
            else
                toCheckClassName = ((FieldRef)toCheck).getField().getDeclaringClass().getName();
            Iterator iterator = set.iterator();
            CPTuple tempTuple;
            boolean tupleFound;
            do
            {
                do
                {
                    if(!iterator.hasNext())
                        break label0;
                    tempTuple = (CPTuple)iterator.next();
                } while(!tempTuple.getSootClassName().equals(toCheckClassName));
                tupleFound = false;
                if(tempTuple.containsLocal() && (toCheck instanceof Local))
                {
                    Local tempLocal = tempTuple.getVariable().getLocal();
                    if(tempLocal.getName().equals(((Local)toCheck).getName()))
                        tupleFound = true;
                } else
                if(tempTuple.containsField() && (toCheck instanceof FieldRef))
                {
                    SootField toCheckField = ((FieldRef)toCheck).getField();
                    SootField tempField = tempTuple.getVariable().getSootField();
                    if(tempField.getName().equals(toCheckField.getName()))
                        tupleFound = true;
                }
            } while(!tupleFound);
            if(tempTuple.isTop())
                return null;
            else
                return tempTuple.getValue();
        }
        return null;
    }

    public DavaFlowSet processASTIfNode(ASTIfNode node, DavaFlowSet input)
    {
        if(DEBUG_IF)
            System.out.println((new StringBuilder()).append("Processing if node using over-ridden process if method").append(input.toString()).toString());
        input = processCondition(node.get_Condition(), input);
        if(!(input instanceof CPFlowSet))
            throw new DavaFlowAnalysisException("not a flow set");
        CPFlowSet inputToBody = ((CPFlowSet)input).clone();
        CPTuple tuple = checkForValueHints(node.get_Condition(), inputToBody, false);
        if(tuple != null)
            inputToBody.addIfNotPresentButDontUpdate(tuple);
        DavaFlowSet output1 = processSingleSubBodyNode(node, inputToBody);
        if(DEBUG_IF)
            System.out.println((new StringBuilder()).append("\n\nINPUTS TO MERGE ARE input (original):").append(input.toString()).append("processingBody output:").append(output1.toString()).append("\n\n\n").toString());
        DavaFlowSet output2 = merge(input, output1);
        String label = getLabel(node);
        DavaFlowSet temp = handleBreak(label, output2, node);
        if(DEBUG_IF)
            System.out.println((new StringBuilder()).append("Exiting if node").append(temp.toString()).toString());
        return temp;
    }

    public DavaFlowSet processASTIfElseNode(ASTIfElseNode node, DavaFlowSet input)
    {
        if(DEBUG_IF)
            System.out.println((new StringBuilder()).append("Processing IF-ELSE node using over-ridden process if method").append(input.toString()).toString());
        if(!(input instanceof CPFlowSet))
            throw new DavaFlowAnalysisException("not a flow set");
        List subBodies = node.get_SubBodies();
        if(subBodies.size() != 2)
            throw new RuntimeException("processASTIfElseNode called with a node without two subBodies");
        List subBodyOne = (List)subBodies.get(0);
        List subBodyTwo = (List)subBodies.get(1);
        input = processCondition(node.get_Condition(), input);
        DavaFlowSet clonedInput = cloneFlowSet(input);
        CPTuple tuple = checkForValueHints(node.get_Condition(), (CPFlowSet)clonedInput, false);
        if(tuple != null)
            ((CPFlowSet)clonedInput).addIfNotPresentButDontUpdate(tuple);
        DavaFlowSet output1 = process(subBodyOne, clonedInput);
        clonedInput = cloneFlowSet(input);
        CPTuple tuple1 = checkForValueHints(node.get_Condition(), (CPFlowSet)clonedInput, true);
        if(tuple1 != null)
            ((CPFlowSet)clonedInput).addIfNotPresentButDontUpdate(tuple1);
        DavaFlowSet output2 = process(subBodyTwo, clonedInput);
        if(DEBUG_IF)
            System.out.println((new StringBuilder()).append("\n\n  IF-ELSE   INPUTS TO MERGE ARE input (if):").append(output1.toString()).append(" else:").append(output2.toString()).append("\n\n\n").toString());
        DavaFlowSet temp = merge(output1, output2);
        String label = getLabel(node);
        output1 = handleBreak(label, temp, node);
        if(DEBUG_IF)
            System.out.println((new StringBuilder()).append("Exiting ifelse node").append(output1.toString()).toString());
        return output1;
    }

    public CPTuple checkForValueHints(ASTCondition cond, CPFlowSet input, boolean isElseBranch)
    {
        if(cond instanceof ASTUnaryCondition)
        {
            ASTUnaryCondition unary = (ASTUnaryCondition)cond;
            Value unaryValue = unary.getValue();
            boolean NOTTED = false;
            if(unaryValue instanceof DNotExpr)
            {
                unaryValue = ((DNotExpr)unaryValue).getOp();
                NOTTED = true;
            }
            if(!(unaryValue instanceof Local))
                return null;
            CPVariable variable = new CPVariable((Local)unaryValue);
            if(!isElseBranch)
            {
                Boolean boolVal = new Boolean(!NOTTED);
                return new CPTuple(localClassName, variable, boolVal);
            } else
            {
                Boolean boolVal = new Boolean(NOTTED);
                return new CPTuple(localClassName, variable, boolVal);
            }
        }
        if(cond instanceof ASTBinaryCondition)
        {
            ASTBinaryCondition binary = (ASTBinaryCondition)cond;
            ConditionExpr expr = binary.getConditionExpr();
            Boolean equal = null;
            String symbol = expr.getSymbol();
            if(symbol.indexOf("==") > -1)
                equal = new Boolean(true);
            else
            if(symbol.indexOf("!=") > -1)
                equal = new Boolean(false);
            else
                return null;
            Value a = expr.getOp1();
            Value b = expr.getOp2();
            CPTuple tuple = createCPTupleIfPossible(a, b, input);
            if(tuple == null)
                return null;
            if(equal.booleanValue())
                if(!isElseBranch)
                    return tuple;
                else
                    return null;
            if(isElseBranch)
                return tuple;
            else
                return null;
        } else
        {
            return null;
        }
    }

    public CPTuple createCPTupleIfPossible(Value a, Value b, CPFlowSet input)
    {
        Object aVal = CPHelper.isAConstantValue(a);
        Object bVal = CPHelper.isAConstantValue(b);
        if(aVal != null && bVal != null)
            return null;
        CPVariable cpVar = null;
        Object constantToUse = null;
        if(aVal == null && bVal == null)
        {
            Object av1 = isANotTopConstantInInputSet(input, a);
            Object av2 = isANotTopConstantInInputSet(input, b);
            if(av1 == null && av2 == null)
                return null;
            if(av1 == null && av2 != null)
            {
                if(!(a instanceof Local) || !(((Local)a).getType() instanceof PrimType))
                    return null;
                cpVar = new CPVariable((Local)a);
                constantToUse = av2;
            } else
            if(av1 != null && av2 == null)
            {
                if(!(b instanceof Local) || !(((Local)b).getType() instanceof PrimType))
                    return null;
                cpVar = new CPVariable((Local)b);
                constantToUse = av1;
            }
        } else
        if(aVal != null && bVal == null)
        {
            if(!(b instanceof Local) || !(((Local)b).getType() instanceof PrimType))
                return null;
            cpVar = new CPVariable((Local)b);
            constantToUse = aVal;
        } else
        if(aVal == null && bVal != null)
        {
            if(!(a instanceof Local) || !(((Local)a).getType() instanceof PrimType))
                return null;
            cpVar = new CPVariable((Local)a);
            constantToUse = bVal;
        }
        if(cpVar != null && constantToUse != null)
        {
            if(cpVar.getLocal().getType() instanceof BooleanType)
            {
                if(!(constantToUse instanceof Integer))
                    return null;
                Integer tempValue = (Integer)constantToUse;
                if(tempValue.intValue() == 0)
                    constantToUse = new Boolean(false);
                else
                    constantToUse = new Boolean(true);
            }
            return new CPTuple(localClassName, cpVar, constantToUse);
        } else
        {
            return null;
        }
    }

    ArrayList constantFieldTuples;
    ArrayList formals;
    ArrayList locals;
    ArrayList initialInput;
    ASTMethodNode methodNode;
    String localClassName;
}
