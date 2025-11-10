// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.html.simpleparser;

import com.lowagie.text.DocListener;
import com.lowagie.text.Image;
import java.util.HashMap;

// Referenced classes of package com.lowagie.text.html.simpleparser:
//            ChainedProperties

public interface Img
{

    public abstract boolean process(Image image, HashMap hashmap, ChainedProperties chainedproperties, DocListener doclistener);
}
