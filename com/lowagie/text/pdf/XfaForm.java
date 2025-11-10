// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.xml.XmlDomWriter;
import java.io.*;
import java.util.*;
import javax.xml.parsers.*;
import org.w3c.dom.*;
import org.xml.sax.SAXException;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfDictionary, PdfArray, PRStream, PdfStream, 
//            PdfReader, PdfName, PdfObject, PdfString, 
//            PdfWriter, PdfIndirectObject, AcroFields

public class XfaForm
{
    public static class Xml2SomTemplate extends Xml2Som
    {

        public String getFieldType(String s)
        {
            Node node = (Node)name2Node.get(s);
            if(node == null)
                return null;
            if(node.getLocalName().equals("exclGroup"))
                return "exclGroup";
            Node node1;
            for(node1 = node.getFirstChild(); node1 != null && (node1.getNodeType() != 1 || !node1.getLocalName().equals("ui")); node1 = node1.getNextSibling());
            if(node1 == null)
                return null;
            for(Node node2 = node1.getFirstChild(); node2 != null; node2 = node2.getNextSibling())
                if(node2.getNodeType() == 1 && (!node2.getLocalName().equals("extras") || !node2.getLocalName().equals("picture")))
                    return node2.getLocalName();

            return null;
        }

        private void processTemplate(Node node, HashMap hashmap)
        {
            if(hashmap == null)
                hashmap = new HashMap();
            HashMap hashmap1 = new HashMap();
            for(Node node1 = node.getFirstChild(); node1 != null; node1 = node1.getNextSibling())
            {
                if(node1.getNodeType() != 1)
                    continue;
                String s = node1.getLocalName();
                if(s.equals("subform"))
                {
                    Node node2 = node1.getAttributes().getNamedItem("name");
                    String s1 = "#subform";
                    boolean flag = true;
                    if(node2 != null)
                    {
                        s1 = escapeSom(node2.getNodeValue());
                        flag = false;
                    }
                    Integer integer1;
                    if(flag)
                    {
                        integer1 = new Integer(anform);
                        anform++;
                    } else
                    {
                        integer1 = (Integer)hashmap1.get(s1);
                        if(integer1 == null)
                            integer1 = new Integer(0);
                        else
                            integer1 = new Integer(integer1.intValue() + 1);
                        hashmap1.put(s1, integer1);
                    }
                    stack.push(s1 + "[" + integer1.toString() + "]");
                    templateLevel++;
                    if(flag)
                        processTemplate(node1, hashmap);
                    else
                        processTemplate(node1, null);
                    templateLevel--;
                    stack.pop();
                    continue;
                }
                if(s.equals("field") || s.equals("exclGroup"))
                {
                    Node node3 = node1.getAttributes().getNamedItem("name");
                    if(node3 == null)
                        continue;
                    String s2 = escapeSom(node3.getNodeValue());
                    Integer integer = (Integer)hashmap.get(s2);
                    if(integer == null)
                        integer = new Integer(0);
                    else
                        integer = new Integer(integer.intValue() + 1);
                    hashmap.put(s2, integer);
                    stack.push(s2 + "[" + integer.toString() + "]");
                    String s3 = printStack();
                    order.add(s3);
                    inverseSearchAdd(s3);
                    name2Node.put(s3, node1);
                    stack.pop();
                    continue;
                }
                if(dynamicForm || templateLevel <= 0 || !s.equals("occur"))
                    continue;
                int i = 1;
                int j = 1;
                int k = 1;
                Node node4 = node1.getAttributes().getNamedItem("initial");
                if(node4 != null)
                    try
                    {
                        i = Integer.parseInt(node4.getNodeValue().trim());
                    }
                    catch(Exception exception) { }
                node4 = node1.getAttributes().getNamedItem("min");
                if(node4 != null)
                    try
                    {
                        j = Integer.parseInt(node4.getNodeValue().trim());
                    }
                    catch(Exception exception1) { }
                node4 = node1.getAttributes().getNamedItem("max");
                if(node4 != null)
                    try
                    {
                        k = Integer.parseInt(node4.getNodeValue().trim());
                    }
                    catch(Exception exception2) { }
                if(i != j || j != k)
                    dynamicForm = true;
            }

        }

