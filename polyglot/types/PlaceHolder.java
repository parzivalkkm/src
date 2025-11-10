// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PlaceHolder.java

package polyglot.types;

import java.io.Serializable;

// Referenced classes of package polyglot.types:
//            TypeSystem, TypeObject

public interface PlaceHolder
    extends Serializable
{

    public abstract TypeObject resolve(TypeSystem typesystem);
}
