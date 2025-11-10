// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Type.java

package polyglot.types;


// Referenced classes of package polyglot.types:
//            Qualifier, Resolver, ArrayType, ClassType, 
//            NullType, ReferenceType, PrimitiveType

public interface Type
    extends Qualifier
{

    public abstract String translate(Resolver resolver);

    public abstract ArrayType arrayOf();

    public abstract ArrayType arrayOf(int i);

    public abstract ClassType toClass();

    public abstract NullType toNull();

    public abstract ReferenceType toReference();

    public abstract PrimitiveType toPrimitive();

    public abstract ArrayType toArray();

    public abstract boolean isSubtype(Type type);

    public abstract boolean descendsFrom(Type type);

    public abstract boolean isCastValid(Type type);

    public abstract boolean isImplicitCastValid(Type type);

    public abstract boolean numericConversionValid(Object obj);

    public abstract boolean numericConversionValid(long l);

    public abstract boolean isSubtypeImpl(Type type);

    public abstract boolean descendsFromImpl(Type type);

    public abstract boolean isCastValidImpl(Type type);

    public abstract boolean isImplicitCastValidImpl(Type type);

    public abstract boolean numericConversionValidImpl(Object obj);

    public abstract boolean numericConversionValidImpl(long l);

    public abstract boolean isPrimitive();

    public abstract boolean isVoid();

    public abstract boolean isBoolean();

    public abstract boolean isChar();

    public abstract boolean isByte();

    public abstract boolean isShort();

    public abstract boolean isInt();

    public abstract boolean isLong();

    public abstract boolean isFloat();

    public abstract boolean isDouble();

    public abstract boolean isIntOrLess();

    public abstract boolean isLongOrLess();

    public abstract boolean isNumeric();

    public abstract boolean isReference();

    public abstract boolean isNull();

    public abstract boolean isArray();

    public abstract boolean isClass();

    public abstract boolean isThrowable();

    public abstract boolean isUncheckedException();

    public abstract boolean isComparable(Type type);

    public abstract String toString();
}
