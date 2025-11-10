// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ValidationEventHandler.java

package javax.xml.bind;


// Referenced classes of package javax.xml.bind:
//            ValidationEvent

public interface ValidationEventHandler
{

    public abstract boolean handleEvent(ValidationEvent validationevent);
}
