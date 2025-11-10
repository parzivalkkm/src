// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   language.scala

package scala;


// Referenced classes of package scala:
//            language, languageFeature

public final class language$
{

    private languageFeature.dynamics dynamics$lzycompute()
    {
        language$ language$1 = this;
        JVM INSTR monitorenter ;
        if((byte)(bitmap$0 & 1) == 0)
        {
            dynamics = languageFeature.dynamics..MODULE$;
            bitmap$0 = (byte)(bitmap$0 | 1);
        }
        this;
        JVM INSTR monitorexit ;
        return dynamics;
        language$1;
        JVM INSTR monitorexit ;
        throw ;
    }

    private languageFeature.postfixOps postfixOps$lzycompute()
    {
        language$ language$1 = this;
        JVM INSTR monitorenter ;
        if((byte)(bitmap$0 & 2) == 0)
        {
            postfixOps = languageFeature.postfixOps..MODULE$;
            bitmap$0 = (byte)(bitmap$0 | 2);
        }
        this;
        JVM INSTR monitorexit ;
        return postfixOps;
        language$1;
        JVM INSTR monitorexit ;
        throw ;
    }

    private languageFeature.reflectiveCalls reflectiveCalls$lzycompute()
    {
        language$ language$1 = this;
        JVM INSTR monitorenter ;
        if((byte)(bitmap$0 & 4) == 0)
        {
            reflectiveCalls = languageFeature.reflectiveCalls..MODULE$;
            bitmap$0 = (byte)(bitmap$0 | 4);
        }
        this;
        JVM INSTR monitorexit ;
        return reflectiveCalls;
        language$1;
        JVM INSTR monitorexit ;
        throw ;
    }

    private languageFeature.implicitConversions implicitConversions$lzycompute()
    {
        language$ language$1 = this;
        JVM INSTR monitorenter ;
        if((byte)(bitmap$0 & 8) == 0)
        {
            implicitConversions = languageFeature.implicitConversions..MODULE$;
            bitmap$0 = (byte)(bitmap$0 | 8);
        }
        this;
        JVM INSTR monitorexit ;
        return implicitConversions;
        language$1;
        JVM INSTR monitorexit ;
        throw ;
    }

    private languageFeature.higherKinds higherKinds$lzycompute()
    {
        language$ language$1 = this;
        JVM INSTR monitorenter ;
        if((byte)(bitmap$0 & 0x10) == 0)
        {
            higherKinds = languageFeature.higherKinds..MODULE$;
            bitmap$0 = (byte)(bitmap$0 | 0x10);
        }
        this;
        JVM INSTR monitorexit ;
        return higherKinds;
        language$1;
        JVM INSTR monitorexit ;
        throw ;
    }

    private languageFeature.existentials existentials$lzycompute()
    {
        language$ language$1 = this;
        JVM INSTR monitorenter ;
        if((byte)(bitmap$0 & 0x20) == 0)
        {
            existentials = languageFeature.existentials..MODULE$;
            bitmap$0 = (byte)(bitmap$0 | 0x20);
        }
        this;
        JVM INSTR monitorexit ;
        return existentials;
        language$1;
        JVM INSTR monitorexit ;
        throw ;
    }

    public languageFeature.dynamics dynamics()
    {
        return (byte)(bitmap$0 & 1) != 0 ? dynamics : dynamics$lzycompute();
    }

    public languageFeature.postfixOps postfixOps()
    {
        return (byte)(bitmap$0 & 2) != 0 ? postfixOps : postfixOps$lzycompute();
    }

    public languageFeature.reflectiveCalls reflectiveCalls()
    {
        return (byte)(bitmap$0 & 4) != 0 ? reflectiveCalls : reflectiveCalls$lzycompute();
    }

    public languageFeature.implicitConversions implicitConversions()
    {
        return (byte)(bitmap$0 & 8) != 0 ? implicitConversions : implicitConversions$lzycompute();
    }

    public languageFeature.higherKinds higherKinds()
    {
        return (byte)(bitmap$0 & 0x10) != 0 ? higherKinds : higherKinds$lzycompute();
    }

    public languageFeature.existentials existentials()
    {
        return (byte)(bitmap$0 & 0x20) != 0 ? existentials : existentials$lzycompute();
    }

    private language$()
    {
    }

    public static final language$ MODULE$ = this;
    private languageFeature.dynamics dynamics;
    private languageFeature.postfixOps postfixOps;
    private languageFeature.reflectiveCalls reflectiveCalls;
    private languageFeature.implicitConversions implicitConversions;
    private languageFeature.higherKinds higherKinds;
    private languageFeature.existentials existentials;
    private volatile byte bitmap$0;

    static 
    {
        new language$();
    }
}
