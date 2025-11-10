// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstantFieldValueFinder.java

package soot.dava.toolkits.base.AST.interProcedural;

import java.io.PrintStream;
import java.util.*;
import soot.*;
import soot.dava.DavaBody;
import soot.dava.DecompilationException;
import soot.dava.internal.AST.ASTNode;
import soot.dava.toolkits.base.AST.traversals.AllDefinitionsFinder;
import soot.jimple.*;
import soot.tagkit.*;
import soot.util.Chain;

public class ConstantFieldValueFinder
{

    public ConstantFieldValueFinder(Chain classes)
    {
        appClasses = classes;
        debug("ConstantFieldValueFinder -- applyAnalyses", "computing Method Summaries");
        computeFieldToValuesAssignedList();
        valuesForPrimTypeFields();
    }

    public HashMap getFieldsWithConstantValues()
    {
        return primTypeFieldValueToUse;
    }

    public HashMap getClassNameFieldNameToSootFieldMapping()
    {
        return classNameFieldNameToSootFieldMapping;
    }

    private void valuesForPrimTypeFields()
    {
label0:
        {
            Iterator iterator = appClasses.iterator();
            do
            {
                if(!iterator.hasNext())
                    break label0;
                SootClass s = (SootClass)iterator.next();
                debug("\nvaluesforPrimTypeFields", (new StringBuilder()).append("Processing class ").append(s.getName()).toString());
                String declaringClass = s.getName();
                Iterator iterator1 = s.getFields().iterator();
label1:
                do
                {
                    String combined;
                    NumericConstant tempConstant;
label2:
                    {
                        if(!iterator1.hasNext())
                            break label1;
                        SootField f = (SootField)iterator1.next();
                        Type fieldType = f.getType();
                        if(!(fieldType instanceof PrimType))
                            continue;
                        combined = (new StringBuilder()).append(declaringClass).append(combiner).append(f.getName()).toString();
                        classNameFieldNameToSootFieldMapping.put(combined, f);
                        Object value = null;
                        if(fieldType instanceof DoubleType)
                        {
                            DoubleConstantValueTag t = (DoubleConstantValueTag)f.getTag("DoubleConstantValueTag");
                            if(t != null)
                                value = Double.valueOf(t.getDoubleValue());
                        } else
                        if(fieldType instanceof FloatType)
                        {
                            FloatConstantValueTag t = (FloatConstantValueTag)f.getTag("FloatConstantValueTag");
                            if(t != null)
                                value = Float.valueOf(t.getFloatValue());
                        } else
                        if(fieldType instanceof LongType)
                        {
                            LongConstantValueTag t = (LongConstantValueTag)f.getTag("LongConstantValueTag");
                            if(t != null)
                                value = Long.valueOf(t.getLongValue());
                        } else
                        if(fieldType instanceof CharType)
                        {
                            IntegerConstantValueTag t = (IntegerConstantValueTag)f.getTag("IntegerConstantValueTag");
                            if(t != null)
                                value = Integer.valueOf(t.getIntValue());
                        } else
                        if(fieldType instanceof BooleanType)
                        {
                            IntegerConstantValueTag t = (IntegerConstantValueTag)f.getTag("IntegerConstantValueTag");
                            if(t != null)
                                value = Boolean.valueOf(t.getIntValue() != 0);
                        } else
                        if((fieldType instanceof IntType) || (fieldType instanceof ByteType) || (fieldType instanceof ShortType))
                        {
                            IntegerConstantValueTag t = (IntegerConstantValueTag)f.getTag("IntegerConstantValueTag");
                            if(t != null)
                                value = Integer.valueOf(t.getIntValue());
                        }
                        if(value != null)
                        {
                            debug((new StringBuilder()).append("TAGGED value found for field: ").append(combined).toString());
                            primTypeFieldValueToUse.put(combined, value);
                            continue;
                        }
                        ArrayList values = (ArrayList)fieldToValues.get(combined);
                        if(values == null)
                        {
                            if(fieldType instanceof DoubleType)
                                value = Double.valueOf(0.0D);
                            else
                            if(fieldType instanceof FloatType)
                                value = Float.valueOf(0.0F);
                            else
                            if(fieldType instanceof LongType)
                                value = Long.valueOf(0L);
                            else
                            if(fieldType instanceof BooleanType)
                                value = Boolean.valueOf(false);
                            else
                            if((fieldType instanceof IntType) || (fieldType instanceof ByteType) || (fieldType instanceof ShortType) || (fieldType instanceof CharType))
                                value = Integer.valueOf(0);
                            else
                                throw new DecompilationException("Unknown primitive type...please report to developer");
                            primTypeFieldValueToUse.put(combined, value);
                            debug((new StringBuilder()).append("DEFAULT value for field: ").append(combined).toString());
                            continue;
                        }
                        debug((new StringBuilder()).append("CHECKING USER ASSIGNED VALUES FOR: ").append(combined).toString());
                        tempConstant = null;
                        Iterator iterator2 = values.iterator();
                        Value val;
label3:
                        do
                            do
                            {
                                if(!iterator2.hasNext())
                                    break label2;
                                val = (Value)iterator2.next();
                                if(!(val instanceof NumericConstant))
                                {
                                    tempConstant = null;
                                    debug("Not numeric constant hence giving up");
                                    break label2;
                                }
                                if(tempConstant != null)
                                    continue label3;
                                tempConstant = (NumericConstant)val;
                            } while(true);
                        while(tempConstant.equals(val));
                        tempConstant = null;
                    }
                    if(tempConstant != null)
                        if(tempConstant instanceof LongConstant)
                        {
                            long tempVal = ((LongConstant)tempConstant).value;
                            if(Long.compare(tempVal, 0L) == 0)
                                primTypeFieldValueToUse.put(combined, Long.valueOf(tempVal));
                            else
                                debug((new StringBuilder()).append("Not assigning the agreed value since that is not the default value for ").append(combined).toString());
                        } else
                        if(tempConstant instanceof DoubleConstant)
                        {
                            double tempVal = ((DoubleConstant)tempConstant).value;
                            if(Double.compare(tempVal, 0.0D) == 0)
                                primTypeFieldValueToUse.put(combined, Double.valueOf(tempVal));
                            else
                                debug((new StringBuilder()).append("Not assigning the agreed value since that is not the default value for ").append(combined).toString());
                        } else
                        if(tempConstant instanceof FloatConstant)
                        {
                            float tempVal = ((FloatConstant)tempConstant).value;
                            if(Float.compare(tempVal, 0.0F) == 0)
                                primTypeFieldValueToUse.put(combined, Float.valueOf(tempVal));
                            else
                                debug((new StringBuilder()).append("Not assigning the agreed value since that is not the default value for ").append(combined).toString());
                        } else
                        if(tempConstant instanceof IntConstant)
                        {
                            int tempVal = ((IntConstant)tempConstant).value;
                            if(Integer.compare(tempVal, 0) == 0)
                            {
                                SootField tempField = (SootField)classNameFieldNameToSootFieldMapping.get(combined);
                                if(tempField.getType() instanceof BooleanType)
                                    primTypeFieldValueToUse.put(combined, Boolean.valueOf(false));
                                else
                                    primTypeFieldValueToUse.put(combined, Integer.valueOf(tempVal));
                            } else
                            {
                                debug((new StringBuilder()).append("Not assigning the agreed value since that is not the default value for ").append(combined).toString());
                            }
                        } else
                        {
                            throw new DecompilationException("Un handled Numberic Constant....report to programmer");
                        }
                } while(true);
            } while(true);
        }
    }