        public boolean isDynamicForm()
        {
            return dynamicForm;
        }

        public void setDynamicForm(boolean flag)
        {
            dynamicForm = flag;
        }

        private boolean dynamicForm;
        private int templateLevel;

        public Xml2SomTemplate(Node node)
        {
            order = new ArrayList();
            name2Node = new HashMap();
            stack = new Stack2();
            anform = 0;
            templateLevel = 0;
            inverseSearch = new HashMap();
            processTemplate(node, null);
        }
    }

    public static class AcroFieldsSearch extends Xml2Som
    {

        public HashMap getAcroShort2LongName()
        {
            return acroShort2LongName;
        }

        public void setAcroShort2LongName(HashMap hashmap)
        {
            acroShort2LongName = hashmap;
        }

        private HashMap acroShort2LongName;

        public AcroFieldsSearch(Collection collection)
        {
            inverseSearch = new HashMap();
            acroShort2LongName = new HashMap();
            String s;
            String s1;
            for(Iterator iterator = collection.iterator(); iterator.hasNext(); inverseSearchAdd(inverseSearch, splitParts(s1), s))
            {
                s = (String)iterator.next();
                s1 = getShortName(s);
                acroShort2LongName.put(s1, s);
            }

        }
    }

    public static class Xml2SomDatasets extends Xml2Som
    {

        public Node insertNode(Node node, String s)
        {
            Stack2 stack2 = splitParts(s);
            Document document = node.getOwnerDocument();
            Object obj = null;
            node = node.getFirstChild();
            for(int i = 0; i < stack2.size(); i++)
            {
                String s1 = (String)stack2.get(i);
                int j = s1.lastIndexOf('[');
                String s2 = s1.substring(0, j);
                j = Integer.parseInt(s1.substring(j + 1, s1.length() - 1));
                int k = -1;
                for(obj = node.getFirstChild(); obj != null; obj = ((Node) (obj)).getNextSibling())
                {
                    if(((Node) (obj)).getNodeType() != 1)
                        continue;
                    String s3 = escapeSom(((Node) (obj)).getLocalName());
                    if(s3.equals(s2) && ++k == j)
                        break;
                }

                for(; k < j; k++)
                {
                    obj = document.createElementNS(null, s2);
                    obj = node.appendChild(((Node) (obj)));
                    org.w3c.dom.Attr attr = document.createAttributeNS("http://www.xfa.org/schema/xfa-data/1.0/", "dataNode");
                    attr.setNodeValue("dataGroup");
                    ((Node) (obj)).getAttributes().setNamedItemNS(attr);
                }

                node = ((Node) (obj));
            }

            inverseSearchAdd(inverseSearch, stack2, s);
            name2Node.put(s, obj);
            order.add(s);
            return ((Node) (obj));
        }

        private static boolean hasChildren(Node node)
        {
            Node node1 = node.getAttributes().getNamedItemNS("http://www.xfa.org/schema/xfa-data/1.0/", "dataNode");
            if(node1 != null)
            {
                String s = node1.getNodeValue();
                if("dataGroup".equals(s))
                    return true;
                if("dataValue".equals(s))
                    return false;
            }
            if(!node.hasChildNodes())
                return false;
            for(Node node2 = node.getFirstChild(); node2 != null; node2 = node2.getNextSibling())
                if(node2.getNodeType() == 1)
                    return true;

            return false;
        }

        private void processDatasetsInternal(Node node)
        {
            HashMap hashmap = new HashMap();
            for(Node node1 = node.getFirstChild(); node1 != null; node1 = node1.getNextSibling())
            {
                if(node1.getNodeType() != 1)
                    continue;
                String s = escapeSom(node1.getLocalName());
                Integer integer = (Integer)hashmap.get(s);
                if(integer == null)
                    integer = new Integer(0);
                else
                    integer = new Integer(integer.intValue() + 1);
                hashmap.put(s, integer);
                if(hasChildren(node1))
                {
                    stack.push(s + "[" + integer.toString() + "]");
                    processDatasetsInternal(node1);
                    stack.pop();
                } else
                {
                    stack.push(s + "[" + integer.toString() + "]");
                    String s1 = printStack();
                    order.add(s1);
                    inverseSearchAdd(s1);
                    name2Node.put(s1, node1);
                    stack.pop();
                }
            }

        }

