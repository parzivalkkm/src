// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AttributesHolder.java

package com.sun.xml.fastinfoset.sax;

import com.sun.xml.fastinfoset.*;
import com.sun.xml.fastinfoset.algorithm.BuiltInEncodingAlgorithmFactory;
import java.io.IOException;
import java.util.Map;
import org.jvnet.fastinfoset.*;
import org.jvnet.fastinfoset.sax.EncodingAlgorithmAttributes;

public class AttributesHolder
    implements EncodingAlgorithmAttributes
{

    public AttributesHolder()
    {
        _names = new QualifiedName[8];
        _values = new String[8];
        _algorithmURIs = new String[8];
        _algorithmIds = new int[8];
        _algorithmData = new Object[8];
    }

    public AttributesHolder(Map registeredEncodingAlgorithms)
    {
        this();
        _registeredEncodingAlgorithms = registeredEncodingAlgorithms;
    }

    public final int getLength()
    {
        return _attributeCount;
    }

    public final String getLocalName(int index)
    {
        return _names[index].localName;
    }

    public final String getQName(int index)
    {
        return _names[index].getQNameString();
    }

    public final String getType(int index)
    {
        return "CDATA";
    }

    public final String getURI(int index)
    {
        return _names[index].namespaceName;
    }

    public final String getValue(int index)
    {
        String value = _values[index];
        if(value != null)
            return value;
        if(_algorithmData[index] == null || _algorithmIds[index] >= 32 && _registeredEncodingAlgorithms == null)
            return null;
        try
        {
            return _values[index] = convertEncodingAlgorithmDataToString(_algorithmIds[index], _algorithmURIs[index], _algorithmData[index]).toString();
        }
        catch(IOException e)
        {
            return null;
        }
        catch(FastInfosetException e)
        {
            return null;
        }
    }

    public final int getIndex(String qName)
    {
        int i = qName.indexOf(':');
        String prefix = "";
        String localName = qName;
        if(i >= 0)
        {
            prefix = qName.substring(0, i);
            localName = qName.substring(i + 1);
        }
        for(i = 0; i < _attributeCount; i++)
        {
            QualifiedName name = _names[i];
            if(localName.equals(name.localName) && prefix.equals(name.prefix))
                return i;
        }

        return -1;
    }

    public final String getType(String qName)
    {
        int index = getIndex(qName);
        if(index >= 0)
            return "CDATA";
        else
            return null;
    }

    public final String getValue(String qName)
    {
        int index = getIndex(qName);
        if(index >= 0)
            return _values[index];
        else
            return null;
    }

    public final int getIndex(String uri, String localName)
    {
        for(int i = 0; i < _attributeCount; i++)
        {
            QualifiedName name = _names[i];
            if(localName.equals(name.localName) && uri.equals(name.namespaceName))
                return i;
        }

        return -1;
    }

    public final String getType(String uri, String localName)
    {
        int index = getIndex(uri, localName);
        if(index >= 0)
            return "CDATA";
        else
            return null;
    }

    public final String getValue(String uri, String localName)
    {
        int index = getIndex(uri, localName);
        if(index >= 0)
            return _values[index];
        else
            return null;
    }

    public final void clear()
    {
        for(int i = 0; i < _attributeCount; i++)
        {
            _values[i] = null;
            _algorithmData[i] = null;
        }

        _attributeCount = 0;
    }

    public final String getAlgorithmURI(int index)
    {
        return _algorithmURIs[index];
    }

    public final int getAlgorithmIndex(int index)
    {
        return _algorithmIds[index];
    }

    public final Object getAlgorithmData(int index)
    {
        return _algorithmData[index];
    }

    public String getAlpababet(int index)
    {
        return null;
    }

    public boolean getToIndex(int index)
    {
        return false;
    }

    public final void addAttribute(QualifiedName name, String value)
    {
        if(_attributeCount == _names.length)
            resize();
        _names[_attributeCount] = name;
        _values[_attributeCount++] = value;
    }

    public final void addAttributeWithAlgorithmData(QualifiedName name, String URI, int id, Object data)
    {
        if(_attributeCount == _names.length)
            resize();
        _names[_attributeCount] = name;
        _values[_attributeCount] = null;
        _algorithmURIs[_attributeCount] = URI;
        _algorithmIds[_attributeCount] = id;
        _algorithmData[_attributeCount++] = data;
    }

    public final QualifiedName getQualifiedName(int index)
    {
        return _names[index];
    }

    public final String getPrefix(int index)
    {
        return _names[index].prefix;
    }

    private final void resize()
    {
        int newLength = (_attributeCount * 3) / 2 + 1;
        QualifiedName names[] = new QualifiedName[newLength];
        String values[] = new String[newLength];
        String algorithmURIs[] = new String[newLength];
        int algorithmIds[] = new int[newLength];
        Object algorithmData[] = new Object[newLength];
        System.arraycopy(_names, 0, names, 0, _attributeCount);
        System.arraycopy(_values, 0, values, 0, _attributeCount);
        System.arraycopy(_algorithmURIs, 0, algorithmURIs, 0, _attributeCount);
        System.arraycopy(_algorithmIds, 0, algorithmIds, 0, _attributeCount);
        System.arraycopy(((Object) (_algorithmData)), 0, ((Object) (algorithmData)), 0, _attributeCount);
        _names = names;
        _values = values;
        _algorithmURIs = algorithmURIs;
        _algorithmIds = algorithmIds;
        _algorithmData = algorithmData;
    }

    private final StringBuffer convertEncodingAlgorithmDataToString(int identifier, String URI, Object data)
        throws FastInfosetException, IOException
    {
        EncodingAlgorithm ea = null;
        if(identifier < 9)
        {
            ea = BuiltInEncodingAlgorithmFactory.getAlgorithm(identifier);
        } else
        {
            if(identifier == 9)
                throw new EncodingAlgorithmException(CommonResourceBundle.getInstance().getString("message.CDATAAlgorithmNotSupported"));
            if(identifier >= 32)
            {
                if(URI == null)
                    throw new EncodingAlgorithmException((new StringBuilder()).append(CommonResourceBundle.getInstance().getString("message.URINotPresent")).append(identifier).toString());
                ea = (EncodingAlgorithm)_registeredEncodingAlgorithms.get(URI);
                if(ea == null)
                    throw new EncodingAlgorithmException((new StringBuilder()).append(CommonResourceBundle.getInstance().getString("message.algorithmNotRegistered")).append(URI).toString());
            } else
            {
                throw new EncodingAlgorithmException(CommonResourceBundle.getInstance().getString("message.identifiers10to31Reserved"));
            }
        }
        StringBuffer sb = new StringBuffer();
        ea.convertToCharacters(data, sb);
        return sb;
    }

    private static final int DEFAULT_CAPACITY = 8;
    private Map _registeredEncodingAlgorithms;
    private int _attributeCount;
    private QualifiedName _names[];
    private String _values[];
    private String _algorithmURIs[];
    private int _algorithmIds[];
    private Object _algorithmData[];
}
