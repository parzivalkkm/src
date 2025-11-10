// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeSwitch.java

package soot;


// Referenced classes of package soot:
//            ITypeSwitch, ArrayType, BooleanType, ByteType, 
//            CharType, DoubleType, FloatType, IntType, 
//            LongType, RefType, ShortType, StmtAddressType, 
//            UnknownType, VoidType, AnySubType, NullType, 
//            ErroneousType, Type

public class TypeSwitch
    implements ITypeSwitch
{

    public TypeSwitch()
    {
    }

    public void caseArrayType(ArrayType t)
    {
        defaultCase(t);
    }

    public void caseBooleanType(BooleanType t)
    {
        defaultCase(t);
    }

    public void caseByteType(ByteType t)
    {
        defaultCase(t);
    }

    public void caseCharType(CharType t)
    {
        defaultCase(t);
    }

    public void caseDoubleType(DoubleType t)
    {
        defaultCase(t);
    }

    public void caseFloatType(FloatType t)
    {
        defaultCase(t);
    }

    public void caseIntType(IntType t)
    {
        defaultCase(t);
    }

    public void caseLongType(LongType t)
    {
        defaultCase(t);
    }

    public void caseRefType(RefType t)
    {
        defaultCase(t);
    }

    public void caseShortType(ShortType t)
    {
        defaultCase(t);
    }

    public void caseStmtAddressType(StmtAddressType t)
    {
        defaultCase(t);
    }

    public void caseUnknownType(UnknownType t)
    {
        defaultCase(t);
    }

    public void caseVoidType(VoidType t)
    {
        defaultCase(t);
    }

    public void caseAnySubType(AnySubType t)
    {
        defaultCase(t);
    }

    public void caseNullType(NullType t)
    {
        defaultCase(t);
    }

    public void caseErroneousType(ErroneousType t)
    {
        defaultCase(t);
    }

    public void defaultCase(Type type)
    {
    }

    /**
     * @deprecated Method caseDefault is deprecated
     */

    public void caseDefault(Type type)
    {
    }

    public void setResult(Object result)
    {
        this.result = result;
    }

    public Object getResult()
    {
        return result;
    }

    Object result;
}