        public Xml2SomDatasets(Node node)
        {
            order = new ArrayList();
            name2Node = new HashMap();
            stack = new Stack2();
            anform = 0;
            inverseSearch = new HashMap();
            processDatasetsInternal(node);
        }
    }

    public static class Xml2Som
    {

        public static String escapeSom(String s)
        {
            int i = s.indexOf('.');
            if(i < 0)
                return s;
            StringBuffer stringbuffer = new StringBuffer();
            int j = 0;
            for(; i >= 0; i = s.indexOf('.', i + 1))
            {
                stringbuffer.append(s.substring(j, i));
                stringbuffer.append('\\');
                j = i;
            }

            stringbuffer.append(s.substring(j));
            return stringbuffer.toString();
        }

        public static String unescapeSom(String s)
        {
            int i = s.indexOf('\\');
            if(i < 0)
                return s;
            StringBuffer stringbuffer = new StringBuffer();
            int j = 0;
            for(; i >= 0; i = s.indexOf('\\', i + 1))
            {
                stringbuffer.append(s.substring(j, i));
                j = i + 1;
            }

            stringbuffer.append(s.substring(j));
            return stringbuffer.toString();
        }

        protected String printStack()
        {
            if(stack.empty())
                return "";
            StringBuffer stringbuffer = new StringBuffer();
            for(int i = 0; i < stack.size(); i++)
                stringbuffer.append('.').append((String)stack.get(i));

            return stringbuffer.substring(1);
        }

        public static String getShortName(String s)
        {
            int i = s.indexOf(".#subform[");
            if(i < 0)
                return s;
            int j = 0;
            StringBuffer stringbuffer = new StringBuffer();
            for(; i >= 0; i = s.indexOf(".#subform[", j))
            {
                stringbuffer.append(s.substring(j, i));
                i = s.indexOf("]", i + 10);
                if(i < 0)
                    return stringbuffer.toString();
                j = i + 1;
            }

            stringbuffer.append(s.substring(j));
            return stringbuffer.toString();
        }

        public void inverseSearchAdd(String s)
        {
            inverseSearchAdd(inverseSearch, stack, s);
        }

        public static void inverseSearchAdd(HashMap hashmap, Stack2 stack2, String s)
        {
            String s1 = (String)stack2.peek();
            InverseStore inversestore = (InverseStore)hashmap.get(s1);
            if(inversestore == null)
            {
                inversestore = new InverseStore();
                hashmap.put(s1, inversestore);
            }
            for(int i = stack2.size() - 2; i >= 0; i--)
            {
                String s2 = (String)stack2.get(i);
                int j = inversestore.part.indexOf(s2);
                InverseStore inversestore1;
                if(j < 0)
                {
                    inversestore.part.add(s2);
                    inversestore1 = new InverseStore();
                    inversestore.follow.add(inversestore1);
                } else
                {
                    inversestore1 = (InverseStore)inversestore.follow.get(j);
                }
                inversestore = inversestore1;
            }

            inversestore.part.add("");
            inversestore.follow.add(s);
        }

        public String inverseSearchGlobal(ArrayList arraylist)
        {
            if(arraylist.isEmpty())
                return null;
            InverseStore inversestore = (InverseStore)inverseSearch.get(arraylist.get(arraylist.size() - 1));
            if(inversestore == null)
                return null;
            for(int i = arraylist.size() - 2; i >= 0; i--)
            {
                String s = (String)arraylist.get(i);
                int j = inversestore.part.indexOf(s);
                if(j < 0)
                    if(inversestore.isSimilar(s))
                        return null;
                    else
                        return inversestore.getDefaultName();
                inversestore = (InverseStore)inversestore.follow.get(j);
            }

            return inversestore.getDefaultName();
        }

