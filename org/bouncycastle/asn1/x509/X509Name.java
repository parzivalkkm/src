// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import java.util.*;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.encoders.Hex;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            X509DefaultEntryConverter, X509NameTokenizer, X509NameEntryConverter

public class X509Name extends ASN1Encodable
{

    public static X509Name getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static X509Name getInstance(Object obj)
    {
        if(obj == null || (obj instanceof X509Name))
            return (X509Name)obj;
        if(obj instanceof ASN1Sequence)
            return new X509Name((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory \"" + obj.getClass().getName() + "\"");
    }

    public X509Name(ASN1Sequence asn1sequence)
    {
        converter = null;
        ordering = new Vector();
        values = new Vector();
        added = new Vector();
        seq = asn1sequence;
        for(Enumeration enumeration = asn1sequence.getObjects(); enumeration.hasMoreElements();)
        {
            ASN1Set asn1set = ASN1Set.getInstance(enumeration.nextElement());
            int i = 0;
            while(i < asn1set.size()) 
            {
                ASN1Sequence asn1sequence1 = ASN1Sequence.getInstance(asn1set.getObjectAt(i));
                if(asn1sequence1.size() != 2)
                    throw new IllegalArgumentException("badly sized pair");
                ordering.addElement(DERObjectIdentifier.getInstance(asn1sequence1.getObjectAt(0)));
                DEREncodable derencodable = asn1sequence1.getObjectAt(1);
                if(derencodable instanceof DERString)
                    values.addElement(((DERString)derencodable).getString());
                else
                    values.addElement("#" + bytesToString(Hex.encode(derencodable.getDERObject().getDEREncoded())));
                added.addElement(i == 0 ? ((Object) (FALSE)) : ((Object) (TRUE)));
                i++;
            }
        }

    }

    /**
     * @deprecated Method X509Name is deprecated
     */

    public X509Name(Hashtable hashtable)
    {
        this(((Vector) (null)), hashtable);
    }

    public X509Name(Vector vector, Hashtable hashtable)
    {
        this(vector, hashtable, ((X509NameEntryConverter) (new X509DefaultEntryConverter())));
    }

    public X509Name(Vector vector, Hashtable hashtable, X509NameEntryConverter x509nameentryconverter)
    {
        converter = null;
        ordering = new Vector();
        values = new Vector();
        added = new Vector();
        converter = x509nameentryconverter;
        if(vector != null)
        {
            for(int i = 0; i != vector.size(); i++)
            {
                ordering.addElement(vector.elementAt(i));
                added.addElement(FALSE);
            }

        } else
        {
            for(Enumeration enumeration = hashtable.keys(); enumeration.hasMoreElements(); added.addElement(FALSE))
                ordering.addElement(enumeration.nextElement());

        }
        for(int j = 0; j != ordering.size(); j++)
        {
            DERObjectIdentifier derobjectidentifier = (DERObjectIdentifier)ordering.elementAt(j);
            if(hashtable.get(derobjectidentifier) == null)
                throw new IllegalArgumentException("No attribute for object id - " + derobjectidentifier.getId() + " - passed to distinguished name");
            values.addElement(hashtable.get(derobjectidentifier));
        }

    }

    public X509Name(Vector vector, Vector vector1)
    {
        this(vector, vector1, ((X509NameEntryConverter) (new X509DefaultEntryConverter())));
    }

    public X509Name(Vector vector, Vector vector1, X509NameEntryConverter x509nameentryconverter)
    {
        converter = null;
        ordering = new Vector();
        values = new Vector();
        added = new Vector();
        converter = x509nameentryconverter;
        if(vector.size() != vector1.size())
            throw new IllegalArgumentException("oids vector must be same length as values.");
        for(int i = 0; i < vector.size(); i++)
        {
            ordering.addElement(vector.elementAt(i));
            values.addElement(vector1.elementAt(i));
            added.addElement(FALSE);
        }

    }

    public X509Name(String s)
    {
        this(DefaultReverse, DefaultLookUp, s);
    }

    public X509Name(String s, X509NameEntryConverter x509nameentryconverter)
    {
        this(DefaultReverse, DefaultLookUp, s, x509nameentryconverter);
    }

    public X509Name(boolean flag, String s)
    {
        this(flag, DefaultLookUp, s);
    }

    public X509Name(boolean flag, String s, X509NameEntryConverter x509nameentryconverter)
    {
        this(flag, DefaultLookUp, s, x509nameentryconverter);
    }

    public X509Name(boolean flag, Hashtable hashtable, String s)
    {
        this(flag, hashtable, s, ((X509NameEntryConverter) (new X509DefaultEntryConverter())));
    }

    private DERObjectIdentifier decodeOID(String s, Hashtable hashtable)
    {
        if(Strings.toUpperCase(s).startsWith("OID."))
            return new DERObjectIdentifier(s.substring(4));
        if(s.charAt(0) >= '0' && s.charAt(0) <= '9')
            return new DERObjectIdentifier(s);
        DERObjectIdentifier derobjectidentifier = (DERObjectIdentifier)hashtable.get(Strings.toLowerCase(s));
        if(derobjectidentifier == null)
            throw new IllegalArgumentException("Unknown object id - " + s + " - passed to distinguished name");
        else
            return derobjectidentifier;
    }

    public X509Name(boolean flag, Hashtable hashtable, String s, X509NameEntryConverter x509nameentryconverter)
    {
        converter = null;
        ordering = new Vector();
        values = new Vector();
        added = new Vector();
        converter = x509nameentryconverter;
        for(X509NameTokenizer x509nametokenizer = new X509NameTokenizer(s); x509nametokenizer.hasMoreTokens();)
        {
            String s1 = x509nametokenizer.nextToken();
            int i = s1.indexOf('=');
            if(i == -1)
                throw new IllegalArgumentException("badly formated directory string");
            String s2 = s1.substring(0, i);
            String s3 = s1.substring(i + 1);
            DERObjectIdentifier derobjectidentifier = decodeOID(s2, hashtable);
            if(s3.indexOf('+') > 0)
            {
                X509NameTokenizer x509nametokenizer1 = new X509NameTokenizer(s3, '+');
                ordering.addElement(derobjectidentifier);
                values.addElement(x509nametokenizer1.nextToken());
                added.addElement(FALSE);
                while(x509nametokenizer1.hasMoreTokens()) 
                {
                    String s4 = x509nametokenizer1.nextToken();
                    int l = s4.indexOf('=');
                    String s5 = s4.substring(0, l);
                    String s6 = s4.substring(l + 1);
                    ordering.addElement(decodeOID(s5, hashtable));
                    values.addElement(s6);
                    added.addElement(TRUE);
                }
            } else
            {
                ordering.addElement(derobjectidentifier);
                values.addElement(s3);
                added.addElement(FALSE);
            }
        }

        if(flag)
        {
            Vector vector = new Vector();
            Vector vector1 = new Vector();
            Vector vector2 = new Vector();
            int j = 1;
            for(int k = 0; k < ordering.size(); k++)
                if(((Boolean)added.elementAt(k)).booleanValue())
                {
                    vector.insertElementAt(ordering.elementAt(k), j);
                    vector1.insertElementAt(values.elementAt(k), j);
                    vector2.insertElementAt(added.elementAt(k), j);
                    j++;
                } else
                {
                    vector.insertElementAt(ordering.elementAt(k), 0);
                    vector1.insertElementAt(values.elementAt(k), 0);
                    vector2.insertElementAt(added.elementAt(k), 0);
                    j = 1;
                }

            ordering = vector;
            values = vector1;
            added = vector2;
        }
    }

    public Vector getOIDs()
    {
        Vector vector = new Vector();
        for(int i = 0; i != ordering.size(); i++)
            vector.addElement(ordering.elementAt(i));

        return vector;
    }

    public Vector getValues()
    {
        Vector vector = new Vector();
        for(int i = 0; i != values.size(); i++)
            vector.addElement(values.elementAt(i));

        return vector;
    }

    public Vector getValues(DERObjectIdentifier derobjectidentifier)
    {
        Vector vector = new Vector();
        for(int i = 0; i != values.size(); i++)
            if(ordering.elementAt(i).equals(derobjectidentifier))
                vector.addElement(values.elementAt(i));

        return vector;
    }

    public DERObject toASN1Object()
    {
        if(seq == null)
        {
            ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
            ASN1EncodableVector asn1encodablevector1 = new ASN1EncodableVector();
            DERObjectIdentifier derobjectidentifier = null;
            for(int i = 0; i != ordering.size(); i++)
            {
                ASN1EncodableVector asn1encodablevector2 = new ASN1EncodableVector();
                DERObjectIdentifier derobjectidentifier1 = (DERObjectIdentifier)ordering.elementAt(i);
                asn1encodablevector2.add(derobjectidentifier1);
                String s = (String)values.elementAt(i);
                asn1encodablevector2.add(converter.getConvertedValue(derobjectidentifier1, s));
                if(derobjectidentifier == null || ((Boolean)added.elementAt(i)).booleanValue())
                {
                    asn1encodablevector1.add(new DERSequence(asn1encodablevector2));
                } else
                {
                    asn1encodablevector.add(new DERSet(asn1encodablevector1));
                    asn1encodablevector1 = new ASN1EncodableVector();
                    asn1encodablevector1.add(new DERSequence(asn1encodablevector2));
                }
                derobjectidentifier = derobjectidentifier1;
            }

            asn1encodablevector.add(new DERSet(asn1encodablevector1));
            seq = new DERSequence(asn1encodablevector);
        }
        return seq;
    }

    public boolean equals(Object obj, boolean flag)
    {
        if(!flag)
            return equals(obj);
        if(obj == this)
            return true;
        if(!(obj instanceof X509Name) && !(obj instanceof ASN1Sequence))
            return false;
        DERObject derobject = ((DEREncodable)obj).getDERObject();
        if(getDERObject().equals(derobject))
            return true;
        X509Name x509name;
        try
        {
            x509name = getInstance(obj);
        }
        catch(IllegalArgumentException illegalargumentexception)
        {
            return false;
        }
        int i = ordering.size();
        if(i != x509name.ordering.size())
            return false;
        for(int j = 0; j < i; j++)
        {
            DERObjectIdentifier derobjectidentifier = (DERObjectIdentifier)ordering.elementAt(j);
            DERObjectIdentifier derobjectidentifier1 = (DERObjectIdentifier)x509name.ordering.elementAt(j);
            if(derobjectidentifier.equals(derobjectidentifier1))
            {
                String s = (String)values.elementAt(j);
                String s1 = (String)x509name.values.elementAt(j);
                if(!equivalentStrings(s, s1))
                    return false;
            } else
            {
                return false;
            }
        }

        return true;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof X509Name) && !(obj instanceof ASN1Sequence))
            return false;
        DERObject derobject = ((DEREncodable)obj).getDERObject();
        if(getDERObject().equals(derobject))
            return true;
        X509Name x509name;
        try
        {
            x509name = getInstance(obj);
        }
        catch(IllegalArgumentException illegalargumentexception)
        {
            return false;
        }
        int i = ordering.size();
        if(i != x509name.ordering.size())
            return false;
        boolean aflag[] = new boolean[i];
        int j;
        int k;
        byte byte0;
        if(ordering.elementAt(0).equals(x509name.ordering.elementAt(0)))
        {
            j = 0;
            k = i;
            byte0 = 1;
        } else
        {
            j = i - 1;
            k = -1;
            byte0 = -1;
        }
        for(int l = j; l != k; l += byte0)
        {
            boolean flag = false;
            DERObjectIdentifier derobjectidentifier = (DERObjectIdentifier)ordering.elementAt(l);
            String s = (String)values.elementAt(l);
            for(int i1 = 0; i1 < i; i1++)
            {
                if(aflag[i1])
                    continue;
                DERObjectIdentifier derobjectidentifier1 = (DERObjectIdentifier)x509name.ordering.elementAt(i1);
                if(!derobjectidentifier.equals(derobjectidentifier1))
                    continue;
                String s1 = (String)x509name.values.elementAt(i1);
                if(!equivalentStrings(s, s1))
                    continue;
                aflag[i1] = true;
                flag = true;
                break;
            }

            if(!flag)
                return false;
        }

