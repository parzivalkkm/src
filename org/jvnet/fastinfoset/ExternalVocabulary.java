// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExternalVocabulary.java

package org.jvnet.fastinfoset;


// Referenced classes of package org.jvnet.fastinfoset:
//            Vocabulary

public class ExternalVocabulary
{

    public ExternalVocabulary(String URI, Vocabulary vocabulary)
    {
        if(URI == null || vocabulary == null)
        {
            throw new IllegalArgumentException();
        } else
        {
            this.URI = URI;
            this.vocabulary = vocabulary;
            return;
        }
    }

    public final String URI;
    public final Vocabulary vocabulary;
}
