// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IInteractionListener.java

package soot.toolkits.graph.interaction;


// Referenced classes of package soot.toolkits.graph.interaction:
//            InteractionEvent

public interface IInteractionListener
{

    public abstract void setEvent(InteractionEvent interactionevent);

    public abstract void handleEvent();
}
