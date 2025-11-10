// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Source.java

package org.graphstream.stream;


// Referenced classes of package org.graphstream.stream:
//            Sink, AttributeSink, ElementSink

public interface Source
{

    public abstract void addSink(Sink sink);

    public abstract void removeSink(Sink sink);

    public abstract void addAttributeSink(AttributeSink attributesink);

    public abstract void removeAttributeSink(AttributeSink attributesink);

    public abstract void addElementSink(ElementSink elementsink);

    public abstract void removeElementSink(ElementSink elementsink);

    public abstract void clearElementSinks();

    public abstract void clearAttributeSinks();

    public abstract void clearSinks();
}
