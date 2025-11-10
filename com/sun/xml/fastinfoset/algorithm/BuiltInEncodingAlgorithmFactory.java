// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuiltInEncodingAlgorithmFactory.java

package com.sun.xml.fastinfoset.algorithm;

import com.sun.xml.fastinfoset.EncodingConstants;
import org.jvnet.fastinfoset.EncodingAlgorithmIndexes;

// Referenced classes of package com.sun.xml.fastinfoset.algorithm:
//            BuiltInEncodingAlgorithm, HexadecimalEncodingAlgorithm, BASE64EncodingAlgorithm, BooleanEncodingAlgorithm, 
//            ShortEncodingAlgorithm, IntEncodingAlgorithm, LongEncodingAlgorithm, FloatEncodingAlgorithm, 
//            DoubleEncodingAlgorithm, UUIDEncodingAlgorithm

public final class BuiltInEncodingAlgorithmFactory
{

    public BuiltInEncodingAlgorithmFactory()
    {
    }

    public static BuiltInEncodingAlgorithm getAlgorithm(int index)
    {
        return table[index];
    }

    private static final BuiltInEncodingAlgorithm table[];
    public static final HexadecimalEncodingAlgorithm hexadecimalEncodingAlgorithm;
    public static final BASE64EncodingAlgorithm base64EncodingAlgorithm;
    public static final BooleanEncodingAlgorithm booleanEncodingAlgorithm;
    public static final ShortEncodingAlgorithm shortEncodingAlgorithm;
    public static final IntEncodingAlgorithm intEncodingAlgorithm;
    public static final LongEncodingAlgorithm longEncodingAlgorithm;
    public static final FloatEncodingAlgorithm floatEncodingAlgorithm;
    public static final DoubleEncodingAlgorithm doubleEncodingAlgorithm;
    public static final UUIDEncodingAlgorithm uuidEncodingAlgorithm;

    static 
    {
        table = new BuiltInEncodingAlgorithm[10];
        hexadecimalEncodingAlgorithm = new HexadecimalEncodingAlgorithm();
        base64EncodingAlgorithm = new BASE64EncodingAlgorithm();
        booleanEncodingAlgorithm = new BooleanEncodingAlgorithm();
        shortEncodingAlgorithm = new ShortEncodingAlgorithm();
        intEncodingAlgorithm = new IntEncodingAlgorithm();
        longEncodingAlgorithm = new LongEncodingAlgorithm();
        floatEncodingAlgorithm = new FloatEncodingAlgorithm();
        doubleEncodingAlgorithm = new DoubleEncodingAlgorithm();
        uuidEncodingAlgorithm = new UUIDEncodingAlgorithm();
        table[0] = hexadecimalEncodingAlgorithm;
        table[1] = base64EncodingAlgorithm;
        table[2] = shortEncodingAlgorithm;
        table[3] = intEncodingAlgorithm;
        table[4] = longEncodingAlgorithm;
        table[5] = booleanEncodingAlgorithm;
        table[6] = floatEncodingAlgorithm;
        table[7] = doubleEncodingAlgorithm;
        table[8] = uuidEncodingAlgorithm;
    }
}
