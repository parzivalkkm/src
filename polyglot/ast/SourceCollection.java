// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SourceCollection.java

package polyglot.ast;

import java.util.List;

// Referenced classes of package polyglot.ast:
//            Node

public interface SourceCollection
    extends Node
{

    public abstract List sources();

    public abstract SourceCollection sources(List list);
}
