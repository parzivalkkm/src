// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BPrimitiveCastInst.java

package soot.baf.internal;

import soot.*;
import soot.baf.InstSwitch;
import soot.baf.PrimitiveCastInst;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractInst

public class BPrimitiveCastInst extends AbstractInst
    implements PrimitiveCastInst
{

    public BPrimitiveCastInst(Type fromType, Type toType)
    {
        if(fromType instanceof NullType)
        {
            throw new RuntimeException((new StringBuilder()).append("invalid fromType ").append(fromType).toString());
        } else
        {
            this.fromType = fromType;
            this.toType = toType;
            return;
        }
    }

    public Object clone()
    {
        return new BPrimitiveCastInst(getFromType(), toType);
    }

    public int getInCount()
    {
        return 1;
    }

    public int getInMachineCount()
    {
        return AbstractJasminClass.sizeOfType(fromType);
    }

    public int getOutCount()
    {
        return 1;
    }

    public int getOutMachineCount()
    {
        return AbstractJasminClass.sizeOfType(toType);
    }

    public Type getFromType()
    {
        return fromType;
    }

    public void setFromType(Type t)
    {
        fromType = t;
    }

    public Type getToType()
    {
        return toType;
    }

    public void setToType(Type t)
    {
        toType = t;
    }

    public final String getName()
    {
        TypeSwitch sw = new TypeSwitch() {

            public void defaultCase(Type ty)
            {
                throw new RuntimeException((new StringBuilder()).append("invalid fromType ").append(fromType).toString());
            }

            public void caseDoubleType(DoubleType ty)
            {
                if(IntType.v().equals(toType))
                    setResult("d2i");
                else
                if(LongType.v().equals(toType))
                    setResult("d2l");
                else
                if(FloatType.v().equals(toType))
                    setResult("d2f");
                else
                    throw new RuntimeException((new StringBuilder()).append("invalid toType from double: ").append(toType).toString());
            }

            public void caseFloatType(FloatType ty)
            {
                if(IntType.v().equals(toType))
                    setResult("f2i");
                else
                if(LongType.v().equals(toType))
                    setResult("f2l");
                else
                if(DoubleType.v().equals(toType))
                    setResult("f2d");
                else
                    throw new RuntimeException((new StringBuilder()).append("invalid toType from float: ").append(toType).toString());
            }

            public void caseIntType(IntType ty)
            {
                emitIntToTypeCast();
            }

            public void caseBooleanType(BooleanType ty)
            {
                emitIntToTypeCast();
            }

            public void caseByteType(ByteType ty)
            {
                emitIntToTypeCast();
            }

            public void caseCharType(CharType ty)
            {
                emitIntToTypeCast();
            }

            public void caseShortType(ShortType ty)
            {
                emitIntToTypeCast();
            }

            private void emitIntToTypeCast()
            {
                if(ByteType.v().equals(toType))
                    setResult("i2b");
                else
                if(CharType.v().equals(toType))
                    setResult("i2c");
                else
                if(ShortType.v().equals(toType))
                    setResult("i2s");
                else
                if(FloatType.v().equals(toType))
                    setResult("i2f");
                else
                if(LongType.v().equals(toType))
                    setResult("i2l");
                else
                if(DoubleType.v().equals(toType))
                    setResult("i2d");
                else
                if(IntType.v().equals(toType))
                    setResult("");
                else
                if(BooleanType.v().equals(toType))
                    setResult("");
                else
                    throw new RuntimeException((new StringBuilder()).append("invalid toType from int: ").append(toType).toString());
            }

            public void caseLongType(LongType ty)
            {
                if(IntType.v().equals(toType))
                    setResult("l2i");
                else
                if(FloatType.v().equals(toType))
                    setResult("l2f");
                else
                if(DoubleType.v().equals(toType))
                    setResult("l2d");
                else
                    throw new RuntimeException((new StringBuilder()).append("invalid toType from long: ").append(toType).toString());
            }

            final BPrimitiveCastInst this$0;

            
            {
                this.this$0 = BPrimitiveCastInst.this;
                super();
            }
        }
;
        fromType.apply(sw);
        return (String)sw.getResult();
    }

    public String toString()
    {
        return (new StringBuilder()).append(getName()).append(getParameters()).toString();
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).casePrimitiveCastInst(this);
    }

    Type fromType;
    protected Type toType;
}
