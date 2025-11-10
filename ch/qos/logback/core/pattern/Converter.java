// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Converter.java

package ch.qos.logback.core.pattern;


public abstract class Converter
{

    public Converter()
    {
    }

    public abstract String convert(Object obj);

    public void write(StringBuilder buf, Object event)
    {
        buf.append(convert(event));
    }

    public final void setNext(Converter next)
    {
        if(this.next != null)
        {
            throw new IllegalStateException("Next converter has been already set");
        } else
        {
            this.next = next;
            return;
        }
    }

    public final Converter getNext()
    {
        return next;
    }

    Converter next;
}
