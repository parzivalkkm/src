// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Field.java

package org.jf.dexlib2.iface;

import java.util.Set;
import org.jf.dexlib2.iface.reference.FieldReference;
import org.jf.dexlib2.iface.value.EncodedValue;

// Referenced classes of package org.jf.dexlib2.iface:
//            Member

public interface Field
    extends FieldReference, Member
{

    public abstract String getDefiningClass();

    public abstract String getName();

    public abstract String getType();

    public abstract int getAccessFlags();

    public abstract EncodedValue getInitialValue();

    public abstract Set getAnnotations();

    public abstract Set getHiddenApiRestrictions();
}
