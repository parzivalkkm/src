// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.xml.simpleparser;

import java.util.HashMap;

public class EntitiesToUnicode
{

    public EntitiesToUnicode()
    {
    }

    public static char decodeEntity(String s)
    {
        if(s.startsWith("#x"))
            try
            {
                return (char)Integer.parseInt(s.substring(2), 16);
            }
            catch(NumberFormatException numberformatexception)
            {
                return '\0';
            }
        if(s.startsWith("#"))
            try
            {
                return (char)Integer.parseInt(s.substring(1));
            }
            catch(NumberFormatException numberformatexception1)
            {
                return '\0';
            }
        Character character = (Character)map.get(s);
        if(character == null)
            return '\0';
        else
            return character.charValue();
    }

    public static String decodeString(String s)
    {
        int i = s.indexOf('&');
        if(i == -1)
            return s;
        StringBuffer stringbuffer = new StringBuffer(s.substring(0, i));
        do
        {
            int j = s.indexOf(';', i);
            if(j == -1)
            {
                stringbuffer.append(s.substring(i));
                return stringbuffer.toString();
            }
            for(int k = s.indexOf('&', i + 1); k != -1 && k < j; k = s.indexOf('&', i + 1))
            {
                stringbuffer.append(s.substring(i, k));
                i = k;
            }

            char c = decodeEntity(s.substring(i + 1, j));
            if(s.length() < j + 1)
                return stringbuffer.toString();
            if(c == 0)
                stringbuffer.append(s.substring(i, j + 1));
            else
                stringbuffer.append(c);
            i = s.indexOf('&', j);
            if(i == -1)
            {
                stringbuffer.append(s.substring(j + 1));
                return stringbuffer.toString();
            }
            stringbuffer.append(s.substring(j + 1, i));
        } while(true);
    }

    public static final HashMap map;

