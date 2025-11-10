// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DebugItemRewriter.java

package org.jf.dexlib2.rewriter;

import org.jf.dexlib2.iface.debug.*;
import org.jf.dexlib2.iface.reference.StringReference;
import org.jf.dexlib2.iface.reference.TypeReference;

// Referenced classes of package org.jf.dexlib2.rewriter:
//            Rewriter, Rewriters, RewriterUtils

public class DebugItemRewriter
    implements Rewriter
{
    protected class RewrittenRestartLocal extends BaseRewrittenLocalInfoDebugItem
        implements RestartLocal
    {

        public int getRegister()
        {
            return ((RestartLocal)debugItem).getRegister();
        }

        final DebugItemRewriter this$0;

        public RewrittenRestartLocal(RestartLocal instruction)
        {
            this.this$0 = DebugItemRewriter.this;
            super(instruction);
        }
    }

    protected class RewrittenEndLocal extends BaseRewrittenLocalInfoDebugItem
        implements EndLocal
    {

        public int getRegister()
        {
            return ((EndLocal)debugItem).getRegister();
        }

        final DebugItemRewriter this$0;

        public RewrittenEndLocal(EndLocal instruction)
        {
            this.this$0 = DebugItemRewriter.this;
            super(instruction);
        }
    }

    protected class RewrittenStartLocal extends BaseRewrittenLocalInfoDebugItem
        implements StartLocal
    {

        public int getRegister()
        {
            return ((StartLocal)debugItem).getRegister();
        }

        public StringReference getNameReference()
        {
            return ((StartLocal)debugItem).getNameReference();
        }

        public TypeReference getTypeReference()
        {
            TypeReference typeReference = ((StartLocal)debugItem).getTypeReference();
            if(typeReference == null)
                return null;
            else
                return RewriterUtils.rewriteTypeReference(rewriters.getTypeRewriter(), typeReference);
        }

        public StringReference getSignatureReference()
        {
            return ((StartLocal)debugItem).getSignatureReference();
        }

        final DebugItemRewriter this$0;

        public RewrittenStartLocal(StartLocal debugItem)
        {
            this.this$0 = DebugItemRewriter.this;
            super(debugItem);
        }
    }

    protected class BaseRewrittenLocalInfoDebugItem
        implements DebugItem, LocalInfo
    {

        public int getDebugItemType()
        {
            return debugItem.getDebugItemType();
        }

        public int getCodeAddress()
        {
            return debugItem.getCodeAddress();
        }

        public String getName()
        {
            return ((LocalInfo)debugItem).getName();
        }

        public String getType()
        {
            return (String)RewriterUtils.rewriteNullable(rewriters.getTypeRewriter(), ((LocalInfo)debugItem).getType());
        }

        public String getSignature()
        {
            return ((LocalInfo)debugItem).getSignature();
        }

        protected DebugItem debugItem;
        final DebugItemRewriter this$0;

        public BaseRewrittenLocalInfoDebugItem(DebugItem debugItem)
        {
            this.this$0 = DebugItemRewriter.this;
            super();
            this.debugItem = debugItem;
        }
    }


    public DebugItemRewriter(Rewriters rewriters)
    {
        this.rewriters = rewriters;
    }

    public DebugItem rewrite(DebugItem value)
    {
        switch(value.getDebugItemType())
        {
        case 3: // '\003'
            return new RewrittenStartLocal((StartLocal)value);

        case 5: // '\005'
            return new RewrittenEndLocal((EndLocal)value);

        case 6: // '\006'
            return new RewrittenRestartLocal((RestartLocal)value);

        case 4: // '\004'
        default:
            return value;
        }
    }

    public volatile Object rewrite(Object obj)
    {
        return rewrite((DebugItem)obj);
    }

    protected final Rewriters rewriters;
}