        public static Stack2 splitParts(String s)
        {
            for(; s.startsWith("."); s = s.substring(1));
            Stack2 stack2 = new Stack2();
            int i = 0;
            boolean flag = false;
            do
            {
                int j = i;
                do
                {
                    j = s.indexOf('.', j);
                    if(j < 0 || s.charAt(j - 1) != '\\')
                        break;
                    j++;
                } while(true);
                if(j < 0)
                    break;
                String s1 = s.substring(i, j);
                if(!s1.endsWith("]"))
                    s1 = s1 + "[0]";
                stack2.add(s1);
                i = j + 1;
            } while(true);
            String s2 = s.substring(i);
            if(!s2.endsWith("]"))
                s2 = s2 + "[0]";
            stack2.add(s2);
            return stack2;
        }

        public ArrayList getOrder()
        {
            return order;
        }

        public void setOrder(ArrayList arraylist)
        {
            order = arraylist;
        }

        public HashMap getName2Node()
        {
            return name2Node;
        }

        public void setName2Node(HashMap hashmap)
        {
            name2Node = hashmap;
        }

        public HashMap getInverseSearch()
        {
            return inverseSearch;
        }

        public void setInverseSearch(HashMap hashmap)
        {
            inverseSearch = hashmap;
        }

        protected ArrayList order;
        protected HashMap name2Node;
        protected HashMap inverseSearch;
        protected Stack2 stack;
        protected int anform;

        public Xml2Som()
        {
        }
    }

    public static class Stack2 extends ArrayList
    {

        public Object peek()
        {
            if(size() == 0)
                throw new EmptyStackException();
            else
                return get(size() - 1);
        }

        public Object pop()
        {
            if(size() == 0)
            {
                throw new EmptyStackException();
            } else
            {
                Object obj = get(size() - 1);
                remove(size() - 1);
                return obj;
            }
        }

        public Object push(Object obj)
        {
            add(obj);
            return obj;
        }

        public boolean empty()
        {
            return size() == 0;
        }

        private static final long serialVersionUID = 0x9897098898ffc494L;

        public Stack2()
        {
        }
    }

    public static class InverseStore
    {

        public String getDefaultName()
        {
            InverseStore inversestore = this;
            do
            {
                Object obj = inversestore.follow.get(0);
                if(obj instanceof String)
                    return (String)obj;
                inversestore = (InverseStore)obj;
            } while(true);
        }

        public boolean isSimilar(String s)
        {
            int i = s.indexOf('[');
            s = s.substring(0, i + 1);
            for(int j = 0; j < part.size(); j++)
                if(((String)part.get(j)).startsWith(s))
                    return true;

            return false;
        }

        protected ArrayList part;
        protected ArrayList follow;

        public InverseStore()
        {
            part = new ArrayList();
            follow = new ArrayList();
        }
    }


    public XfaForm()
    {
    }

    public static PdfObject getXfaObject(PdfReader pdfreader)
    {
        PdfDictionary pdfdictionary = (PdfDictionary)PdfReader.getPdfObjectRelease(pdfreader.getCatalog().get(PdfName.ACROFORM));
        if(pdfdictionary == null)
            return null;
        else
            return PdfReader.getPdfObjectRelease(pdfdictionary.get(PdfName.XFA));
    }