    static 
    {
        map = new HashMap();
        map.put("nbsp", new Character('\240'));
        map.put("iexcl", new Character('\241'));
        map.put("cent", new Character('\242'));
        map.put("pound", new Character('\243'));
        map.put("curren", new Character('\244'));
        map.put("yen", new Character('\245'));
        map.put("brvbar", new Character('\246'));
        map.put("sect", new Character('\247'));
        map.put("uml", new Character('\250'));
        map.put("copy", new Character('\251'));
        map.put("ordf", new Character('\252'));
        map.put("laquo", new Character('\253'));
        map.put("not", new Character('\254'));
        map.put("shy", new Character('\255'));
        map.put("reg", new Character('\256'));
        map.put("macr", new Character('\257'));
        map.put("deg", new Character('\260'));
        map.put("plusmn", new Character('\261'));
        map.put("sup2", new Character('\262'));
        map.put("sup3", new Character('\263'));
        map.put("acute", new Character('\264'));
        map.put("micro", new Character('\265'));
        map.put("para", new Character('\266'));
        map.put("middot", new Character('\267'));
        map.put("cedil", new Character('\270'));
        map.put("sup1", new Character('\271'));
        map.put("ordm", new Character('\272'));
        map.put("raquo", new Character('\273'));
        map.put("frac14", new Character('\274'));
        map.put("frac12", new Character('\275'));
        map.put("frac34", new Character('\276'));
        map.put("iquest", new Character('\277'));
        map.put("Agrave", new Character('\300'));
        map.put("Aacute", new Character('\301'));
        map.put("Acirc", new Character('\302'));
        map.put("Atilde", new Character('\303'));
        map.put("Auml", new Character('\304'));
        map.put("Aring", new Character('\305'));
        map.put("AElig", new Character('\306'));
        map.put("Ccedil", new Character('\307'));
        map.put("Egrave", new Character('\310'));
        map.put("Eacute", new Character('\311'));
        map.put("Ecirc", new Character('\312'));
        map.put("Euml", new Character('\313'));
        map.put("Igrave", new Character('\314'));
        map.put("Iacute", new Character('\315'));
        map.put("Icirc", new Character('\316'));
        map.put("Iuml", new Character('\317'));
        map.put("ETH", new Character('\320'));
        map.put("Ntilde", new Character('\321'));
        map.put("Ograve", new Character('\322'));
        map.put("Oacute", new Character('\323'));
        map.put("Ocirc", new Character('\324'));
        map.put("Otilde", new Character('\325'));
        map.put("Ouml", new Character('\326'));
        map.put("times", new Character('\327'));
        map.put("Oslash", new Character('\330'));
        map.put("Ugrave", new Character('\331'));
        map.put("Uacute", new Character('\332'));
        map.put("Ucirc", new Character('\333'));
        map.put("Uuml", new Character('\334'));
        map.put("Yacute", new Character('\335'));
        map.put("THORN", new Character('\336'));
        map.put("szlig", new Character('\337'));
        map.put("agrave", new Character('\340'));
        map.put("aacute", new Character('\341'));
        map.put("acirc", new Character('\342'));
        map.put("atilde", new Character('\343'));
        map.put("auml", new Character('\344'));
        map.put("aring", new Character('\345'));
        map.put("aelig", new Character('\346'));
        map.put("ccedil", new Character('\347'));
        map.put("egrave", new Character('\350'));
        map.put("eacute", new Character('\351'));
        map.put("ecirc", new Character('\352'));
        map.put("euml", new Character('\353'));
        map.put("igrave", new Character('\354'));
        map.put("iacute", new Character('\355'));
        map.put("icirc", new Character('\356'));
        map.put("iuml", new Character('\357'));
        map.put("eth", new Character('\360'));
        map.put("ntilde", new Character('\361'));
        map.put("ograve", new Character('\362'));
        map.put("oacute", new Character('\363'));
        map.put("ocirc", new Character('\364'));
        map.put("otilde", new Character('\365'));
        map.put("ouml", new Character('\366'));
        map.put("divide", new Character('\367'));
        map.put("oslash", new Character('\370'));
        map.put("ugrave", new Character('\371'));
        map.put("uacute", new Character('\372'));
        map.put("ucirc", new Character('\373'));
        map.put("uuml", new Character('\374'));
        map.put("yacute", new Character('\375'));
        map.put("thorn", new Character('\376'));
        map.put("yuml", new Character('\377'));
        map.put("fnof", new Character('\u0192'));
        map.put("Alpha", new Character('\u0391'));
        map.put("Beta", new Character('\u0392'));
        map.put("Gamma", new Character('\u0393'));
        map.put("Delta", new Character('\u0394'));
        map.put("Epsilon", new Character('\u0395'));
        map.put("Zeta", new Character('\u0396'));
        map.put("Eta", new Character('\u0397'));
        map.put("Theta", new Character('\u0398'));
        map.put("Iota", new Character('\u0399'));
        map.put("Kappa", new Character('\u039A'));
        map.put("Lambda", new Character('\u039B'));
        map.put("Mu", new Character('\u039C'));
        map.put("Nu", new Character('\u039D'));
        map.put("Xi", new Character('\u039E'));
        map.put("Omicron", new Character('\u039F'));
        map.put("Pi", new Character('\u03A0'));
        map.put("Rho", new Character('\u03A1'));
        map.put("Sigma", new Character('\u03A3'));
        map.put("Tau", new Character('\u03A4'));
        map.put("Upsilon", new Character('\u03A5'));
        map.put("Phi", new Character('\u03A6'));
        map.put("Chi", new Character('\u03A7'));
        map.put("Psi", new Character('\u03A8'));
        map.put("Omega", new Character('\u03A9'));
        map.put("alpha", new Character('\u03B1'));
        map.put("beta", new Character('\u03B2'));
        map.put("gamma", new Character('\u03B3'));
        map.put("delta", new Character('\u03B4'));
        map.put("epsilon", new Character('\u03B5'));
        map.put("zeta", new Character('\u03B6'));
        map.put("eta", new Character('\u03B7'));
        map.put("theta", new Character('\u03B8'));
        map.put("iota", new Character('\u03B9'));
        map.put("kappa", new Character('\u03BA'));
        map.put("lambda", new Character('\u03BB'));
        map.put("mu", new Character('\u03BC'));
        map.put("nu", new Character('\u03BD'));
        map.put("xi", new Character('\u03BE'));
        map.put("omicron", new Character('\u03BF'));
        map.put("pi", new Character('\u03C0'));
        map.put("rho", new Character('\u03C1'));
        map.put("sigmaf", new Character('\u03C2'));
        map.put("sigma", new Character('\u03C3'));
        map.put("tau", new Character('\u03C4'));
        map.put("upsilon", new Character('\u03C5'));
        map.put("phi", new Character('\u03C6'));
        map.put("chi", new Character('\u03C7'));
        map.put("psi", new Character('\u03C8'));
        map.put("omega", new Character('\u03C9'));
        map.put("thetasym", new Character('\u03D1'));
        map.put("upsih", new Character('\u03D2'));
        map.put("piv", new Character('\u03D6'));
        map.put("bull", new Character('\u2022'));
        map.put("hellip", new Character('\u2026'));
        map.put("prime", new Character('\u2032'));
        map.put("Prime", new Character('\u2033'));
        map.put("oline", new Character('\u203E'));
        map.put("frasl", new Character('\u2044'));
        map.put("weierp", new Character('\u2118'));
        map.put("image", new Character('\u2111'));
        map.put("real", new Character('\u211C'));
        map.put("trade", new Character('\u2122'));
        map.put("alefsym", new Character('\u2135'));
        map.put("larr", new Character('\u2190'));
        map.put("uarr", new Character('\u2191'));
        map.put("rarr", new Character('\u2192'));
        map.put("darr", new Character('\u2193'));
        map.put("harr", new Character('\u2194'));
        map.put("crarr", new Character('\u21B5'));
        map.put("lArr", new Character('\u21D0'));
        map.put("uArr", new Character('\u21D1'));
        map.put("rArr", new Character('\u21D2'));
        map.put("dArr", new Character('\u21D3'));
        map.put("hArr", new Character('\u21D4'));
        map.put("forall", new Character('\u2200'));
        map.put("part", new Character('\u2202'));
        map.put("exist", new Character('\u2203'));
        map.put("empty", new Character('\u2205'));
        map.put("nabla", new Character('\u2207'));
        map.put("isin", new Character('\u2208'));
        map.put("notin", new Character('\u2209'));
        map.put("ni", new Character('\u220B'));
        map.put("prod", new Character('\u220F'));
        map.put("sum", new Character('\u2211'));
        map.put("minus", new Character('\u2212'));
        map.put("lowast", new Character('\u2217'));
        map.put("radic", new Character('\u221A'));
        map.put("prop", new Character('\u221D'));
        map.put("infin", new Character('\u221E'));
        map.put("ang", new Character('\u2220'));
        map.put("and", new Character('\u2227'));
        map.put("or", new Character('\u2228'));
        map.put("cap", new Character('\u2229'));
        map.put("cup", new Character('\u222A'));
        map.put("int", new Character('\u222B'));
        map.put("there4", new Character('\u2234'));
        map.put("sim", new Character('\u223C'));
        map.put("cong", new Character('\u2245'));
        map.put("asymp", new Character('\u2248'));
        map.put("ne", new Character('\u2260'));
        map.put("equiv", new Character('\u2261'));
        map.put("le", new Character('\u2264'));
        map.put("ge", new Character('\u2265'));
        map.put("sub", new Character('\u2282'));
        map.put("sup", new Character('\u2283'));
        map.put("nsub", new Character('\u2284'));
        map.put("sube", new Character('\u2286'));
        map.put("supe", new Character('\u2287'));
        map.put("oplus", new Character('\u2295'));
        map.put("otimes", new Character('\u2297'));
        map.put("perp", new Character('\u22A5'));
        map.put("sdot", new Character('\u22C5'));
        map.put("lceil", new Character('\u2308'));
        map.put("rceil", new Character('\u2309'));
        map.put("lfloor", new Character('\u230A'));
        map.put("rfloor", new Character('\u230B'));
        map.put("lang", new Character('\u2329'));
        map.put("rang", new Character('\u232A'));
        map.put("loz", new Character('\u25CA'));
        map.put("spades", new Character('\u2660'));
        map.put("clubs", new Character('\u2663'));
        map.put("hearts", new Character('\u2665'));
        map.put("diams", new Character('\u2666'));
        map.put("quot", new Character('"'));
        map.put("amp", new Character('&'));
        map.put("apos", new Character('\''));
        map.put("lt", new Character('<'));
        map.put("gt", new Character('>'));
        map.put("OElig", new Character('\u0152'));
        map.put("oelig", new Character('\u0153'));
        map.put("Scaron", new Character('\u0160'));
        map.put("scaron", new Character('\u0161'));
        map.put("Yuml", new Character('\u0178'));
        map.put("circ", new Character('\u02C6'));
        map.put("tilde", new Character('\u02DC'));
        map.put("ensp", new Character('\u2002'));
        map.put("emsp", new Character('\u2003'));
        map.put("thinsp", new Character('\u2009'));
        map.put("zwnj", new Character('\u200C'));
        map.put("zwj", new Character('\u200D'));
        map.put("lrm", new Character('\u200E'));
        map.put("rlm", new Character('\u200F'));
        map.put("ndash", new Character('\u2013'));
        map.put("mdash", new Character('\u2014'));
        map.put("lsquo", new Character('\u2018'));
        map.put("rsquo", new Character('\u2019'));
        map.put("sbquo", new Character('\u201A'));
        map.put("ldquo", new Character('\u201C'));
        map.put("rdquo", new Character('\u201D'));
        map.put("bdquo", new Character('\u201E'));
        map.put("dagger", new Character('\u2020'));
        map.put("Dagger", new Character('\u2021'));
        map.put("permil", new Character('\u2030'));
        map.put("lsaquo", new Character('\u2039'));
        map.put("rsaquo", new Character('\u203A'));
        map.put("euro", new Character('\u20AC'));
    }
}
