// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexFileRewriter.java

package org.jf.dexlib2.rewriter;

import java.util.Set;
import org.jf.dexlib2.Opcodes;
import org.jf.dexlib2.iface.DexFile;

// Referenced classes of package org.jf.dexlib2.rewriter:
//            Rewriter, Rewriters, RewriterUtils

public class DexFileRewriter
    implements Rewriter
{
    protected class RewrittenDexFile
        implements DexFile
    {

        public Set getClasses()
        {
            return RewriterUtils.rewriteSet(rewriters.getClassDefRewriter(), dexFile.getClasses());
        }

        public Opcodes getOpcodes()
        {
            return dexFile.getOpcodes();
        }

        protected final DexFile dexFile;
        final DexFileRewriter this$0;

        public RewrittenDexFile(DexFile dexFile)
        {
            this.this$0 = DexFileRewriter.this;
            super();
            this.dexFile = dexFile;
        }
    }


    public DexFileRewriter(Rewriters rewriters)
    {
        this.rewriters = rewriters;
    }

    public DexFile rewrite(DexFile value)
    {
        return new RewrittenDexFile(value);
    }

    public volatile Object rewrite(Object obj)
    {
        return rewrite((DexFile)obj);
    }

    protected final Rewriters rewriters;
}
