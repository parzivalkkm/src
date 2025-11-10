// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DeInliningFinalFields.java

package soot.dava.toolkits.base.AST.transformations;

import java.util.*;
import soot.*;
import soot.dava.DavaBody;
import soot.dava.internal.AST.*;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.internal.javaRep.DStaticFieldRef;
import soot.dava.toolkits.base.AST.analysis.DepthFirstAdapter;
import soot.jimple.*;
import soot.tagkit.*;
import soot.util.Chain;

public class DeInliningFinalFields extends DepthFirstAdapter
{

    public DeInliningFinalFields()
    {
        sootClass = null;
        sootMethod = null;
    }

    public DeInliningFinalFields(boolean verbose)
    {
        super(verbose);
        sootClass = null;
        sootMethod = null;
    }

    public void inASTMethodNode(ASTMethodNode node)
    {
        sootMethod = node.getDavaBody().getMethod();
        sootClass = sootMethod.getDeclaringClass();
        finalFields = new HashMap();
        ArrayList fieldChain = new ArrayList();
        for(Iterator iterator = Scene.v().getApplicationClasses().iterator(); iterator.hasNext();)
        {
            SootClass tempClass = (SootClass)iterator.next();
            Iterator iterator2 = tempClass.getFields().iterator();
            while(iterator2.hasNext()) 
            {
                SootField next = (SootField)iterator2.next();
                fieldChain.add(next);
            }
        }

        Iterator iterator1 = fieldChain.iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            SootField f = (SootField)iterator1.next();
            if(f.isFinal())
            {
                Type fieldType = f.getType();
                if((fieldType instanceof DoubleType) && f.hasTag("DoubleConstantValueTag"))
                {
                    double val = ((DoubleConstantValueTag)f.getTag("DoubleConstantValueTag")).getDoubleValue();
                    finalFields.put(Double.valueOf(val), f);
                } else
                if((fieldType instanceof FloatType) && f.hasTag("FloatConstantValueTag"))
                {
                    float val = ((FloatConstantValueTag)f.getTag("FloatConstantValueTag")).getFloatValue();
                    finalFields.put(Float.valueOf(val), f);
                } else
                if((fieldType instanceof LongType) && f.hasTag("LongConstantValueTag"))
                {
                    long val = ((LongConstantValueTag)f.getTag("LongConstantValueTag")).getLongValue();
                    finalFields.put(Long.valueOf(val), f);
                } else
                if((fieldType instanceof CharType) && f.hasTag("IntegerConstantValueTag"))
                {
                    int val = ((IntegerConstantValueTag)f.getTag("IntegerConstantValueTag")).getIntValue();
                    finalFields.put(Integer.valueOf(val), f);
                } else
                if((fieldType instanceof BooleanType) && f.hasTag("IntegerConstantValueTag"))
                {
                    int val = ((IntegerConstantValueTag)f.getTag("IntegerConstantValueTag")).getIntValue();
                    if(val == 0)
                        finalFields.put(Boolean.valueOf(false), f);
                    else
                        finalFields.put(Boolean.valueOf(true), f);
                } else
                if(((fieldType instanceof IntType) || (fieldType instanceof ByteType) || (fieldType instanceof ShortType)) && f.hasTag("IntegerConstantValueTag"))
                {
                    int val = ((IntegerConstantValueTag)f.getTag("IntegerConstantValueTag")).getIntValue();
                    finalFields.put(Integer.valueOf(val), f);
                } else
                if(f.hasTag("StringConstantValueTag"))
                {
                    String val = ((StringConstantValueTag)f.getTag("StringConstantValueTag")).getStringValue();
                    finalFields.put(val, f);
                }
            }
        } while(true);
    }

    private boolean isConstant(Value val)
    {
        return (val instanceof StringConstant) || (val instanceof DoubleConstant) || (val instanceof FloatConstant) || (val instanceof IntConstant) || (val instanceof LongConstant);
    }

    public void inASTSynchronizedBlockNode(ASTSynchronizedBlockNode astsynchronizedblocknode)
    {
    }

    public void checkAndSwitch(ValueBox valBox)
    {
        Value val = valBox.getValue();
        Object finalField = check(val);
        if(finalField != null)
        {
            SootField field = (SootField)finalField;
            if(sootClass.declaresField(field.getName(), field.getType()))
            {
                if(valBox.canContainValue(new DStaticFieldRef(field.makeRef(), true)))
                    valBox.setValue(new DStaticFieldRef(field.makeRef(), true));
            } else
            if(valBox.canContainValue(new DStaticFieldRef(field.makeRef(), true)))
                valBox.setValue(new DStaticFieldRef(field.makeRef(), false));
        }
    }

    public Object check(Value val)
    {
        Object finalField;
        String myString;
        Integer myInt;
        {
            finalField = null;
            if(!isConstant(val))
                break MISSING_BLOCK_LABEL_397;
            if(val instanceof StringConstant)
            {
                myString = ((StringConstant)val).toString();
                myString = myString.substring(1, myString.length() - 1);
                finalField = finalFields.get(myString);
                break MISSING_BLOCK_LABEL_397;
            }
            if(val instanceof DoubleConstant)
            {
                finalField = finalFields.get(Double.valueOf(((DoubleConstant)val).value));
                break MISSING_BLOCK_LABEL_397;
            }
            if(val instanceof FloatConstant)
            {
                finalField = finalFields.get(Float.valueOf(((FloatConstant)val).value));
                break MISSING_BLOCK_LABEL_397;
            }
            if(val instanceof LongConstant)
            {
                finalField = finalFields.get(Long.valueOf(((LongConstant)val).value));
                break MISSING_BLOCK_LABEL_397;
            }
            if(!(val instanceof IntConstant))
                break MISSING_BLOCK_LABEL_397;
            myString = ((IntConstant)val).toString();
            if(myString.length() == 0)
                return null;
            try
            {
                if(myString.charAt(0) != '\'')
                    break MISSING_BLOCK_LABEL_190;
                if(myString.length() < 2)
                    return null;
            }
            catch(Exception e)
            {
                return finalField;
            }
        }
        myInt = Integer.valueOf(myString.charAt(1));
        break MISSING_BLOCK_LABEL_203;
        myInt = Integer.valueOf(myString);
        break MISSING_BLOCK_LABEL_203;
        Type valType = ((IntConstant)val).getType();
        if(valType instanceof ByteType)
            finalField = finalFields.get(myInt);
        else
        if(valType instanceof IntType)
        {
            String s = myString;
            byte byte0 = -1;
            switch(s.hashCode())
            {
            case 97196323: 
                if(s.equals("false"))
                    byte0 = 0;
                break;

            case 3569038: 
                if(s.equals("true"))
                    byte0 = 1;
                break;
            }
            switch(byte0)
            {
            case 0: // '\0'
                finalField = finalFields.get(Boolean.valueOf(false));
                break;

            case 1: // '\001'
                finalField = finalFields.get(Boolean.valueOf(true));
                break;

            default:
                finalField = finalFields.get(myInt);
                break;
            }
        } else
        if(valType instanceof ShortType)
            finalField = finalFields.get(myInt);
        return finalField;
    }

    public void inASTSwitchNode(ASTSwitchNode node)
    {
        Value val = node.get_Key();
        if(isConstant(val))
        {
            checkAndSwitch(node.getKeyBox());
            return;
        }
        ValueBox tempBox;
        for(Iterator iterator = val.getUseBoxes().iterator(); iterator.hasNext(); checkAndSwitch(tempBox))
            tempBox = (ValueBox)iterator.next();

    }

    public void inASTStatementSequenceNode(ASTStatementSequenceNode node)
    {
        for(Iterator iterator = node.getStatements().iterator(); iterator.hasNext();)
        {
            AugmentedStmt as = (AugmentedStmt)iterator.next();
            Stmt s = as.get_Stmt();
            Iterator iterator1 = s.getUseBoxes().iterator();
            while(iterator1.hasNext()) 
            {
                ValueBox tempBox = (ValueBox)iterator1.next();
                checkAndSwitch(tempBox);
            }
        }

    }

    public void inASTForLoopNode(ASTForLoopNode node)
    {
        for(Iterator iterator = node.getInit().iterator(); iterator.hasNext();)
        {
            AugmentedStmt as = (AugmentedStmt)iterator.next();
            Stmt s = as.get_Stmt();
            Iterator iterator2 = s.getUseBoxes().iterator();
            while(iterator2.hasNext()) 
            {
                ValueBox tempBox = (ValueBox)iterator2.next();
                checkAndSwitch(tempBox);
            }
        }

        ASTCondition cond = node.get_Condition();
        checkConditionalUses(cond, node);
        for(Iterator iterator1 = node.getUpdate().iterator(); iterator1.hasNext();)
        {
            AugmentedStmt as = (AugmentedStmt)iterator1.next();
            Stmt s = as.get_Stmt();
            Iterator iterator3 = s.getUseBoxes().iterator();
            while(iterator3.hasNext()) 
            {
                ValueBox tempBox = (ValueBox)iterator3.next();
                checkAndSwitch(tempBox);
            }
        }

    }

    public void checkConditionalUses(Object cond, ASTNode node)
    {
        if(cond instanceof ASTAggregatedCondition)
        {
            checkConditionalUses(((ASTAggregatedCondition)cond).getLeftOp(), node);
            checkConditionalUses(((ASTAggregatedCondition)cond).getRightOp(), node);
            return;
        }
        if(cond instanceof ASTBinaryCondition)
        {
            Value val = ((ASTBinaryCondition)cond).getConditionExpr();
            ValueBox tempBox;
            for(Iterator iterator = val.getUseBoxes().iterator(); iterator.hasNext(); checkAndSwitch(tempBox))
                tempBox = (ValueBox)iterator.next();

        }
    }

    public void inASTIfNode(ASTIfNode node)
    {
        ASTCondition cond = node.get_Condition();
        checkConditionalUses(cond, node);
    }

    public void inASTIfElseNode(ASTIfElseNode node)
    {
        ASTCondition cond = node.get_Condition();
        checkConditionalUses(cond, node);
    }

    public void inASTWhileNode(ASTWhileNode node)
    {
        ASTCondition cond = node.get_Condition();
        checkConditionalUses(cond, node);
    }

    public void inASTDoWhileNode(ASTDoWhileNode node)
    {
        ASTCondition cond = node.get_Condition();
        checkConditionalUses(cond, node);
    }

    private SootClass sootClass;
    private SootMethod sootMethod;
    private HashMap finalFields;
}
