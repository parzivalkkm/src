// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ITypeSwitch.java

package soot;

import soot.util.Switch;

// Referenced classes of package soot:
//            ArrayType, BooleanType, ByteType, CharType, 
//            DoubleType, FloatType, IntType, LongType, 
//            RefType, ShortType, StmtAddressType, UnknownType, 
//            VoidType, AnySubType, NullType, ErroneousType, 
//            Type

interface ITypeSwitch
    extends Switch
{

    public abstract void caseArrayType(ArrayType arraytype);

    public abstract void caseBooleanType(BooleanType booleantype);

    public abstract void caseByteType(ByteType bytetype);

    public abstract void caseCharType(CharType chartype);

    public abstract void caseDoubleType(DoubleType doubletype);

    public abstract void caseFloatType(FloatType floattype);

    public abstract void caseIntType(IntType inttype);

    public abstract void caseLongType(LongType longtype);

    public abstract void caseRefType(RefType reftype);

    public abstract void caseShortType(ShortType shorttype);

    public abstract void caseStmtAddressType(StmtAddressType stmtaddresstype);

    public abstract void caseUnknownType(UnknownType unknowntype);

    public abstract void caseVoidType(VoidType voidtype);

    public abstract void caseAnySubType(AnySubType anysubtype);

    public abstract void caseNullType(NullType nulltype);

    public abstract void caseErroneousType(ErroneousType erroneoustype);

    public abstract void defaultCase(Type type);

    /**
     * @deprecated Method caseDefault is deprecated
     */

    public abstract void caseDefault(Type type);
}
