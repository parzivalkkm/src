// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.html;

import org.w3c.dom.*;

// Referenced classes of package org.w3c.dom.html:
//            HTMLElement, HTMLCollection

public interface HTMLDocument
    extends Document
{

    public abstract String getTitle();

    public abstract void setTitle(String s);

    public abstract String getReferrer();

    public abstract String getDomain();

    public abstract String getURL();

    public abstract HTMLElement getBody();

    public abstract void setBody(HTMLElement htmlelement);

    public abstract HTMLCollection getImages();

    public abstract HTMLCollection getApplets();

    public abstract HTMLCollection getLinks();

    public abstract HTMLCollection getForms();

    public abstract HTMLCollection getAnchors();

    public abstract String getCookie();

    public abstract void setCookie(String s);

    public abstract void open();

    public abstract void close();

    public abstract void write(String s);

    public abstract void writeln(String s);

    public abstract Element getElementById(String s);

    public abstract NodeList getElementsByName(String s);
}
