// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UTF8Codec.scala

package scala.io;

import scala.*;
import scala.reflect.ClassTag$;

/**
 * @deprecated Class UTF8Codec$ is deprecated
 */

public final class UTF8Codec$
{

    public final int UNI_REPLACEMENT_CHAR()
    {
        return UNI_REPLACEMENT_CHAR;
    }

    public final byte[] UNI_REPLACEMENT_BYTES()
    {
        return UNI_REPLACEMENT_BYTES;
    }

    private UTF8Codec$()
    {
        UNI_REPLACEMENT_BYTES = (byte[])Array$.MODULE$.apply(Predef$.MODULE$.wrapByteArray(new byte[] {
            -17, -65, -67
        }), ClassTag$.MODULE$.Byte());
    }

    public static final UTF8Codec$ MODULE$ = this;
    private final int UNI_REPLACEMENT_CHAR = 65533;
    private final byte UNI_REPLACEMENT_BYTES[];

    static 
    {
        new UTF8Codec$();
    }
}
