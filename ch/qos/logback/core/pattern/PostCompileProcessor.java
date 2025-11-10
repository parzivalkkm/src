// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PostCompileProcessor.java

package ch.qos.logback.core.pattern;

import ch.qos.logback.core.Context;

// Referenced classes of package ch.qos.logback.core.pattern:
//            Converter

public interface PostCompileProcessor
{

    public abstract void process(Context context, Converter converter);
}
