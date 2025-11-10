// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableStartLocal.java

package org.jf.dexlib2.immutable.debug;

import org.jf.dexlib2.DebugItemType;
import org.jf.dexlib2.base.reference.BaseStringReference;
import org.jf.dexlib2.base.reference.BaseTypeReference;
import org.jf.dexlib2.iface.debug.StartLocal;
import org.jf.dexlib2.iface.reference.StringReference;
import org.jf.dexlib2.iface.reference.TypeReference;

// Referenced classes of package org.jf.dexlib2.immutable.debug:
//            ImmutableDebugItem

public class ImmutableStartLocal extends ImmutableDebugItem
    implements StartLocal
{

    public ImmutableStartLocal(int codeAddress, int register, String name, String type, String signature)
    {
        super(codeAddress);
        this.register = register;
        this.name = name;
        this.type = type;
        this.signature = signature;
    }

    public static ImmutableStartLocal of(StartLocal startLocal)
    {
        if(startLocal instanceof ImmutableStartLocal)
            return (ImmutableStartLocal)startLocal;
        else
            return new ImmutableStartLocal(startLocal.getCodeAddress(), startLocal.getRegister(), startLocal.getName(), startLocal.getType(), startLocal.getSignature());
    }

    public int getRegister()
    {
        return register;
    }

    public StringReference getNameReference()
    {
        return name != null ? new BaseStringReference() {

            public String getString()
            {
                return name;
            }

            final ImmutableStartLocal this$0;

            
            {
                this.this$0 = ImmutableStartLocal.this;
                super();
            }
        }
 : null;
    }

    public TypeReference getTypeReference()
    {
        return type != null ? new BaseTypeReference() {

            public String getType()
            {
                return type;
            }

            final ImmutableStartLocal this$0;

            
            {
                this.this$0 = ImmutableStartLocal.this;
                super();
            }
        }
 : null;
    }

    public StringReference getSignatureReference()
    {
        return signature != null ? new BaseStringReference() {

            public String getString()
            {
                return signature;
            }

            final ImmutableStartLocal this$0;

            
            {
                this.this$0 = ImmutableStartLocal.this;
                super();
            }
        }
 : null;
    }

    public String getName()
    {
        return name;
    }

    public String getType()
    {
        return type;
    }

    public String getSignature()
    {
        return signature;
    }

    public int getDebugItemType()
    {
        return 3;
    }

    protected final int register;
    protected final String name;
    protected final String type;
    protected final String signature;
}
