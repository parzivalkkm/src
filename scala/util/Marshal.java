// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Marshal.scala

package scala.util;

import java.io.IOException;
import scala.reflect.ClassTag;

// Referenced classes of package scala.util:
//            Marshal$

public final class Marshal
{

    public static Object load(byte abyte0[], ClassTag classtag)
        throws IOException, ClassCastException, ClassNotFoundException
    {
        return Marshal$.MODULE$.load(abyte0, classtag);
    }

    public static byte[] dump(Object obj, ClassTag classtag)
    {
        return Marshal$.MODULE$.dump(obj, classtag);
    }
}
