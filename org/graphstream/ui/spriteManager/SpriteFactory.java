// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SpriteFactory.java

package org.graphstream.ui.spriteManager;

import org.graphstream.ui.graphicGraph.stylesheet.Values;

// Referenced classes of package org.graphstream.ui.spriteManager:
//            Sprite, SpriteManager

public class SpriteFactory
{

    public SpriteFactory()
    {
    }

    public Sprite newSprite(String identifier, SpriteManager manager, Values position)
    {
        if(position != null)
            return new Sprite(identifier, manager, position);
        else
            return new Sprite(identifier, manager);
    }
}
