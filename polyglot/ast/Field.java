// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Field.java

package polyglot.ast;

import polyglot.types.FieldInstance;

// Referenced classes of package polyglot.ast:
//            Variable, Receiver

public interface Field
    extends Variable
{

    public abstract FieldInstance fieldInstance();

    public abstract Field fieldInstance(FieldInstance fieldinstance);

    public abstract Receiver target();

    public abstract Field target(Receiver receiver);

    public abstract boolean isTargetImplicit();

    public abstract Field targetImplicit(boolean flag);

    public abstract String name();

    public abstract Field name(String s);
}
