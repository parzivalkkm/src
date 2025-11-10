// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.ranges;

import org.w3c.dom.*;

// Referenced classes of package org.w3c.dom.ranges:
//            RangeException

public interface Range
{

    public abstract Node getStartContainer()
        throws DOMException;

    public abstract int getStartOffset()
        throws DOMException;

    public abstract Node getEndContainer()
        throws DOMException;

    public abstract int getEndOffset()
        throws DOMException;

    public abstract boolean getCollapsed()
        throws DOMException;

    public abstract Node getCommonAncestorContainer()
        throws DOMException;

    public abstract void setStart(Node node, int i)
        throws RangeException, DOMException;

    public abstract void setEnd(Node node, int i)
        throws RangeException, DOMException;

    public abstract void setStartBefore(Node node)
        throws RangeException, DOMException;

    public abstract void setStartAfter(Node node)
        throws RangeException, DOMException;

    public abstract void setEndBefore(Node node)
        throws RangeException, DOMException;

    public abstract void setEndAfter(Node node)
        throws RangeException, DOMException;

    public abstract void collapse(boolean flag)
        throws DOMException;

    public abstract void selectNode(Node node)
        throws RangeException, DOMException;

    public abstract void selectNodeContents(Node node)
        throws RangeException, DOMException;

    public abstract short compareBoundaryPoints(short word0, Range range)
        throws DOMException;

    public abstract void deleteContents()
        throws DOMException;

    public abstract DocumentFragment extractContents()
        throws DOMException;

    public abstract DocumentFragment cloneContents()
        throws DOMException;

    public abstract void insertNode(Node node)
        throws DOMException, RangeException;

    public abstract void surroundContents(Node node)
        throws DOMException, RangeException;

    public abstract Range cloneRange()
        throws DOMException;

    public abstract String toString()
        throws DOMException;

    public abstract void detach()
        throws DOMException;

    public static final short START_TO_START = 0;
    public static final short START_TO_END = 1;
    public static final short END_TO_END = 2;
    public static final short END_TO_START = 3;
}
