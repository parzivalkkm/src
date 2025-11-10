// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NameConverter.java

package com.sun.xml.bind.api.impl;

import java.util.*;
import javax.lang.model.SourceVersion;

// Referenced classes of package com.sun.xml.bind.api.impl:
//            NameUtil

public interface NameConverter
{
    public static class Standard extends NameUtil
        implements NameConverter
    {

        public String toClassName(String s)
        {
            return toMixedCaseName(toWordList(s), true);
        }

        public String toVariableName(String s)
        {
            return toMixedCaseName(toWordList(s), false);
        }

        public String toInterfaceName(String token)
        {
            return toClassName(token);
        }

        public String toPropertyName(String s)
        {
            String prop = toClassName(s);
            if(prop.equals("Class"))
                prop = "Clazz";
            return prop;
        }

        public String toConstantName(String token)
        {
            return super.toConstantName(token);
        }

        public String toPackageName(String nsUri)
        {
            int idx = nsUri.indexOf(':');
            String scheme = "";
            if(idx >= 0)
            {
                scheme = nsUri.substring(0, idx);
                if(scheme.equalsIgnoreCase("http") || scheme.equalsIgnoreCase("urn"))
                    nsUri = nsUri.substring(idx + 1);
            }
            ArrayList tokens = tokenize(nsUri, "/: ");
            if(tokens.size() == 0)
                return null;
            if(tokens.size() > 1)
            {
                String lastToken = (String)tokens.get(tokens.size() - 1);
                idx = lastToken.lastIndexOf('.');
                if(idx > 0)
                {
                    lastToken = lastToken.substring(0, idx);
                    tokens.set(tokens.size() - 1, lastToken);
                }
            }
            String domain = (String)tokens.get(0);
            idx = domain.indexOf(':');
            if(idx >= 0)
                domain = domain.substring(0, idx);
            ArrayList r = reverse(tokenize(domain, scheme.equals("urn") ? ".-" : "."));
            if(((String)r.get(r.size() - 1)).equalsIgnoreCase("www"))
                r.remove(r.size() - 1);
            tokens.addAll(1, r);
            tokens.remove(0);
            for(int i = 0; i < tokens.size(); i++)
            {
                String token = (String)tokens.get(i);
                token = removeIllegalIdentifierChars(token);
                if(SourceVersion.isKeyword(token.toLowerCase()))
                    token = (new StringBuilder()).append('_').append(token).toString();
                tokens.set(i, token.toLowerCase());
            }

            return combine(tokens, '.');
        }

        private static String removeIllegalIdentifierChars(String token)
        {
            StringBuilder newToken = new StringBuilder(token.length() + 1);
            for(int i = 0; i < token.length(); i++)
            {
                char c = token.charAt(i);
                if(i == 0 && !Character.isJavaIdentifierStart(c))
                    newToken.append('_');
                if(!Character.isJavaIdentifierPart(c))
                    newToken.append('_');
                else
                    newToken.append(c);
            }

            return newToken.toString();
        }

        private static ArrayList tokenize(String str, String sep)
        {
            StringTokenizer tokens = new StringTokenizer(str, sep);
            ArrayList r = new ArrayList();
            for(; tokens.hasMoreTokens(); r.add(tokens.nextToken()));
            return r;
        }

        private static ArrayList reverse(List a)
        {
            ArrayList r = new ArrayList();
            for(int i = a.size() - 1; i >= 0; i--)
                r.add(a.get(i));

            return r;
        }

        private static String combine(List r, char sep)
        {
            StringBuilder buf = new StringBuilder(r.get(0).toString());
            for(int i = 1; i < r.size(); i++)
            {
                buf.append(sep);
                buf.append(r.get(i));
            }

            return buf.toString();
        }

        public volatile String toConstantName(List list)
        {
            return super.toConstantName(list);
        }

        public volatile List toWordList(String s)
        {
            return super.toWordList(s);
        }

        public volatile String capitalize(String s)
        {
            return super.capitalize(s);
        }

        public Standard()
        {
        }
    }


    public abstract String toClassName(String s);

    public abstract String toInterfaceName(String s);

    public abstract String toPropertyName(String s);

    public abstract String toConstantName(String s);

    public abstract String toVariableName(String s);

    public abstract String toPackageName(String s);

    public static final NameConverter standard = new Standard();
    public static final NameConverter jaxrpcCompatible = new Standard() {

        protected boolean isPunct(char c)
        {
            return c == '.' || c == '-' || c == ';' || c == '\267' || c == '\u0387' || c == '\u06DD' || c == '\u06DE';
        }

        protected boolean isLetter(char c)
        {
            return super.isLetter(c) || c == '_';
        }

        protected int classify(char c0)
        {
            if(c0 == '_')
                return 2;
            else
                return super.classify(c0);
        }

    }
;
    public static final NameConverter smart = new Standard() {

        public String toConstantName(String token)
        {
            String name = super.toConstantName(token);
            if(!SourceVersion.isKeyword(name))
                return name;
            else
                return (new StringBuilder()).append('_').append(name).toString();
        }

    }
;

}
