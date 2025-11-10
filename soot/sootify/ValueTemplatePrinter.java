// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ValueTemplatePrinter.java

package soot.sootify;

import java.util.*;
import soot.*;
import soot.jimple.*;

// Referenced classes of package soot.sootify:
//            TypeTemplatePrinter, TemplatePrinter

public class ValueTemplatePrinter
    implements JimpleValueSwitch
{

    public ValueTemplatePrinter(TemplatePrinter p)
    {
        this.p = p;
        ttp = new TypeTemplatePrinter(p);
        varnamesAlreadyUsed.add("b");
        varnamesAlreadyUsed.add("m");
        varnamesAlreadyUsed.add("units");
    }

    public String printValueAssignment(Value value, String varName)
    {
        suggestVariableName(varName);
        value.apply(this);
        return getLastAssignedVarName();
    }

    private transient void printConstant(Value v, String ops[])
    {
        String stmtClassName = v.getClass().getSimpleName();
        p.print((new StringBuilder()).append("Value ").append(varName).append(" = ").toString());
        p.printNoIndent(stmtClassName);
        p.printNoIndent(".v(");
        int i = 1;
        String as[] = ops;
        int j = as.length;
        for(int k = 0; k < j; k++)
        {
            String op = as[k];
            p.printNoIndent(op);
            if(i < ops.length)
                p.printNoIndent(",");
            i++;
        }

        p.printNoIndent(")");
        p.printlnNoIndent(";");
    }

    private transient void printExpr(Value v, String ops[])
    {
        String stmtClassName = v.getClass().getSimpleName();
        if(stmtClassName.charAt(0) == 'J')
            stmtClassName = stmtClassName.substring(1);
        p.print((new StringBuilder()).append("Value ").append(varName).append(" = ").toString());
        printFactoryMethodCall(stmtClassName, ops);
        p.printlnNoIndent(";");
    }

    private transient void printFactoryMethodCall(String stmtClassName, String ops[])
    {
        p.printNoIndent("Jimple.v().new");
        p.printNoIndent(stmtClassName);
        p.printNoIndent("(");
        int i = 1;
        String as[] = ops;
        int j = as.length;
        for(int k = 0; k < j; k++)
        {
            String op = as[k];
            p.printNoIndent(op);
            if(i < ops.length)
                p.printNoIndent(",");
            i++;
        }

        p.printNoIndent(")");
    }

    public void suggestVariableName(String name)
    {
        String actualName = name;
        int i = 0;
        do
        {
            actualName = (new StringBuilder()).append(name).append(i).toString();
            i++;
        } while(varnamesAlreadyUsed.contains(actualName));
        varName = actualName;
        varnamesAlreadyUsed.add(actualName);
    }

    public String getLastAssignedVarName()
    {
        return varName;
    }

    public void caseDoubleConstant(DoubleConstant v)
    {
        printConstant(v, new String[] {
            Double.toString(v.value)
        });
    }

    public void caseFloatConstant(FloatConstant v)
    {
        printConstant(v, new String[] {
            Float.toString(v.value)
        });
    }

    public void caseIntConstant(IntConstant v)
    {
        printConstant(v, new String[] {
            Integer.toString(v.value)
        });
    }

    public void caseLongConstant(LongConstant v)
    {
        printConstant(v, new String[] {
            Long.toString(v.value)
        });
    }

    public void caseNullConstant(NullConstant v)
    {
        printConstant(v, new String[0]);
    }

    public void caseStringConstant(StringConstant v)
    {
        printConstant(v, new String[] {
            (new StringBuilder()).append("\"").append(v.value).append("\"").toString()
        });
    }

    public void caseClassConstant(ClassConstant v)
    {
        printConstant(v, new String[] {
            (new StringBuilder()).append("\"").append(v.value).append("\"").toString()
        });
    }

    public void caseAddExpr(AddExpr v)
    {
        printBinaryExpr(v);
    }

    public void caseMethodHandle(MethodHandle handle)
    {
        throw new UnsupportedOperationException("we have not yet determined how to print Java 7 method handles");
    }

    public void caseMethodType(MethodType type)
    {
        throw new UnsupportedOperationException("we have not yet determined how to print Java 8 method handles");
    }

    private void printBinaryExpr(BinopExpr v)
    {
        String className = v.getClass().getSimpleName();
        if(className.charAt(0) == 'J')
            className = className.substring(1);
        String oldName = varName;
        String v1 = printValueAssignment(v.getOp1(), "left");
        String v2 = printValueAssignment(v.getOp2(), "right");
        p.println((new StringBuilder()).append("Value ").append(oldName).append(" = Jimple.v().new").append(className).append("(").append(v1).append(",").append(v2).append(");").toString());
        varName = oldName;
    }

    public void caseAndExpr(AndExpr v)
    {
        printBinaryExpr(v);
    }

    public void caseCmpExpr(CmpExpr v)
    {
        printBinaryExpr(v);
    }

    public void caseCmpgExpr(CmpgExpr v)
    {
        printBinaryExpr(v);
    }

    public void caseCmplExpr(CmplExpr v)
    {
        printBinaryExpr(v);
    }

    public void caseDivExpr(DivExpr v)
    {
        printBinaryExpr(v);
    }

    public void caseEqExpr(EqExpr v)
    {
        printBinaryExpr(v);
    }

    public void caseNeExpr(NeExpr v)
    {
        printBinaryExpr(v);
    }

    public void caseGeExpr(GeExpr v)
    {
        printBinaryExpr(v);
    }

    public void caseGtExpr(GtExpr v)
    {
        printBinaryExpr(v);
    }

    public void caseLeExpr(LeExpr v)
    {
        printBinaryExpr(v);
    }

    public void caseLtExpr(LtExpr v)
    {
        printBinaryExpr(v);
    }

    public void caseMulExpr(MulExpr v)
    {
        printBinaryExpr(v);
    }

    public void caseOrExpr(OrExpr v)
    {
        printBinaryExpr(v);
    }

    public void caseRemExpr(RemExpr v)
    {
        printBinaryExpr(v);
    }

    public void caseShlExpr(ShlExpr v)
    {
        printBinaryExpr(v);
    }

    public void caseShrExpr(ShrExpr v)
    {
        printBinaryExpr(v);
    }

    public void caseUshrExpr(UshrExpr v)
    {
        printBinaryExpr(v);
    }

    public void caseSubExpr(SubExpr v)
    {
        printBinaryExpr(v);
    }

    public void caseXorExpr(XorExpr v)
    {
        printBinaryExpr(v);
    }

    public void caseInterfaceInvokeExpr(InterfaceInvokeExpr v)
    {
        printInvokeExpr(v);
    }

    private void printInvokeExpr(InvokeExpr v)
    {
        p.openBlock();
        String oldName = varName;
        SootMethodRef method = v.getMethodRef();
        SootMethod m = method.resolve();
        if(!m.isStatic())
        {
            Local base = (Local)((InstanceInvokeExpr)v).getBase();
            p.println((new StringBuilder()).append("Local base = localByName(b,\"").append(base.getName()).append("\");").toString());
        }
        p.println("List<Type> parameterTypes = new LinkedList<Type>();");
        int i = 0;
        for(Iterator iterator = m.getParameterTypes().iterator(); iterator.hasNext();)
        {
            Type t = (Type)iterator.next();
            ttp.setVariableName((new StringBuilder()).append("type").append(i).toString());
            t.apply(ttp);
            p.println((new StringBuilder()).append("parameterTypes.add(type").append(i).append(");").toString());
            i++;
        }

        ttp.setVariableName("returnType");
        m.getReturnType().apply(ttp);
        p.print("SootMethodRef methodRef = ");
        p.printNoIndent("Scene.v().makeMethodRef(");
        String className = m.getDeclaringClass().getName();
        p.printNoIndent((new StringBuilder()).append("Scene.v().getSootClass(\"").append(className).append("\"),").toString());
        p.printNoIndent((new StringBuilder()).append("\"").append(m.getName()).append("\",").toString());
        p.printNoIndent("parameterTypes,");
        p.printNoIndent("returnType,");
        p.printlnNoIndent((new StringBuilder()).append(m.isStatic()).append(");").toString());
        printExpr(v, new String[] {
            "base", "methodRef"
        });
        varName = oldName;
        p.closeBlock();
    }

    public void caseSpecialInvokeExpr(SpecialInvokeExpr v)
    {
        printInvokeExpr(v);
    }

    public void caseStaticInvokeExpr(StaticInvokeExpr v)
    {
        printInvokeExpr(v);
    }

    public void caseVirtualInvokeExpr(VirtualInvokeExpr v)
    {
        printInvokeExpr(v);
    }

    public void caseDynamicInvokeExpr(DynamicInvokeExpr v)
    {
        printInvokeExpr(v);
    }

    public void caseCastExpr(CastExpr v)
    {
        String oldName = varName;
        suggestVariableName("type");
        String lhsName = varName;
        ttp.setVariableName(varName);
        v.getType().apply(ttp);
        String rhsName = printValueAssignment(v.getOp(), "op");
        p.println((new StringBuilder()).append("Value ").append(oldName).append(" = Jimple.v().newCastExpr(").append(lhsName).append(",").append(rhsName).append(");").toString());
        varName = oldName;
    }

    public void caseInstanceOfExpr(InstanceOfExpr v)
    {
        String oldName = varName;
        suggestVariableName("type");
        String lhsName = varName;
        ttp.setVariableName(varName);
        v.getType().apply(ttp);
        String rhsName = printValueAssignment(v.getOp(), "op");
        p.println((new StringBuilder()).append("Value ").append(oldName).append(" = Jimple.v().newInstanceOfExpr(").append(lhsName).append(",").append(rhsName).append(");").toString());
        varName = oldName;
    }

    public void caseNewArrayExpr(NewArrayExpr v)
    {
        String oldName = varName;
        Value size = v.getSize();
        suggestVariableName("size");
        String sizeName = varName;
        size.apply(this);
        suggestVariableName("type");
        String lhsName = varName;
        ttp.setVariableName(varName);
        v.getType().apply(ttp);
        p.println((new StringBuilder()).append("Value ").append(oldName).append(" = Jimple.v().newNewArrayExpr(").append(lhsName).append(", ").append(sizeName).append(");").toString());
        varName = oldName;
    }

    public void caseNewMultiArrayExpr(NewMultiArrayExpr v)
    {
        p.openBlock();
        String oldName = varName;
        ttp.setVariableName("arrayType");
        v.getType().apply(ttp);
        p.println("List<IntConstant> sizes = new LinkedList<IntConstant>();");
        int i = 0;
        for(Iterator iterator = v.getSizes().iterator(); iterator.hasNext(); p.println((new StringBuilder()).append("sizes.add(sizes").append(i).append(");").toString()))
        {
            Value s = (Value)iterator.next();
            suggestVariableName((new StringBuilder()).append("size").append(i).toString());
            s.apply(this);
            i++;
        }

        p.println((new StringBuilder()).append("Value ").append(oldName).append(" = Jimple.v().newNewMultiArrayExpr(arrayType, sizes);").toString());
        varName = oldName;
        p.closeBlock();
    }

    public void caseNewExpr(NewExpr v)
    {
        String oldName = varName;
        suggestVariableName("type");
        String typeName = varName;
        ttp.setVariableName(varName);
        v.getType().apply(ttp);
        p.println((new StringBuilder()).append("Value ").append(oldName).append(" = Jimple.v().newNewExpr(").append(typeName).append(");").toString());
        varName = oldName;
    }

    public void caseLengthExpr(LengthExpr v)
    {
        String oldName = varName;
        Value op = v.getOp();
        suggestVariableName("op");
        String opName = varName;
        op.apply(this);
        p.println((new StringBuilder()).append("Value ").append(oldName).append(" = Jimple.v().newLengthExpr(").append(opName).append(");").toString());
        varName = oldName;
    }

    public void caseNegExpr(NegExpr v)
    {
        String oldName = varName;
        Value op = v.getOp();
        suggestVariableName("op");
        String opName = varName;
        op.apply(this);
        p.println((new StringBuilder()).append("Value ").append(oldName).append(" = Jimple.v().newNegExpr(").append(opName).append(");").toString());
        varName = oldName;
    }

    public void caseArrayRef(ArrayRef v)
    {
        String oldName = varName;
        Value base = v.getBase();
        suggestVariableName("base");
        String baseName = varName;
        base.apply(this);
        Value index = v.getIndex();
        suggestVariableName("index");
        String indexName = varName;
        index.apply(this);
        p.println((new StringBuilder()).append("Value ").append(oldName).append(" = Jimple.v().newArrayRef(").append(baseName).append(", ").append(indexName).append(");").toString());
        varName = oldName;
    }

    public void caseStaticFieldRef(StaticFieldRef v)
    {
        printFieldRef(v);
    }

    private void printFieldRef(FieldRef v)
    {
        String refTypeName = v.getClass().getSimpleName();
        p.openBlock();
        String oldName = varName;
        SootField f = v.getField();
        ttp.setVariableName("type");
        f.getType().apply(ttp);
        p.print("SootFieldRef fieldRef = ");
        p.printNoIndent("Scene.v().makeFieldRef(");
        String className = f.getDeclaringClass().getName();
        p.printNoIndent((new StringBuilder()).append("Scene.v().getSootClass(\"").append(className).append("\"),").toString());
        p.printNoIndent((new StringBuilder()).append("\"").append(f.getName()).append("\",").toString());
        p.printNoIndent("type,");
        p.printNoIndent((new StringBuilder()).append(f.isStatic()).append(");").toString());
        p.println((new StringBuilder()).append("Value ").append(oldName).append(" = Jimple.v().new").append(refTypeName).append("(fieldRef);").toString());
        varName = oldName;
        p.closeBlock();
    }

    public void caseInstanceFieldRef(InstanceFieldRef v)
    {
        printFieldRef(v);
    }

    public void caseParameterRef(ParameterRef v)
    {
        String oldName = varName;
        Type paramType = v.getType();
        suggestVariableName("paramType");
        String paramTypeName = varName;
        ttp.setVariableName(paramTypeName);
        paramType.apply(ttp);
        suggestVariableName("number");
        p.println((new StringBuilder()).append("int ").append(varName).append("=").append(v.getIndex()).append(";").toString());
        p.println((new StringBuilder()).append("Value ").append(oldName).append(" = Jimple.v().newParameterRef(").append(paramTypeName).append(", ").append(varName).append(");").toString());
        varName = oldName;
    }

    public void caseCaughtExceptionRef(CaughtExceptionRef v)
    {
        p.println((new StringBuilder()).append("Value ").append(varName).append(" = Jimple.v().newCaughtExceptionRef();").toString());
    }

    public void caseThisRef(ThisRef v)
    {
        String oldName = varName;
        suggestVariableName("type");
        String typeName = varName;
        ttp.setVariableName(typeName);
        v.getType().apply(ttp);
        p.println((new StringBuilder()).append("Value ").append(oldName).append(" = Jimple.v().newThisRef(").append(typeName).append(");").toString());
        varName = oldName;
    }

    public void caseLocal(Local l)
    {
        String oldName = varName;
        p.println((new StringBuilder()).append("Local ").append(varName).append(" = localByName(b,\"").append(l.getName()).append("\");").toString());
        varName = oldName;
    }

    public void defaultCase(Object object)
    {
        throw new InternalError();
    }

    private final TemplatePrinter p;
    private final TypeTemplatePrinter ttp;
    private String varName;
    private final Set varnamesAlreadyUsed = new HashSet();
}
