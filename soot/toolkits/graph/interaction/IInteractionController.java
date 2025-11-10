// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IInteractionController.java

package soot.toolkits.graph.interaction;


// Referenced classes of package soot.toolkits.graph.interaction:
//            IInteractionListener

public interface IInteractionController
{

    public abstract void addListener(IInteractionListener iinteractionlistener);

    public abstract void removeListener(IInteractionListener iinteractionlistener);
}
