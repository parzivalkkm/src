// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.stylesheets;

import org.w3c.dom.Node;

// Referenced classes of package org.w3c.dom.stylesheets:
//            MediaList

public interface StyleSheet
{

    public abstract String getType();

    public abstract boolean getDisabled();

    public abstract void setDisabled(boolean flag);

    public abstract Node getOwnerNode();

    public abstract StyleSheet getParentStyleSheet();

    public abstract String getHref();

    public abstract String getTitle();

    public abstract MediaList getMedia();
}