    public XfaForm(PdfReader pdfreader)
        throws IOException, ParserConfigurationException, SAXException
    {
        reader = pdfreader;
        PdfObject pdfobject = getXfaObject(pdfreader);
        if(pdfobject == null)
        {
            xfaPresent = false;
            return;
        }
        xfaPresent = true;
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        if(pdfobject.isArray())
        {
            PdfArray pdfarray = (PdfArray)pdfobject;
            for(int i = 1; i < pdfarray.size(); i += 2)
            {
                PdfObject pdfobject1 = pdfarray.getDirectObject(i);
                if(pdfobject1 instanceof PRStream)
                {
                    byte abyte1[] = PdfReader.getStreamBytes((PRStream)pdfobject1);
                    bytearrayoutputstream.write(abyte1);
                }
            }

        } else
        if(pdfobject instanceof PRStream)
        {
            byte abyte0[] = PdfReader.getStreamBytes((PRStream)pdfobject);
            bytearrayoutputstream.write(abyte0);
        }
        bytearrayoutputstream.close();
        DocumentBuilderFactory documentbuilderfactory = DocumentBuilderFactory.newInstance();
        documentbuilderfactory.setNamespaceAware(true);
        DocumentBuilder documentbuilder = documentbuilderfactory.newDocumentBuilder();
        domDocument = documentbuilder.parse(new ByteArrayInputStream(bytearrayoutputstream.toByteArray()));
        extractNodes();
    }

    private void extractNodes()
    {
        Node node;
        for(node = domDocument.getFirstChild(); node.getChildNodes().getLength() == 0; node = node.getNextSibling());
        for(node = node.getFirstChild(); node != null; node = node.getNextSibling())
        {
            if(node.getNodeType() != 1)
                continue;
            String s = node.getLocalName();
            if(s.equals("template"))
            {
                templateNode = node;
                templateSom = new Xml2SomTemplate(node);
                continue;
            }
            if(s.equals("datasets"))
            {
                datasetsNode = node;
                datasetsSom = new Xml2SomDatasets(node.getFirstChild());
            }
        }

    }

    public static void setXfa(XfaForm xfaform, PdfReader pdfreader, PdfWriter pdfwriter)
        throws IOException
    {
        PdfDictionary pdfdictionary = (PdfDictionary)PdfReader.getPdfObjectRelease(pdfreader.getCatalog().get(PdfName.ACROFORM));
        if(pdfdictionary == null)
            return;
        PdfObject pdfobject = getXfaObject(pdfreader);
        if(pdfobject.isArray())
        {
            PdfArray pdfarray = (PdfArray)pdfobject;
            int i = -1;
            int j = -1;
            for(int k = 0; k < pdfarray.size(); k += 2)
            {
                PdfString pdfstring = pdfarray.getAsString(k);
                if("template".equals(pdfstring.toString()))
                    i = k + 1;
                if("datasets".equals(pdfstring.toString()))
                    j = k + 1;
            }

            if(i > -1 && j > -1)
            {
                pdfreader.killXref(pdfarray.getAsIndirectObject(i));
                pdfreader.killXref(pdfarray.getAsIndirectObject(j));
                PdfStream pdfstream1 = new PdfStream(serializeDoc(xfaform.templateNode));
                pdfstream1.flateCompress(pdfwriter.getCompressionLevel());
                pdfarray.set(i, pdfwriter.addToBody(pdfstream1).getIndirectReference());
                PdfStream pdfstream2 = new PdfStream(serializeDoc(xfaform.datasetsNode));
                pdfstream2.flateCompress(pdfwriter.getCompressionLevel());
                pdfarray.set(j, pdfwriter.addToBody(pdfstream2).getIndirectReference());
                pdfdictionary.put(PdfName.XFA, new PdfArray(pdfarray));
                return;
            }
        }
        pdfreader.killXref(pdfdictionary.get(PdfName.XFA));
        PdfStream pdfstream = new PdfStream(serializeDoc(xfaform.domDocument));
        pdfstream.flateCompress(pdfwriter.getCompressionLevel());
        PdfIndirectReference pdfindirectreference = pdfwriter.addToBody(pdfstream).getIndirectReference();
        pdfdictionary.put(PdfName.XFA, pdfindirectreference);
    }

    public void setXfa(PdfWriter pdfwriter)
        throws IOException
    {
        setXfa(this, reader, pdfwriter);
    }

    public static byte[] serializeDoc(Node node)
        throws IOException
    {
        XmlDomWriter xmldomwriter = new XmlDomWriter();
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        xmldomwriter.setOutput(bytearrayoutputstream, null);
        xmldomwriter.setCanonical(false);
        xmldomwriter.write(node);
        bytearrayoutputstream.close();
        return bytearrayoutputstream.toByteArray();
    }

