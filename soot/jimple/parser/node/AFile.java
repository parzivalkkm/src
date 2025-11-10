// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AFile.java

package soot.jimple.parser.node;

import java.util.*;
import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PFile, PFileType, PClassName, PExtendsClause, 
//            PImplementsClause, PFileBody, PModifier, Node, 
//            Switch

public final class AFile extends PFile
{

    public AFile()
    {
        _modifier_ = new LinkedList();
    }

    public AFile(List _modifier_, PFileType _fileType_, PClassName _className_, PExtendsClause _extendsClause_, PImplementsClause _implementsClause_, PFileBody _fileBody_)
    {
        this._modifier_ = new LinkedList();
        setModifier(_modifier_);
        setFileType(_fileType_);
        setClassName(_className_);
        setExtendsClause(_extendsClause_);
        setImplementsClause(_implementsClause_);
        setFileBody(_fileBody_);
    }

    public Object clone()
    {
        return new AFile(cloneList(_modifier_), (PFileType)cloneNode(_fileType_), (PClassName)cloneNode(_className_), (PExtendsClause)cloneNode(_extendsClause_), (PImplementsClause)cloneNode(_implementsClause_), (PFileBody)cloneNode(_fileBody_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAFile(this);
    }

    public LinkedList getModifier()
    {
        return _modifier_;
    }

    public void setModifier(List list)
    {
        PModifier e;
        for(Iterator iterator = _modifier_.iterator(); iterator.hasNext(); e.parent(null))
            e = (PModifier)iterator.next();

        _modifier_.clear();
        PModifier e;
        for(Iterator iterator1 = list.iterator(); iterator1.hasNext(); _modifier_.add(e))
        {
            Object obj_e = iterator1.next();
            e = (PModifier)obj_e;
            if(e.parent() != null)
                e.parent().removeChild(e);
            e.parent(this);
        }

    }

    public PFileType getFileType()
    {
        return _fileType_;
    }

    public void setFileType(PFileType node)
    {
        if(_fileType_ != null)
            _fileType_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _fileType_ = node;
    }

    public PClassName getClassName()
    {
        return _className_;
    }

    public void setClassName(PClassName node)
    {
        if(_className_ != null)
            _className_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _className_ = node;
    }

    public PExtendsClause getExtendsClause()
    {
        return _extendsClause_;
    }

    public void setExtendsClause(PExtendsClause node)
    {
        if(_extendsClause_ != null)
            _extendsClause_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _extendsClause_ = node;
    }

    public PImplementsClause getImplementsClause()
    {
        return _implementsClause_;
    }

    public void setImplementsClause(PImplementsClause node)
    {
        if(_implementsClause_ != null)
            _implementsClause_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _implementsClause_ = node;
    }

    public PFileBody getFileBody()
    {
        return _fileBody_;
    }

    public void setFileBody(PFileBody node)
    {
        if(_fileBody_ != null)
            _fileBody_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _fileBody_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((List) (_modifier_)))).append(toString(((Node) (_fileType_)))).append(toString(((Node) (_className_)))).append(toString(((Node) (_extendsClause_)))).append(toString(((Node) (_implementsClause_)))).append(toString(((Node) (_fileBody_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_modifier_.remove(child))
            return;
        if(_fileType_ == child)
        {
            _fileType_ = null;
            return;
        }
        if(_className_ == child)
        {
            _className_ = null;
            return;
        }
        if(_extendsClause_ == child)
        {
            _extendsClause_ = null;
            return;
        }
        if(_implementsClause_ == child)
        {
            _implementsClause_ = null;
            return;
        }
        if(_fileBody_ == child)
        {
            _fileBody_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        for(ListIterator i = _modifier_.listIterator(); i.hasNext();)
            if(i.next() == oldChild)
                if(newChild != null)
                {
                    i.set((PModifier)newChild);
                    newChild.parent(this);
                    oldChild.parent(null);
                    return;
                } else
                {
                    i.remove();
                    oldChild.parent(null);
                    return;
                }

        if(_fileType_ == oldChild)
        {
            setFileType((PFileType)newChild);
            return;
        }
        if(_className_ == oldChild)
        {
            setClassName((PClassName)newChild);
            return;
        }
        if(_extendsClause_ == oldChild)
        {
            setExtendsClause((PExtendsClause)newChild);
            return;
        }
        if(_implementsClause_ == oldChild)
        {
            setImplementsClause((PImplementsClause)newChild);
            return;
        }
        if(_fileBody_ == oldChild)
        {
            setFileBody((PFileBody)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private final LinkedList _modifier_;
    private PFileType _fileType_;
    private PClassName _className_;
    private PExtendsClause _extendsClause_;
    private PImplementsClause _implementsClause_;
    private PFileBody _fileBody_;
}
