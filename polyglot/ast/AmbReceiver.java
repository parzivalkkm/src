// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AmbReceiver.java

package polyglot.ast;


// Referenced classes of package polyglot.ast:
//            Ambiguous, Receiver, Prefix

public interface AmbReceiver
    extends Ambiguous, Receiver
{

    public abstract Prefix prefix();

    public abstract String name();
}