    private void computeFieldToValuesAssignedList()
    {
        for(Iterator iterator = appClasses.iterator(); iterator.hasNext();)
        {
            SootClass s = (SootClass)iterator.next();
            debug("\ncomputeMethodSummaries", (new StringBuilder()).append("Processing class ").append(s.getName()).toString());
            Iterator methodIt = s.methodIterator();
            while(methodIt.hasNext()) 
            {
                SootMethod m = (SootMethod)methodIt.next();
                if(m.hasActiveBody())
                {
                    DavaBody body = (DavaBody)m.getActiveBody();
                    ASTNode AST = (ASTNode)body.getUnits().getFirst();
                    AllDefinitionsFinder defFinder = new AllDefinitionsFinder();
                    AST.apply(defFinder);
                    Iterator iterator1 = defFinder.getAllDefs().iterator();
                    while(iterator1.hasNext()) 
                    {
                        DefinitionStmt stmt = (DefinitionStmt)iterator1.next();
                        Value left = stmt.getLeftOp();
                        if(left instanceof FieldRef)
                        {
                            debug((new StringBuilder()).append("computeMethodSummaries method: ").append(m.getName()).toString(), (new StringBuilder()).append("Field ref is: ").append(left).toString());
                            FieldRef ref = (FieldRef)left;
                            SootField field = ref.getField();
                            if(field.getType() instanceof PrimType)
                            {
                                String fieldName = field.getName();
                                String declaringClass = field.getDeclaringClass().getName();
                                debug((new StringBuilder()).append("\tField Name: ").append(fieldName).toString());
                                debug((new StringBuilder()).append("\tField DeclaringClass: ").append(declaringClass).toString());
                                String combined = (new StringBuilder()).append(declaringClass).append(combiner).append(fieldName).toString();
                                ArrayList valueList = (ArrayList)fieldToValues.get(combined);
                                if(valueList == null)
                                {
                                    valueList = new ArrayList();
                                    fieldToValues.put(combined, valueList);
                                }
                                valueList.add(stmt.getRightOp());
                            }
                        }
                    }
                }
            }
        }

    }

    public void printConstantValueFields()
    {
        System.out.println("\n\n Printing Constant Value Fields (method: printConstantValueFields)");
        Iterator iterator = primTypeFieldValueToUse.keySet().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            String combined = (String)iterator.next();
            int temp = combined.indexOf(combiner, 0);
            if(temp > 0)
                System.out.println((new StringBuilder()).append("Class: ").append(combined.substring(0, temp)).append(" Field: ").append(combined.substring(temp + combiner.length())).append(" Value: ").append(primTypeFieldValueToUse.get(combined)).toString());
        } while(true);
    }

    public void debug(String s, String s1)
    {
    }

    public void debug(String s)
    {
    }

    public final boolean DEBUG = false;
    public static String combiner = "_$p$g_";
    private final HashMap classNameFieldNameToSootFieldMapping = new HashMap();
    private final HashMap fieldToValues = new HashMap();
    private final HashMap primTypeFieldValueToUse = new HashMap();
    private final Chain appClasses;

}
