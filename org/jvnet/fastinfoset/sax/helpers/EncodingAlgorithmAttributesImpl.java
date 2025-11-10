// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EncodingAlgorithmAttributesImpl.java

package org.jvnet.fastinfoset.sax.helpers;

import com.sun.xml.fastinfoset.CommonResourceBundle;
import com.sun.xml.fastinfoset.EncodingConstants;
import com.sun.xml.fastinfoset.algorithm.BuiltInEncodingAlgorithmFactory;
import java.io.IOException;
import java.util.Map;
import org.jvnet.fastinfoset.*;
import org.jvnet.fastinfoset.sax.EncodingAlgorithmAttributes;
import org.xml.sax.Attributes;

public class EncodingAlgorithmAttributesImpl
    implements EncodingAlgorithmAttributes
{

    public EncodingAlgorithmAttributesImpl()
    {
        this(null, null);
    }

    public EncodingAlgorithmAttributesImpl(Attributes attributes)
    {
        this(null, attributes);
    }

    public EncodingAlgorithmAttributesImpl(Map registeredEncodingAlgorithms, Attributes attributes)
    {
        _data = new String[48];
        _algorithmIds = new int[8];
        _algorithmData = new Object[8];
        _alphabets = new String[8];
        _toIndex = new boolean[8];
        _registeredEncodingAlgorithms = registeredEncodingAlgorithms;
        if(attributes != null)
            if(attributes instanceof EncodingAlgorithmAttributes)
                setAttributes((EncodingAlgorithmAttributes)attributes);
            else
                setAttributes(attributes);
    }

    public final void clear()
    {
        for(int i = 0; i < _length; i++)
        {
            _data[i * 6 + 4] = null;
            _algorithmData[i] = null;
        }

        _length = 0;
    }

    public void addAttribute(String URI, String localName, String qName, String type, String value)
    {
        if(_length >= _algorithmData.length)
            resize();
        int i = _length * 6;
        _data[i++] = replaceNull(URI);
        _data[i++] = replaceNull(localName);
        _data[i++] = replaceNull(qName);
        _data[i++] = replaceNull(type);
        _data[i++] = replaceNull(value);
        _toIndex[_length] = false;
        _alphabets[_length] = null;
        _length++;
    }

    public void addAttribute(String URI, String localName, String qName, String type, String value, boolean index, String alphabet)
    {
        if(_length >= _algorithmData.length)
            resize();
        int i = _length * 6;
        _data[i++] = replaceNull(URI);
        _data[i++] = replaceNull(localName);
        _data[i++] = replaceNull(qName);
        _data[i++] = replaceNull(type);
        _data[i++] = replaceNull(value);
        _toIndex[_length] = index;
        _alphabets[_length] = alphabet;
        _length++;
    }

    public void addAttributeWithBuiltInAlgorithmData(String URI, String localName, String qName, int builtInAlgorithmID, Object algorithmData)
    {
        if(_length >= _algorithmData.length)
            resize();
        int i = _length * 6;
        _data[i++] = replaceNull(URI);
        _data[i++] = replaceNull(localName);
        _data[i++] = replaceNull(qName);
        _data[i++] = "CDATA";
        _data[i++] = "";
        _data[i++] = null;
        _algorithmIds[_length] = builtInAlgorithmID;
        _algorithmData[_length] = algorithmData;
        _toIndex[_length] = false;
        _alphabets[_length] = null;
        _length++;
    }

    public void addAttributeWithAlgorithmData(String URI, String localName, String qName, String algorithmURI, int algorithmID, Object algorithmData)
    {
        if(_length >= _algorithmData.length)
            resize();
        int i = _length * 6;
        _data[i++] = replaceNull(URI);
        _data[i++] = replaceNull(localName);
        _data[i++] = replaceNull(qName);
        _data[i++] = "CDATA";
        _data[i++] = "";
        _data[i++] = algorithmURI;
        _algorithmIds[_length] = algorithmID;
        _algorithmData[_length] = algorithmData;
        _toIndex[_length] = false;
        _alphabets[_length] = null;
        _length++;
    }

    public void replaceWithAttributeAlgorithmData(int index, String algorithmURI, int algorithmID, Object algorithmData)
    {
        if(index < 0 || index >= _length)
        {
            return;
        } else
        {
            int i = index * 6;
            _data[i + 4] = null;
            _data[i + 5] = algorithmURI;
            _algorithmIds[index] = algorithmID;
            _algorithmData[index] = algorithmData;
            _toIndex[index] = false;
            _alphabets[index] = null;
            return;
        }
    }

    public void setAttributes(Attributes atts)
    {
        _length = atts.getLength();
        if(_length > 0)
        {
            if(_length >= _algorithmData.length)
                resizeNoCopy();
            int index = 0;
            for(int i = 0; i < _length; i++)
            {
                _data[index++] = atts.getURI(i);
                _data[index++] = atts.getLocalName(i);
                _data[index++] = atts.getQName(i);
                _data[index++] = atts.getType(i);
                _data[index++] = atts.getValue(i);
                index++;
                _toIndex[i] = false;
                _alphabets[i] = null;
            }

        }
    }

    public void setAttributes(EncodingAlgorithmAttributes atts)
    {
        _length = atts.getLength();
        if(_length > 0)
        {
            if(_length >= _algorithmData.length)
                resizeNoCopy();
            int index = 0;
            for(int i = 0; i < _length; i++)
            {
                _data[index++] = atts.getURI(i);
                _data[index++] = atts.getLocalName(i);
                _data[index++] = atts.getQName(i);
                _data[index++] = atts.getType(i);
                _data[index++] = atts.getValue(i);
                _data[index++] = atts.getAlgorithmURI(i);
                _algorithmIds[i] = atts.getAlgorithmIndex(i);
                _algorithmData[i] = atts.getAlgorithmData(i);
                _toIndex[i] = false;
                _alphabets[i] = null;
            }

        }
    }

    public final int getLength()
    {
        return _length;
    }

    public final String getLocalName(int index)
    {
        if(index >= 0 && index < _length)
            return _data[index * 6 + 1];
        else
            return null;
    }

    public final String getQName(int index)
    {
        if(index >= 0 && index < _length)
            return _data[index * 6 + 2];
        else
            return null;
    }

    public final String getType(int index)
    {
        if(index >= 0 && index < _length)
            return _data[index * 6 + 3];
        else
            return null;
    }

    public final String getURI(int index)
    {
        if(index >= 0 && index < _length)
            return _data[index * 6 + 0];
        else
            return null;
    }

    public final String getValue(int index)
    {
        if(index >= 0 && index < _length)
        {
            String value = _data[index * 6 + 4];
            if(value != null)
                return value;
        } else
        {
            return null;
        }
        if(_algorithmData[index] == null || _registeredEncodingAlgorithms == null)
            return null;
        try
        {
            return _data[index * 6 + 4] = convertEncodingAlgorithmDataToString(_algorithmIds[index], _data[index * 6 + 5], _algorithmData[index]).toString();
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
        for(int index = 0; index < _length; index++)
            if(qName.equals(_data[index * 6 + 2]))
                return index;

        return -1;
    }

    public final String getType(String qName)
    {
        int index = getIndex(qName);
        if(index >= 0)
            return _data[index * 6 + 3];
        else
            return null;
    }

    public final String getValue(String qName)
    {
        int index = getIndex(qName);
        if(index >= 0)
            return getValue(index);
        else
            return null;
    }

    public final int getIndex(String uri, String localName)
    {
        for(int index = 0; index < _length; index++)
            if(localName.equals(_data[index * 6 + 1]) && uri.equals(_data[index * 6 + 0]))
                return index;

        return -1;
    }

    public final String getType(String uri, String localName)
    {
        int index = getIndex(uri, localName);
        if(index >= 0)
            return _data[index * 6 + 3];
        else
            return null;
    }

    public final String getValue(String uri, String localName)
    {
        int index = getIndex(uri, localName);
        if(index >= 0)
            return getValue(index);
        else
            return null;
    }

    public final String getAlgorithmURI(int index)
    {
        if(index >= 0 && index < _length)
            return _data[index * 6 + 5];
        else
            return null;
    }

    public final int getAlgorithmIndex(int index)
    {
        if(index >= 0 && index < _length)
            return _algorithmIds[index];
        else
            return -1;
    }

    public final Object getAlgorithmData(int index)
    {
        if(index >= 0 && index < _length)
            return _algorithmData[index];
        else
            return null;
    }

    public final String getAlpababet(int index)
    {
        if(index >= 0 && index < _length)
            return _alphabets[index];
        else
            return null;
    }

    public final boolean getToIndex(int index)
    {
        if(index >= 0 && index < _length)
            return _toIndex[index];
        else
            return false;
    }

    private final String replaceNull(String s)
    {
        return s == null ? "" : s;
    }

    private final void resizeNoCopy()
    {
        int newLength = (_length * 3) / 2 + 1;
        _data = new String[newLength * 6];
        _algorithmIds = new int[newLength];
        _algorithmData = new Object[newLength];
    }

    private final void resize()
    {
        int newLength = (_length * 3) / 2 + 1;
        String data[] = new String[newLength * 6];
        int algorithmIds[] = new int[newLength];
        Object algorithmData[] = new Object[newLength];
        String alphabets[] = new String[newLength];
        boolean toIndex[] = new boolean[newLength];
        System.arraycopy(_data, 0, data, 0, _length * 6);
        System.arraycopy(_algorithmIds, 0, algorithmIds, 0, _length);
        System.arraycopy(((Object) (_algorithmData)), 0, ((Object) (algorithmData)), 0, _length);
        System.arraycopy(_alphabets, 0, alphabets, 0, _length);
        System.arraycopy(_toIndex, 0, toIndex, 0, _length);
        _data = data;
        _algorithmIds = algorithmIds;
        _algorithmData = algorithmData;
        _alphabets = alphabets;
        _toIndex = toIndex;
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
    private static final int URI_OFFSET = 0;
    private static final int LOCALNAME_OFFSET = 1;
    private static final int QNAME_OFFSET = 2;
    private static final int TYPE_OFFSET = 3;
    private static final int VALUE_OFFSET = 4;
    private static final int ALGORITHMURI_OFFSET = 5;
    private static final int SIZE = 6;
    private Map _registeredEncodingAlgorithms;
    private int _length;
    private String _data[];
    private int _algorithmIds[];
    private Object _algorithmData[];
    private String _alphabets[];
    private boolean _toIndex[];
}
