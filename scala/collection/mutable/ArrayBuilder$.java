// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayBuilder.scala

package scala.collection.mutable;

import scala.Predef$;
import scala.Serializable;
import scala.reflect.ClassTag;

// Referenced classes of package scala.collection.mutable:
//            ArrayBuilder

public final class ArrayBuilder$
    implements Serializable
{

    public ArrayBuilder make(ClassTag evidence$1)
    {
        Class class1;
        ClassTag tag;
        Predef$ predef$ = Predef$.MODULE$;
        tag = (ClassTag)evidence$1;
        class1 = tag.runtimeClass();
        Byte.TYPE;
        if(Byte.TYPE != null)
            break MISSING_BLOCK_LABEL_33;
        JVM INSTR pop ;
        if(class1 != null)
            break MISSING_BLOCK_LABEL_52;
        break MISSING_BLOCK_LABEL_40;
        class1;
        equals();
        JVM INSTR ifeq 52;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_40;
_L2:
        break MISSING_BLOCK_LABEL_52;
        Object obj;
        obj = new ArrayBuilder.ofByte();
        break MISSING_BLOCK_LABEL_335;
        Short.TYPE;
        if(Short.TYPE != null)
            break MISSING_BLOCK_LABEL_67;
        JVM INSTR pop ;
        if(class1 != null)
            break MISSING_BLOCK_LABEL_86;
        break MISSING_BLOCK_LABEL_74;
        class1;
        equals();
        JVM INSTR ifeq 86;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_74;
_L4:
        break MISSING_BLOCK_LABEL_86;
        obj = new ArrayBuilder.ofShort();
        break MISSING_BLOCK_LABEL_335;
        Character.TYPE;
        if(Character.TYPE != null)
            break MISSING_BLOCK_LABEL_101;
        JVM INSTR pop ;
        if(class1 != null)
            break MISSING_BLOCK_LABEL_120;
        break MISSING_BLOCK_LABEL_108;
        class1;
        equals();
        JVM INSTR ifeq 120;
           goto _L5 _L6
_L5:
        break MISSING_BLOCK_LABEL_108;
_L6:
        break MISSING_BLOCK_LABEL_120;
        obj = new ArrayBuilder.ofChar();
        break MISSING_BLOCK_LABEL_335;
        Integer.TYPE;
        if(Integer.TYPE != null)
            break MISSING_BLOCK_LABEL_135;
        JVM INSTR pop ;
        if(class1 != null)
            break MISSING_BLOCK_LABEL_154;
        break MISSING_BLOCK_LABEL_142;
        class1;
        equals();
        JVM INSTR ifeq 154;
           goto _L7 _L8
_L7:
        break MISSING_BLOCK_LABEL_142;
_L8:
        break MISSING_BLOCK_LABEL_154;
        obj = new ArrayBuilder.ofInt();
        break MISSING_BLOCK_LABEL_335;
        Long.TYPE;
        if(Long.TYPE != null)
            break MISSING_BLOCK_LABEL_169;
        JVM INSTR pop ;
        if(class1 != null)
            break MISSING_BLOCK_LABEL_188;
        break MISSING_BLOCK_LABEL_176;
        class1;
        equals();
        JVM INSTR ifeq 188;
           goto _L9 _L10
_L9:
        break MISSING_BLOCK_LABEL_176;
_L10:
        break MISSING_BLOCK_LABEL_188;
        obj = new ArrayBuilder.ofLong();
        break MISSING_BLOCK_LABEL_335;
        Float.TYPE;
        if(Float.TYPE != null)
            break MISSING_BLOCK_LABEL_203;
        JVM INSTR pop ;
        if(class1 != null)
            break MISSING_BLOCK_LABEL_222;
        break MISSING_BLOCK_LABEL_210;
        class1;
        equals();
        JVM INSTR ifeq 222;
           goto _L11 _L12
_L11:
        break MISSING_BLOCK_LABEL_210;
_L12:
        break MISSING_BLOCK_LABEL_222;
        obj = new ArrayBuilder.ofFloat();
        break MISSING_BLOCK_LABEL_335;
        Double.TYPE;
        if(Double.TYPE != null)
            break MISSING_BLOCK_LABEL_237;
        JVM INSTR pop ;
        if(class1 != null)
            break MISSING_BLOCK_LABEL_256;
        break MISSING_BLOCK_LABEL_244;
        class1;
        equals();
        JVM INSTR ifeq 256;
           goto _L13 _L14
_L13:
        break MISSING_BLOCK_LABEL_244;
_L14:
        break MISSING_BLOCK_LABEL_256;
        obj = new ArrayBuilder.ofDouble();
        break MISSING_BLOCK_LABEL_335;
        Boolean.TYPE;
        if(Boolean.TYPE != null)
            break MISSING_BLOCK_LABEL_271;
        JVM INSTR pop ;
        if(class1 != null)
            break MISSING_BLOCK_LABEL_290;
        break MISSING_BLOCK_LABEL_278;
        class1;
        equals();
        JVM INSTR ifeq 290;
           goto _L15 _L16
_L15:
        break MISSING_BLOCK_LABEL_278;
_L16:
        break MISSING_BLOCK_LABEL_290;
        obj = new ArrayBuilder.ofBoolean();
        break MISSING_BLOCK_LABEL_335;
        Void.TYPE;
        if(Void.TYPE != null)
            break MISSING_BLOCK_LABEL_305;
        JVM INSTR pop ;
        if(class1 != null)
            break MISSING_BLOCK_LABEL_324;
        break MISSING_BLOCK_LABEL_312;
        class1;
        equals();
        JVM INSTR ifeq 324;
           goto _L17 _L18
_L17:
        break MISSING_BLOCK_LABEL_312;
_L18:
        break MISSING_BLOCK_LABEL_324;
        obj = new ArrayBuilder.ofUnit();
        break MISSING_BLOCK_LABEL_335;
        obj = new ArrayBuilder.ofRef(tag);
        return ((ArrayBuilder) (obj));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private ArrayBuilder$()
    {
    }

    public static final ArrayBuilder$ MODULE$ = this;

    static 
    {
        new ArrayBuilder$();
    }
}
