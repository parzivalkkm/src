// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DOMStreamReader.java

package org.jvnet.staxex.util;

import java.util.*;
import javax.xml.namespace.NamespaceContext;
import javax.xml.namespace.QName;
import javax.xml.stream.*;
import org.w3c.dom.*;

// Referenced classes of package org.jvnet.staxex.util:
//            FinalArrayList, DummyLocation

public class DOMStreamReader
    implements XMLStreamReader, NamespaceContext
{
    protected static final class Scope
    {

        void reset()
        {
            currentNamespaces.clear();
            additionalNamespaces.clear();
        }

        int getNamespaceCount()
        {
            return currentNamespaces.size() + additionalNamespaces.size() / 2;
        }

        String getNamespacePrefix(int index)
        {
            int sz = currentNamespaces.size();
            if(index < sz)
            {
                Attr attr = (Attr)currentNamespaces.get(index);
                String result = attr.getLocalName();
                if(result == null)
                    result = QName.valueOf(attr.getNodeName()).getLocalPart();
                return result.equals("xmlns") ? null : result;
            } else
            {
                return (String)additionalNamespaces.get((index - sz) * 2);
            }
        }

        String getNamespaceURI(int index)
        {
            int sz = currentNamespaces.size();
            if(index < sz)
                return ((Attr)currentNamespaces.get(index)).getValue();
            else
                return (String)additionalNamespaces.get((index - sz) * 2 + 1);
        }

        String getPrefix(String nsUri)
        {
            for(Scope sp = this; sp != null; sp = sp.parent)
            {
                for(int i = sp.currentNamespaces.size() - 1; i >= 0; i--)
                {
                    String result = DOMStreamReader.getPrefixForAttr((Attr)sp.currentNamespaces.get(i), nsUri);
                    if(result != null)
                        return result;
                }

                for(int i = sp.additionalNamespaces.size() - 2; i >= 0; i -= 2)
                    if(((String)sp.additionalNamespaces.get(i + 1)).equals(nsUri))
                        return (String)sp.additionalNamespaces.get(i);

            }

            return null;
        }

        String getNamespaceURI(String prefix)
        {
            String nsDeclName = prefix.length() != 0 ? (new StringBuilder()).append("xmlns:").append(prefix).toString() : "xmlns";
            for(Scope sp = this; sp != null; sp = sp.parent)
            {
                for(int i = sp.currentNamespaces.size() - 1; i >= 0; i--)
                {
                    Attr a = (Attr)sp.currentNamespaces.get(i);
                    if(a.getNodeName().equals(nsDeclName))
                        return a.getValue();
                }

                for(int i = sp.additionalNamespaces.size() - 2; i >= 0; i -= 2)
                    if(((String)sp.additionalNamespaces.get(i)).equals(prefix))
                        return (String)sp.additionalNamespaces.get(i + 1);

            }

            return null;
        }

        final Scope parent;
        final FinalArrayList currentNamespaces = new FinalArrayList();
        final FinalArrayList additionalNamespaces = new FinalArrayList();

        Scope(Scope parent)
        {
            this.parent = parent;
        }
    }


    public DOMStreamReader()
    {
        _currentAttributes = new FinalArrayList();
        scopes = new Scope[8];
        depth = 0;
    }

    public DOMStreamReader(Node node)
    {
        _currentAttributes = new FinalArrayList();
        scopes = new Scope[8];
        depth = 0;
        setCurrentNode(node);
    }

    public void setCurrentNode(Node node)
    {
        scopes[0] = new Scope(null);
        depth = 0;
        _start = _current = node;
        _state = 7;
    }

    public void close()
        throws XMLStreamException
    {
    }

    protected void splitAttributes()
    {
        _currentAttributes.clear();
        Scope scope = allocateScope();
        _namedNodeMap = _current.getAttributes();
        if(_namedNodeMap != null)
        {
            int n = _namedNodeMap.getLength();
            for(int i = 0; i < n; i++)
            {
                Attr attr = (Attr)_namedNodeMap.item(i);
                String attrName = attr.getNodeName();
                if(attrName.startsWith("xmlns:") || attrName.equals("xmlns"))
                    scope.currentNamespaces.add(attr);
                else
                    _currentAttributes.add(attr);
            }

        }
        ensureNs(_current);
        for(int i = _currentAttributes.size() - 1; i >= 0; i--)
        {
            Attr a = (Attr)_currentAttributes.get(i);
            if(fixNull(a.getNamespaceURI()).length() > 0)
                ensureNs(a);
        }

    }

    private void ensureNs(Node n)
    {
        String prefix = fixNull(n.getPrefix());
        String uri = fixNull(n.getNamespaceURI());
        Scope scope = scopes[depth];
        String currentUri = scope.getNamespaceURI(prefix);
        if(prefix.length() == 0)
        {
            currentUri = fixNull(currentUri);
            if(currentUri.equals(uri))
                return;
        } else
        if(currentUri != null && currentUri.equals(uri))
            return;
        if(prefix.equals("xml") || prefix.equals("xmlns"))
        {
            return;
        } else
        {
            scope.additionalNamespaces.add(prefix);
            scope.additionalNamespaces.add(uri);
            return;
        }
    }

    private Scope allocateScope()
    {
        if(scopes.length == ++depth)
        {
            Scope newBuf[] = new Scope[scopes.length * 2];
            System.arraycopy(scopes, 0, newBuf, 0, scopes.length);
            scopes = newBuf;
        }
        Scope scope = scopes[depth];
        if(scope == null)
            scope = scopes[depth] = new Scope(scopes[depth - 1]);
        else
            scope.reset();
        return scope;
    }

    public int getAttributeCount()
    {
        if(_state == 1)
            return _currentAttributes.size();
        else
            throw new IllegalStateException("DOMStreamReader: getAttributeCount() called in illegal state");
    }

    public String getAttributeLocalName(int index)
    {
        if(_state == 1)
        {
            String localName = ((Attr)_currentAttributes.get(index)).getLocalName();
            return localName == null ? QName.valueOf(((Attr)_currentAttributes.get(index)).getNodeName()).getLocalPart() : localName;
        } else
        {
            throw new IllegalStateException("DOMStreamReader: getAttributeLocalName() called in illegal state");
        }
    }

    public QName getAttributeName(int index)
    {
        if(_state == 1)
        {
            Node attr = (Node)_currentAttributes.get(index);
            String localName = attr.getLocalName();
            if(localName != null)
            {
                String prefix = attr.getPrefix();
                String uri = attr.getNamespaceURI();
                return new QName(fixNull(uri), localName, fixNull(prefix));
            } else
            {
                return QName.valueOf(attr.getNodeName());
            }
        } else
        {
            throw new IllegalStateException("DOMStreamReader: getAttributeName() called in illegal state");
        }
    }

    public String getAttributeNamespace(int index)
    {
        if(_state == 1)
        {
            String uri = ((Attr)_currentAttributes.get(index)).getNamespaceURI();
            return fixNull(uri);
        } else
        {
            throw new IllegalStateException("DOMStreamReader: getAttributeNamespace() called in illegal state");
        }
    }

    public String getAttributePrefix(int index)
    {
        if(_state == 1)
        {
            String prefix = ((Attr)_currentAttributes.get(index)).getPrefix();
            return fixNull(prefix);
        } else
        {
            throw new IllegalStateException("DOMStreamReader: getAttributePrefix() called in illegal state");
        }
    }

    public String getAttributeType(int index)
    {
        if(_state == 1)
            return "CDATA";
        else
            throw new IllegalStateException("DOMStreamReader: getAttributeType() called in illegal state");
    }

    public String getAttributeValue(int index)
    {
        if(_state == 1)
            return ((Attr)_currentAttributes.get(index)).getNodeValue();
        else
            throw new IllegalStateException("DOMStreamReader: getAttributeValue() called in illegal state");
    }

    public String getAttributeValue(String namespaceURI, String localName)
    {
        if(_state == 1)
        {
            if(_namedNodeMap != null)
            {
                Node attr = _namedNodeMap.getNamedItemNS(namespaceURI, localName);
                return attr == null ? null : attr.getNodeValue();
            } else
            {
                return null;
            }
        } else
        {
            throw new IllegalStateException("DOMStreamReader: getAttributeValue() called in illegal state");
        }
    }

    public String getCharacterEncodingScheme()
    {
        return null;
    }

    public String getElementText()
        throws XMLStreamException
    {
        throw new RuntimeException("DOMStreamReader: getElementText() not implemented");
    }

    public String getEncoding()
    {
        return null;
    }

    public int getEventType()
    {
        return _state;
    }

    public String getLocalName()
    {
        if(_state == 1 || _state == 2)
        {
            String localName = _current.getLocalName();
            return localName == null ? QName.valueOf(_current.getNodeName()).getLocalPart() : localName;
        }
        if(_state == 9)
            return _current.getNodeName();
        else
            throw new IllegalStateException("DOMStreamReader: getAttributeValue() called in illegal state");
    }

    public Location getLocation()
    {
        return DummyLocation.INSTANCE;
    }

    public QName getName()
    {
        if(_state == 1 || _state == 2)
        {
            String localName = _current.getLocalName();
            if(localName != null)
            {
                String prefix = _current.getPrefix();
                String uri = _current.getNamespaceURI();
                return new QName(fixNull(uri), localName, fixNull(prefix));
            } else
            {
                return QName.valueOf(_current.getNodeName());
            }
        } else
        {
            throw new IllegalStateException("DOMStreamReader: getName() called in illegal state");
        }
    }

    public NamespaceContext getNamespaceContext()
    {
        return this;
    }

    private Scope getCheckedScope()
    {
        if(_state == 1 || _state == 2)
            return scopes[depth];
        else
            throw new IllegalStateException("DOMStreamReader: neither on START_ELEMENT nor END_ELEMENT");
    }

    public int getNamespaceCount()
    {
        return getCheckedScope().getNamespaceCount();
    }

    public String getNamespacePrefix(int index)
    {
        return getCheckedScope().getNamespacePrefix(index);
    }

    public String getNamespaceURI(int index)
    {
        return getCheckedScope().getNamespaceURI(index);
    }

    public String getNamespaceURI()
    {
        if(_state == 1 || _state == 2)
        {
            String uri = _current.getNamespaceURI();
            return fixNull(uri);
        } else
        {
            return null;
        }
    }

    public String getNamespaceURI(String prefix)
    {
        if(prefix == null)
            throw new IllegalArgumentException("DOMStreamReader: getNamespaceURI(String) call with a null prefix");
        if(prefix.equals("xml"))
            return "http://www.w3.org/XML/1998/namespace";
        if(prefix.equals("xmlns"))
            return "http://www.w3.org/2000/xmlns/";
        String nsUri = scopes[depth].getNamespaceURI(prefix);
        if(nsUri != null)
            return nsUri;
        Node node = findRootElement();
        String nsDeclName = prefix.length() != 0 ? (new StringBuilder()).append("xmlns:").append(prefix).toString() : "xmlns";
        for(; node.getNodeType() != 9; node = node.getParentNode())
        {
            NamedNodeMap namedNodeMap = node.getAttributes();
            Attr attr = (Attr)namedNodeMap.getNamedItem(nsDeclName);
            if(attr != null)
                return attr.getValue();
        }

        return null;
    }

    public String getPrefix(String nsUri)
    {
        if(nsUri == null)
            throw new IllegalArgumentException("DOMStreamReader: getPrefix(String) call with a null namespace URI");
        if(nsUri.equals("http://www.w3.org/XML/1998/namespace"))
            return "xml";
        if(nsUri.equals("http://www.w3.org/2000/xmlns/"))
            return "xmlns";
        String prefix = scopes[depth].getPrefix(nsUri);
        if(prefix != null)
            return prefix;
        for(Node node = findRootElement(); node.getNodeType() != 9; node = node.getParentNode())
        {
            NamedNodeMap namedNodeMap = node.getAttributes();
            for(int i = namedNodeMap.getLength() - 1; i >= 0; i--)
            {
                Attr attr = (Attr)namedNodeMap.item(i);
                prefix = getPrefixForAttr(attr, nsUri);
                if(prefix != null)
                    return prefix;
            }

        }

        return null;
    }

    private Node findRootElement()
    {
        int type;
        Node node;
        for(node = _start; (type = node.getNodeType()) != 9 && type != 1; node = node.getParentNode());
        return node;
    }

    private static String getPrefixForAttr(Attr attr, String nsUri)
    {
        String attrName = attr.getNodeName();
        if(!attrName.startsWith("xmlns:") && !attrName.equals("xmlns"))
            return null;
        if(attr.getValue().equals(nsUri))
        {
            if(attrName.equals("xmlns"))
            {
                return "";
            } else
            {
                String localName = attr.getLocalName();
                return localName == null ? QName.valueOf(attrName).getLocalPart() : localName;
            }
        } else
        {
            return null;
        }
    }

    public Iterator getPrefixes(String nsUri)
    {
        String prefix = getPrefix(nsUri);
        if(prefix == null)
            return Collections.emptyList().iterator();
        else
            return Collections.singletonList(prefix).iterator();
    }

    public String getPIData()
    {
        if(_state == 3)
            return ((ProcessingInstruction)_current).getData();
        else
            return null;
    }

    public String getPITarget()
    {
        if(_state == 3)
            return ((ProcessingInstruction)_current).getTarget();
        else
            return null;
    }

    public String getPrefix()
    {
        if(_state == 1 || _state == 2)
        {
            String prefix = _current.getPrefix();
            return fixNull(prefix);
        } else
        {
            return null;
        }
    }

    public Object getProperty(String str)
        throws IllegalArgumentException
    {
        return null;
    }

    public String getText()
    {
        if(_state == 4)
            return wholeText;
        if(_state == 12 || _state == 5 || _state == 9)
            return _current.getNodeValue();
        else
            throw new IllegalStateException("DOMStreamReader: getTextLength() called in illegal state");
    }

    public char[] getTextCharacters()
    {
        return getText().toCharArray();
    }

    public int getTextCharacters(int sourceStart, char target[], int targetStart, int targetLength)
        throws XMLStreamException
    {
        String text = getText();
        int copiedSize = Math.min(targetLength, text.length() - sourceStart);
        text.getChars(sourceStart, sourceStart + copiedSize, target, targetStart);
        return copiedSize;
    }

    public int getTextLength()
    {
        return getText().length();
    }

    public int getTextStart()
    {
        if(_state == 4 || _state == 12 || _state == 5 || _state == 9)
            return 0;
        else
            throw new IllegalStateException("DOMStreamReader: getTextStart() called in illegal state");
    }

    public String getVersion()
    {
        return null;
    }

    public boolean hasName()
    {
        return _state == 1 || _state == 2;
    }

    public boolean hasNext()
        throws XMLStreamException
    {
        return _state != 8;
    }

    public boolean hasText()
    {
        if(_state == 4 || _state == 12 || _state == 5 || _state == 9)
            return getText().trim().length() > 0;
        else
            return false;
    }

    public boolean isAttributeSpecified(int param)
    {
        return false;
    }

    public boolean isCharacters()
    {
        return _state == 4;
    }

    public boolean isEndElement()
    {
        return _state == 2;
    }

    public boolean isStandalone()
    {
        return true;
    }

    public boolean isStartElement()
    {
        return _state == 1;
    }

    public boolean isWhiteSpace()
    {
        if(_state == 4 || _state == 12)
            return getText().trim().length() == 0;
        else
            return false;
    }

    private static int mapNodeTypeToState(int nodetype)
    {
        switch(nodetype)
        {
        case 4: // '\004'
            return 12;

        case 8: // '\b'
            return 5;

        case 1: // '\001'
            return 1;

        case 6: // '\006'
            return 15;

        case 5: // '\005'
            return 9;

        case 12: // '\f'
            return 14;

        case 7: // '\007'
            return 3;

        case 3: // '\003'
            return 4;

        case 2: // '\002'
        case 9: // '\t'
        case 10: // '\n'
        case 11: // '\013'
        default:
            throw new RuntimeException("DOMStreamReader: Unexpected node type");
        }
    }

    public int next()
        throws XMLStreamException
    {
_L4:
        int r = _next();
        r;
        JVM INSTR lookupswitch 2: default 98
    //                   1: 92
    //                   4: 32;
           goto _L1 _L2 _L3
_L3:
        Node prev = _current.getPreviousSibling();
        if(prev == null || prev.getNodeType() != 3) goto _L5; else goto _L4
_L5:
        Text t = (Text)_current;
        wholeText = t.getWholeText();
        if(wholeText.length() != 0) goto _L6; else goto _L4
_L6:
        return 4;
_L2:
        splitAttributes();
        return 1;
_L1:
        return r;
    }

    protected int _next()
        throws XMLStreamException
    {
        switch(_state)
        {
        case 8: // '\b'
        {
            throw new IllegalStateException("DOMStreamReader: Calling next() at END_DOCUMENT");
        }

        case 7: // '\007'
        {
            if(_current.getNodeType() == 1)
                return _state = 1;
            Node child = _current.getFirstChild();
            if(child == null)
            {
                return _state = 8;
            } else
            {
                _current = child;
                return _state = mapNodeTypeToState(_current.getNodeType());
            }
        }

        case 1: // '\001'
        {
            Node child = _current.getFirstChild();
            if(child == null)
            {
                return _state = 2;
            } else
            {
                _current = child;
                return _state = mapNodeTypeToState(_current.getNodeType());
            }
        }

        case 2: // '\002'
        case 3: // '\003'
        case 4: // '\004'
        case 5: // '\005'
        case 9: // '\t'
        case 12: // '\f'
        {
            if(_state == 2)
                depth--;
            if(_current == _start)
                return _state = 8;
            Node sibling = _current.getNextSibling();
            if(sibling == null)
            {
                _current = _current.getParentNode();
                _state = _current != null && _current.getNodeType() != 9 ? 2 : 8;
                return _state;
            } else
            {
                _current = sibling;
                return _state = mapNodeTypeToState(_current.getNodeType());
            }
        }

        case 6: // '\006'
        case 10: // '\n'
        case 11: // '\013'
        case 13: // '\r'
        default:
        {
            throw new RuntimeException("DOMStreamReader: Unexpected internal state");
        }
        }
    }

    public int nextTag()
        throws XMLStreamException
    {
        int eventType;
        for(eventType = next(); eventType == 4 && isWhiteSpace() || eventType == 12 && isWhiteSpace() || eventType == 6 || eventType == 3 || eventType == 5; eventType = next());
        if(eventType != 1 && eventType != 2)
            throw new XMLStreamException("DOMStreamReader: Expected start or end tag");
        else
            return eventType;
    }

    public void require(int type, String namespaceURI, String localName)
        throws XMLStreamException
    {
        if(type != _state)
            throw new XMLStreamException("DOMStreamReader: Required event type not found");
        if(namespaceURI != null && !namespaceURI.equals(getNamespaceURI()))
            throw new XMLStreamException("DOMStreamReader: Required namespaceURI not found");
        if(localName != null && !localName.equals(getLocalName()))
            throw new XMLStreamException("DOMStreamReader: Required localName not found");
        else
            return;
    }

    public boolean standaloneSet()
    {
        return true;
    }

    private static String fixNull(String s)
    {
        if(s == null)
            return "";
        else
            return s;
    }

    protected Node _current;
    private Node _start;
    private NamedNodeMap _namedNodeMap;
    protected String wholeText;
    private final FinalArrayList _currentAttributes;
    protected Scope scopes[];
    protected int depth;
    protected int _state;

}
