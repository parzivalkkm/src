// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldUtil.java

package org.jf.dexlib2.util;

import com.google.common.base.Predicate;
import org.jf.dexlib2.AccessFlags;
import org.jf.dexlib2.iface.Field;

public final class FieldUtil
{

    public static boolean isStatic(Field field)
    {
        return AccessFlags.STATIC.isSet(field.getAccessFlags());
    }

    private FieldUtil()
    {
    }

    public static Predicate FIELD_IS_STATIC = new Predicate() {

        public boolean apply(Field input)
        {
            return input != null && FieldUtil.isStatic(input);
        }

        public volatile boolean apply(Object obj)
        {
            return apply((Field)obj);
        }

    }
;
    public static Predicate FIELD_IS_INSTANCE = new Predicate() {

        public boolean apply(Field input)
        {
            return input != null && !FieldUtil.isStatic(input);
        }

        public volatile boolean apply(Object obj)
        {
            return apply((Field)obj);
        }

    }
;

}