    public boolean isXfaPresent()
    {
        return xfaPresent;
    }

    public Document getDomDocument()
    {
        return domDocument;
    }

    public String findFieldName(String s, AcroFields acrofields)
    {
        HashMap hashmap = acrofields.getFields();
        if(hashmap.containsKey(s))
            return s;
        if(acroFieldsSom == null)
            acroFieldsSom = new AcroFieldsSearch(hashmap.keySet());
        if(acroFieldsSom.getAcroShort2LongName().containsKey(s))
            return (String)acroFieldsSom.getAcroShort2LongName().get(s);
        else
            return acroFieldsSom.inverseSearchGlobal(Xml2Som.splitParts(s));
    }

    public String findDatasetsName(String s)
    {
        if(datasetsSom.getName2Node().containsKey(s))
            return s;
        else
            return datasetsSom.inverseSearchGlobal(Xml2Som.splitParts(s));
    }

    public Node findDatasetsNode(String s)
    {
        if(s == null)
            return null;
        s = findDatasetsName(s);
        if(s == null)
            return null;
        else
            return (Node)datasetsSom.getName2Node().get(s);
    }

    public static String getNodeText(Node node)
    {
        if(node == null)
            return "";
        else
            return getNodeText(node, "");
    }

    private static String getNodeText(Node node, String s)
    {
        for(Node node1 = node.getFirstChild(); node1 != null; node1 = node1.getNextSibling())
        {
            if(node1.getNodeType() == 1)
            {
                s = getNodeText(node1, s);
                continue;
            }
            if(node1.getNodeType() == 3)
                s = s + node1.getNodeValue();
        }

        return s;
    }

    public void setNodeText(Node node, String s)
    {
        if(node == null)
            return;
        for(Node node1 = null; (node1 = node.getFirstChild()) != null;)
            node.removeChild(node1);

        if(node.getAttributes().getNamedItemNS("http://www.xfa.org/schema/xfa-data/1.0/", "dataNode") != null)
            node.getAttributes().removeNamedItemNS("http://www.xfa.org/schema/xfa-data/1.0/", "dataNode");
        node.appendChild(domDocument.createTextNode(s));
        changed = true;
    }

    public void setXfaPresent(boolean flag)
    {
        xfaPresent = flag;
    }

    public void setDomDocument(Document document)
    {
        domDocument = document;
        extractNodes();
    }

    public PdfReader getReader()
    {
        return reader;
    }

    public void setReader(PdfReader pdfreader)
    {
        reader = pdfreader;
    }

    public boolean isChanged()
    {
        return changed;
    }

    public void setChanged(boolean flag)
    {
        changed = flag;
    }

    public Xml2SomTemplate getTemplateSom()
    {
        return templateSom;
    }

    public void setTemplateSom(Xml2SomTemplate xml2somtemplate)
    {
        templateSom = xml2somtemplate;
    }

    public Xml2SomDatasets getDatasetsSom()
    {
        return datasetsSom;
    }

    public void setDatasetsSom(Xml2SomDatasets xml2somdatasets)
    {
        datasetsSom = xml2somdatasets;
    }

    public AcroFieldsSearch getAcroFieldsSom()
    {
        return acroFieldsSom;
    }

    public void setAcroFieldsSom(AcroFieldsSearch acrofieldssearch)
    {
        acroFieldsSom = acrofieldssearch;
    }

    public Node getDatasetsNode()
    {
        return datasetsNode;
    }

    private Xml2SomTemplate templateSom;
    private Node templateNode;
    private Xml2SomDatasets datasetsSom;
    private Node datasetsNode;
    private AcroFieldsSearch acroFieldsSom;
    private PdfReader reader;
    private boolean xfaPresent;
    private Document domDocument;
    private boolean changed;
    public static final String XFA_DATA_SCHEMA = "http://www.xfa.org/schema/xfa-data/1.0/";
}
