// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Escaper.java

package com.google.common.escape;

import com.google.common.base.Function;

public abstract class Escaper
{

    protected Escaper()
    {
    }

    public abstract String escape(String s);

    public final Function asFunction()
    {
        return asFunction;
    }

    private final Function asFunction = new Function() {

        public String apply(String from)
        {
            return escape(from);
        }

        public volatile Object apply(Object obj)
        {
            return apply((String)obj);
        }

        final Escaper this$0;

            
            {
                this.this$0 = Escaper.this;
                super();
            }
    }
;
}
