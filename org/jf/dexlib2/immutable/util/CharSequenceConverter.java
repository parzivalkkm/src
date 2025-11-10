// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CharSequenceConverter.java

package org.jf.dexlib2.immutable.util;

import com.google.common.collect.ImmutableList;
import org.jf.util.ImmutableConverter;

public final class CharSequenceConverter
{

    private CharSequenceConverter()
    {
    }

    public static ImmutableList immutableStringList(Iterable iterable)
    {
        return CONVERTER.toList(iterable);
    }

    private static final ImmutableConverter CONVERTER = new ImmutableConverter() {

        protected boolean isImmutable(CharSequence item)
        {
            return item instanceof String;
        }

        protected String makeImmutable(CharSequence item)
        {
            return item.toString();
        }

        protected volatile Object makeImmutable(Object obj)
        {
            return makeImmutable((CharSequence)obj);
        }

        protected volatile boolean isImmutable(Object obj)
        {
            return isImmutable((CharSequence)obj);
        }

    }
;

}