        return true;
    }

    private boolean equivalentStrings(String s, String s1)
    {
        String s2 = Strings.toLowerCase(s.trim());
        String s3 = Strings.toLowerCase(s1.trim());
        if(!s2.equals(s3))
        {
            s2 = stripInternalSpaces(s2);
            s3 = stripInternalSpaces(s3);
            if(!s2.equals(s3))
                return false;
        }
        return true;
    }

    private String stripInternalSpaces(String s)
    {
        StringBuffer stringbuffer = new StringBuffer();
        if(s.length() != 0)
        {
            char c = s.charAt(0);
            stringbuffer.append(c);
            for(int i = 1; i < s.length(); i++)
            {
                char c1 = s.charAt(i);
                if(c != ' ' || c1 != ' ')
                    stringbuffer.append(c1);
                c = c1;
            }

        }
        return stringbuffer.toString();
    }

    public int hashCode()
    {
        ASN1Sequence asn1sequence = (ASN1Sequence)getDERObject();
        Enumeration enumeration = asn1sequence.getObjects();
        int i;
        for(i = 0; enumeration.hasMoreElements(); i ^= enumeration.nextElement().hashCode());
        return i;
    }

    private void appendValue(StringBuffer stringbuffer, Hashtable hashtable, DERObjectIdentifier derobjectidentifier, String s)
    {
        String s1 = (String)hashtable.get(derobjectidentifier);
        if(s1 != null)
            stringbuffer.append(s1);
        else
            stringbuffer.append(derobjectidentifier.getId());
        stringbuffer.append('=');
        int i = stringbuffer.length();
        stringbuffer.append(s);
        for(int j = stringbuffer.length(); i != j; i++)
            if(stringbuffer.charAt(i) == ',' || stringbuffer.charAt(i) == '"' || stringbuffer.charAt(i) == '\\' || stringbuffer.charAt(i) == '+' || stringbuffer.charAt(i) == '<' || stringbuffer.charAt(i) == '>' || stringbuffer.charAt(i) == ';')
            {
                stringbuffer.insert(i, "\\");
                i++;
                j++;
            }

    }

    public String toString(boolean flag, Hashtable hashtable)
    {
        StringBuffer stringbuffer = new StringBuffer();
        Vector vector = new Vector();
        boolean flag1 = true;
        StringBuffer stringbuffer1 = null;
        for(int i = 0; i < ordering.size(); i++)
            if(((Boolean)added.elementAt(i)).booleanValue())
            {
                stringbuffer1.append('+');
                appendValue(stringbuffer1, hashtable, (DERObjectIdentifier)ordering.elementAt(i), (String)values.elementAt(i));
            } else
            {
                stringbuffer1 = new StringBuffer();
                appendValue(stringbuffer1, hashtable, (DERObjectIdentifier)ordering.elementAt(i), (String)values.elementAt(i));
                vector.addElement(stringbuffer1);
            }

        if(flag)
        {
            for(int j = vector.size() - 1; j >= 0; j--)
            {
                if(flag1)
                    flag1 = false;
                else
                    stringbuffer.append(',');
                stringbuffer.append(vector.elementAt(j).toString());
            }

        } else
        {
            for(int k = 0; k < vector.size(); k++)
            {
                if(flag1)
                    flag1 = false;
                else
                    stringbuffer.append(',');
                stringbuffer.append(vector.elementAt(k).toString());
            }

        }
        return stringbuffer.toString();
    }

    private String bytesToString(byte abyte0[])
    {
        char ac[] = new char[abyte0.length];
        for(int i = 0; i != ac.length; i++)
            ac[i] = (char)(abyte0[i] & 0xff);

        return new String(ac);
    }

    public String toString()
    {
        return toString(DefaultReverse, DefaultSymbols);
    }

    public static final DERObjectIdentifier C;
    public static final DERObjectIdentifier O;
    public static final DERObjectIdentifier OU;
    public static final DERObjectIdentifier T;
    public static final DERObjectIdentifier CN;
    public static final DERObjectIdentifier SN;
    public static final DERObjectIdentifier STREET;
    public static final DERObjectIdentifier SERIALNUMBER;
    public static final DERObjectIdentifier L;
    public static final DERObjectIdentifier ST;
    public static final DERObjectIdentifier SURNAME;
    public static final DERObjectIdentifier GIVENNAME;
    public static final DERObjectIdentifier INITIALS;
    public static final DERObjectIdentifier GENERATION;
    public static final DERObjectIdentifier UNIQUE_IDENTIFIER;
    public static final DERObjectIdentifier BUSINESS_CATEGORY;
    public static final DERObjectIdentifier POSTAL_CODE;
    public static final DERObjectIdentifier DN_QUALIFIER;
    public static final DERObjectIdentifier PSEUDONYM;
    public static final DERObjectIdentifier DATE_OF_BIRTH;
    public static final DERObjectIdentifier PLACE_OF_BIRTH;
    public static final DERObjectIdentifier GENDER;
    public static final DERObjectIdentifier COUNTRY_OF_CITIZENSHIP;
    public static final DERObjectIdentifier COUNTRY_OF_RESIDENCE;
    public static final DERObjectIdentifier NAME_AT_BIRTH;
    public static final DERObjectIdentifier POSTAL_ADDRESS;
    public static final DERObjectIdentifier EmailAddress;
    public static final DERObjectIdentifier UnstructuredName;
    public static final DERObjectIdentifier UnstructuredAddress;
    public static final DERObjectIdentifier E;
    public static final DERObjectIdentifier DC;
    public static final DERObjectIdentifier UID;
    public static Hashtable OIDLookUp;
    public static boolean DefaultReverse = false;
    public static Hashtable DefaultSymbols;
    public static Hashtable RFC2253Symbols;
    public static Hashtable RFC1779Symbols;
    public static Hashtable SymbolLookUp;
    public static Hashtable DefaultLookUp;
    private static final Boolean TRUE = new Boolean(true);
    private static final Boolean FALSE = new Boolean(false);
    private X509NameEntryConverter converter;
    private Vector ordering;
    private Vector values;
    private Vector added;
    private ASN1Sequence seq;

    static 
    {
        C = new DERObjectIdentifier("2.5.4.6");
        O = new DERObjectIdentifier("2.5.4.10");
        OU = new DERObjectIdentifier("2.5.4.11");
        T = new DERObjectIdentifier("2.5.4.12");
        CN = new DERObjectIdentifier("2.5.4.3");
        SN = new DERObjectIdentifier("2.5.4.5");
        STREET = new DERObjectIdentifier("2.5.4.9");
        SERIALNUMBER = SN;
        L = new DERObjectIdentifier("2.5.4.7");
        ST = new DERObjectIdentifier("2.5.4.8");
        SURNAME = new DERObjectIdentifier("2.5.4.4");
        GIVENNAME = new DERObjectIdentifier("2.5.4.42");
        INITIALS = new DERObjectIdentifier("2.5.4.43");
        GENERATION = new DERObjectIdentifier("2.5.4.44");
        UNIQUE_IDENTIFIER = new DERObjectIdentifier("2.5.4.45");
        BUSINESS_CATEGORY = new DERObjectIdentifier("2.5.4.15");
        POSTAL_CODE = new DERObjectIdentifier("2.5.4.17");
        DN_QUALIFIER = new DERObjectIdentifier("2.5.4.46");
        PSEUDONYM = new DERObjectIdentifier("2.5.4.65");
        DATE_OF_BIRTH = new DERObjectIdentifier("1.3.6.1.5.5.7.9.1");
        PLACE_OF_BIRTH = new DERObjectIdentifier("1.3.6.1.5.5.7.9.2");
        GENDER = new DERObjectIdentifier("1.3.6.1.5.5.7.9.3");
        COUNTRY_OF_CITIZENSHIP = new DERObjectIdentifier("1.3.6.1.5.5.7.9.4");
        COUNTRY_OF_RESIDENCE = new DERObjectIdentifier("1.3.6.1.5.5.7.9.5");
        NAME_AT_BIRTH = new DERObjectIdentifier("1.3.36.8.3.14");
        POSTAL_ADDRESS = new DERObjectIdentifier("2.5.4.16");
        EmailAddress = PKCSObjectIdentifiers.pkcs_9_at_emailAddress;
        UnstructuredName = PKCSObjectIdentifiers.pkcs_9_at_unstructuredName;
        UnstructuredAddress = PKCSObjectIdentifiers.pkcs_9_at_unstructuredAddress;
        E = EmailAddress;
        DC = new DERObjectIdentifier("0.9.2342.19200300.100.1.25");
        UID = new DERObjectIdentifier("0.9.2342.19200300.100.1.1");
        OIDLookUp = new Hashtable();
        DefaultSymbols = OIDLookUp;
        RFC2253Symbols = new Hashtable();
        RFC1779Symbols = new Hashtable();
        SymbolLookUp = new Hashtable();
        DefaultLookUp = SymbolLookUp;
        DefaultSymbols.put(C, "C");
        DefaultSymbols.put(O, "O");
        DefaultSymbols.put(T, "T");
        DefaultSymbols.put(OU, "OU");
        DefaultSymbols.put(CN, "CN");
        DefaultSymbols.put(L, "L");
        DefaultSymbols.put(ST, "ST");
        DefaultSymbols.put(SN, "SERIALNUMBER");
        DefaultSymbols.put(EmailAddress, "E");
        DefaultSymbols.put(DC, "DC");
        DefaultSymbols.put(UID, "UID");
        DefaultSymbols.put(STREET, "STREET");
        DefaultSymbols.put(SURNAME, "SURNAME");
        DefaultSymbols.put(GIVENNAME, "GIVENNAME");
        DefaultSymbols.put(INITIALS, "INITIALS");
        DefaultSymbols.put(GENERATION, "GENERATION");
        DefaultSymbols.put(UnstructuredAddress, "unstructuredAddress");
        DefaultSymbols.put(UnstructuredName, "unstructuredName");
        DefaultSymbols.put(UNIQUE_IDENTIFIER, "UniqueIdentifier");
        DefaultSymbols.put(DN_QUALIFIER, "DN");
        DefaultSymbols.put(PSEUDONYM, "Pseudonym");
        DefaultSymbols.put(POSTAL_ADDRESS, "PostalAddress");
        DefaultSymbols.put(NAME_AT_BIRTH, "NameAtBirth");
        DefaultSymbols.put(COUNTRY_OF_CITIZENSHIP, "CountryOfCitizenship");
        DefaultSymbols.put(COUNTRY_OF_RESIDENCE, "CountryOfResidence");
        DefaultSymbols.put(GENDER, "Gender");
        DefaultSymbols.put(PLACE_OF_BIRTH, "PlaceOfBirth");
        DefaultSymbols.put(DATE_OF_BIRTH, "DateOfBirth");
        DefaultSymbols.put(POSTAL_CODE, "PostalCode");
        DefaultSymbols.put(BUSINESS_CATEGORY, "BusinessCategory");
        RFC2253Symbols.put(C, "C");
        RFC2253Symbols.put(O, "O");
        RFC2253Symbols.put(OU, "OU");
        RFC2253Symbols.put(CN, "CN");
        RFC2253Symbols.put(L, "L");
        RFC2253Symbols.put(ST, "ST");
        RFC2253Symbols.put(STREET, "STREET");
        RFC2253Symbols.put(DC, "DC");
        RFC2253Symbols.put(UID, "UID");
        RFC1779Symbols.put(C, "C");
        RFC1779Symbols.put(O, "O");
        RFC1779Symbols.put(OU, "OU");
        RFC1779Symbols.put(CN, "CN");
        RFC1779Symbols.put(L, "L");
        RFC1779Symbols.put(ST, "ST");
        RFC1779Symbols.put(STREET, "STREET");
        DefaultLookUp.put("c", C);
        DefaultLookUp.put("o", O);
        DefaultLookUp.put("t", T);
        DefaultLookUp.put("ou", OU);
        DefaultLookUp.put("cn", CN);
        DefaultLookUp.put("l", L);
        DefaultLookUp.put("st", ST);
        DefaultLookUp.put("sn", SN);
        DefaultLookUp.put("serialnumber", SN);
        DefaultLookUp.put("street", STREET);
        DefaultLookUp.put("emailaddress", E);
        DefaultLookUp.put("dc", DC);
        DefaultLookUp.put("e", E);
        DefaultLookUp.put("uid", UID);
        DefaultLookUp.put("surname", SURNAME);
        DefaultLookUp.put("givenname", GIVENNAME);
        DefaultLookUp.put("initials", INITIALS);
        DefaultLookUp.put("generation", GENERATION);
        DefaultLookUp.put("unstructuredaddress", UnstructuredAddress);
        DefaultLookUp.put("unstructuredname", UnstructuredName);
        DefaultLookUp.put("uniqueidentifier", UNIQUE_IDENTIFIER);
        DefaultLookUp.put("dn", DN_QUALIFIER);
        DefaultLookUp.put("pseudonym", PSEUDONYM);
        DefaultLookUp.put("postaladdress", POSTAL_ADDRESS);
        DefaultLookUp.put("nameofbirth", NAME_AT_BIRTH);
        DefaultLookUp.put("countryofcitizenship", COUNTRY_OF_CITIZENSHIP);
        DefaultLookUp.put("countryofresidence", COUNTRY_OF_RESIDENCE);
        DefaultLookUp.put("gender", GENDER);
        DefaultLookUp.put("placeofbirth", PLACE_OF_BIRTH);
        DefaultLookUp.put("dateofbirth", DATE_OF_BIRTH);
        DefaultLookUp.put("postalcode", POSTAL_CODE);
        DefaultLookUp.put("businesscategory", BUSINESS_CATEGORY);
    }
}
