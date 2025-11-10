// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeTemplatePrinter.java

package soot.sootify;

import soot.*;

// Referenced classes of package soot.sootify:
//            TemplatePrinter

public class TypeTemplatePrinter extends TypeSwitch
{

    public void printAssign(String v, Type t)
    {
        String oldName = varName;
        varName = v;
        t.apply(this);
        varName = oldName;
    }

    public TypeTemplatePrinter(TemplatePrinter p)
    {
        this.p = p;
    }

    public void setVariableName(String name)
    {
        varName = name;
    }

    private void emit(String rhs)
    {
        p.println((new StringBuilder()).append("Type ").append(varName).append(" = ").append(rhs).append(';').toString());
    }

    private void emitSpecial(String type, String rhs)
    {
        p.println((new StringBuilder()).append(type).append(' ').append(varName).append(" = ").append(rhs).append(';').toString());
    }

    public void caseAnySubType(AnySubType t)
    {
        throw new IllegalArgumentException("cannot print this type");
    }

    public void caseArrayType(ArrayType t)
    {
        printAssign("baseType", t.getElementType());
        p.println((new StringBuilder()).append("int numDimensions=").append(t.numDimensions).append(';').toString());
        emit("ArrayType.v(baseType, numDimensions)");
    }

    public void caseBooleanType(BooleanType t)
    {
        emit("BooleanType.v()");
    }

    public void caseByteType(ByteType t)
    {
        emit("ByteType.v()");
    }

    public void caseCharType(CharType t)
    {
        emit("CharType.v()");
    }

    public void defaultCase(Type t)
    {
        throw new IllegalArgumentException("cannot print this type");
    }

    public void caseDoubleType(DoubleType t)
    {
        emit("DoubleType.v()");
    }

    public void caseErroneousType(ErroneousType t)
    {
        throw new IllegalArgumentException("cannot print this type");
    }

    public void caseFloatType(FloatType t)
    {
        emit("FloatType.v()");
    }

    public void caseIntType(IntType t)
    {
        emit("IntType.v()");
    }

    public void caseLongType(LongType t)
    {
        emit("LongType.v()");
    }

    public void caseNullType(NullType t)
    {
        emit("NullType.v()");
    }

    public void caseRefType(RefType t)
    {
        emitSpecial("RefType", (new StringBuilder()).append("RefType.v(\"").append(t.getClassName()).append("\")").toString());
    }

    public void caseShortType(ShortType t)
    {
        emit("ShortType.v()");
    }

    public void caseStmtAddressType(StmtAddressType t)
    {
        throw new IllegalArgumentException("cannot print this type");
    }

    public void caseUnknownType(UnknownType t)
    {
        throw new IllegalArgumentException("cannot print this type");
    }

    public void caseVoidType(VoidType t)
    {
        emit("VoidType.v()");
    }

    private String varName;
    private final TemplatePrinter p;
}
