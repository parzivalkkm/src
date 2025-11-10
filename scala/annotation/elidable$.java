// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   elidable.scala

package scala.annotation;

import scala.*;
import scala.collection.generic.GenMapFactory;
import scala.collection.immutable.Map;
import scala.runtime.BoxesRunTime;

public final class elidable$
{

    public final int ALL()
    {
        return 0x80000000;
    }

    public final int FINEST()
    {
        return 300;
    }

    public final int FINER()
    {
        return 400;
    }

    public final int FINE()
    {
        return 500;
    }

    public final int CONFIG()
    {
        return 700;
    }

    public final int INFO()
    {
        return 800;
    }

    public final int WARNING()
    {
        return 900;
    }

    public final int SEVERE()
    {
        return 1000;
    }

    public final int OFF()
    {
        return 0x7fffffff;
    }

    public final int MAXIMUM()
    {
        return 0x7fffffff;
    }

    public final int MINIMUM()
    {
        return 0x80000000;
    }

    public final int ASSERTION()
    {
        return 2000;
    }

    public Map byName()
    {
        return byName;
    }

    private elidable$()
    {
        MODULE$ = this;
        this;
        Predef$.MODULE$.Map();
        Predef$.MODULE$;
        Tuple2 atuple2[] = new Tuple2[12];
        atuple2;
        Predef$ predef$ = Predef$.MODULE$;
        Integer integer = BoxesRunTime.boxToInteger(300);
        scala.Predef.ArrowAssoc. 1 = scala.Predef.ArrowAssoc..MODULE$;
        atuple2[0] = new Tuple2("FINEST", integer);
        atuple2;
_L3:
        1;
        if(false) goto _L2; else goto _L1
_L1:
        break MISSING_BLOCK_LABEL_71;
_L2:
        Integer integer1;
        Predef$ predef$1 = Predef$.MODULE$;
        integer1 = BoxesRunTime.boxToInteger(400);
        scala.Predef.ArrowAssoc. 2 = scala.Predef.ArrowAssoc..MODULE$;
          goto _L3
        new Tuple2("FINER", integer1);
        JVM INSTR aastore ;
        JVM INSTR dup ;
        break MISSING_BLOCK_LABEL_85;
_L4:
        2;
        break MISSING_BLOCK_LABEL_103;
        Integer integer2;
        Predef$ predef$2 = Predef$.MODULE$;
        integer2 = BoxesRunTime.boxToInteger(500);
        scala.Predef.ArrowAssoc. 3 = scala.Predef.ArrowAssoc..MODULE$;
          goto _L4
        new Tuple2("FINE", integer2);
        JVM INSTR aastore ;
        JVM INSTR dup ;
        break MISSING_BLOCK_LABEL_117;
_L5:
        3;
        break MISSING_BLOCK_LABEL_135;
        Integer integer3;
        Predef$ predef$3 = Predef$.MODULE$;
        integer3 = BoxesRunTime.boxToInteger(700);
        scala.Predef.ArrowAssoc. 4 = scala.Predef.ArrowAssoc..MODULE$;
          goto _L5
        new Tuple2("CONFIG", integer3);
        JVM INSTR aastore ;
        JVM INSTR dup ;
        break MISSING_BLOCK_LABEL_149;
_L6:
        4;
        break MISSING_BLOCK_LABEL_167;
        Integer integer4;
        Predef$ predef$4 = Predef$.MODULE$;
        integer4 = BoxesRunTime.boxToInteger(800);
        scala.Predef.ArrowAssoc. 5 = scala.Predef.ArrowAssoc..MODULE$;
          goto _L6
        new Tuple2("INFO", integer4);
        JVM INSTR aastore ;
        JVM INSTR dup ;
        break MISSING_BLOCK_LABEL_181;
_L7:
        5;
        break MISSING_BLOCK_LABEL_199;
        Integer integer5;
        Predef$ predef$5 = Predef$.MODULE$;
        integer5 = BoxesRunTime.boxToInteger(900);
        scala.Predef.ArrowAssoc. 6 = scala.Predef.ArrowAssoc..MODULE$;
          goto _L7
        new Tuple2("WARNING", integer5);
        JVM INSTR aastore ;
        JVM INSTR dup ;
        break MISSING_BLOCK_LABEL_214;
_L8:
        6;
        break MISSING_BLOCK_LABEL_232;
        Integer integer6;
        Predef$ predef$6 = Predef$.MODULE$;
        integer6 = BoxesRunTime.boxToInteger(1000);
        scala.Predef.ArrowAssoc. 7 = scala.Predef.ArrowAssoc..MODULE$;
          goto _L8
        new Tuple2("SEVERE", integer6);
        JVM INSTR aastore ;
        JVM INSTR dup ;
          goto _L9
_L11:
        7;
          goto _L10
_L9:
        Predef$ predef$7 = Predef$.MODULE$;
          goto _L11
_L10:
        scala.Predef.ArrowAssoc..MODULE$.$minus$greater$extension("ASSERTION", BoxesRunTime.boxToInteger(2000));
        JVM INSTR aastore ;
        JVM INSTR dup ;
        8;
        scala.Predef.ArrowAssoc..MODULE$.$minus$greater$extension(Predef$.MODULE$.any2ArrowAssoc("ALL"), BoxesRunTime.boxToInteger(0x80000000));
        JVM INSTR aastore ;
        JVM INSTR dup ;
        9;
        scala.Predef.ArrowAssoc..MODULE$.$minus$greater$extension(Predef$.MODULE$.any2ArrowAssoc("OFF"), BoxesRunTime.boxToInteger(0x7fffffff));
        JVM INSTR aastore ;
        JVM INSTR dup ;
        10;
        scala.Predef.ArrowAssoc..MODULE$.$minus$greater$extension(Predef$.MODULE$.any2ArrowAssoc("MAXIMUM"), BoxesRunTime.boxToInteger(0x7fffffff));
        JVM INSTR aastore ;
        JVM INSTR dup ;
        11;
        scala.Predef.ArrowAssoc..MODULE$.$minus$greater$extension(Predef$.MODULE$.any2ArrowAssoc("MINIMUM"), BoxesRunTime.boxToInteger(0x80000000));
        JVM INSTR aastore ;
        (Object[]);
        wrapRefArray();
        apply();
        (Map);
        byName;
    }

    public static final elidable$ MODULE$;
    private final int ALL;
    private final int FINEST;
    private final int FINER;
    private final int FINE;
    private final int CONFIG;
    private final int INFO;
    private final int WARNING;
    private final int SEVERE;
    private final int OFF;
    private final int MAXIMUM;
    private final int MINIMUM;
    private final int ASSERTION;
    private final Map byName;

    static 
    {
        new elidable$();
    }
}
