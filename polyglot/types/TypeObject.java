// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeObject.java

package polyglot.types;

import java.io.Serializable;
import polyglot.util.Copy;
import polyglot.util.Position;

// Referenced classes of package polyglot.types:
//            TypeSystem

public interface TypeObject
    extends Copy, Serializable
{

    public abstract boolean isCanonical();

    public abstract TypeSystem typeSystem();

    public abstract Position position();

    public abstract boolean equalsImpl(TypeObject typeobject);
}
