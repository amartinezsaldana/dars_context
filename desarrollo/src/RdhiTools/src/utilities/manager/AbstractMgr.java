package utilities.manager;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Vector;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.JSONSerializer;
import utilities.FiltroHI1;
import utilities.FiltroRDHI;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.Hi1Constants;
import utilities.constants.InputFieldsConstants;

public abstract class AbstractMgr {
	
	private static String DEFAULT_RTF_HEADER = "{\\rtf1\\adeflang1025\\ansi\\ansicpg1252\\uc1\\adeff0\\deff0\\stshfdbch0\\stshfloch0\\stshfhich0\\stshfbi0\\deflang3082\\deflangfe3082\\themelang3082\\themelangfe0\\themelangcs0{\\fonttbl{\\f0\\fbidi \\froman\\fcharset0\\fprq2{\\*\\panose 02020603050405020304}Times New Roman;}{\\f1\\fbidi \\fswiss\\fcharset0\\fprq2{\\*\\panose 020b0604020202020204}Arial;}{\\f2\\fbidi \\fmodern\\fcharset0\\fprq1{\\*\\panose 02070309020205020404}Courier New;}{\\f3\\fbidi \\froman\\fcharset2\\fprq2{\\*\\panose 05050102010706020507}Symbol;}{\\f5\\fbidi \\fmodern\\fcharset0\\fprq1{\\*\\panose 02070409020205020404}Courier;}{\\f10\\fbidi \\fnil\\fcharset2\\fprq2{\\*\\panose 05000000000000000000}Wingdings;}{\\f34\\fbidi \\froman\\fcharset0\\fprq2{\\*\\panose 02040503050406030204}Cambria Math;}{\\f38\\fbidi \\fswiss\\fcharset0\\fprq2{\\*\\panose 020b0604030504040204}Tahoma;}{\\f39\\fbidi \\fswiss\\fcharset0\\fprq2{\\*\\panose 020b0606020202030204}Arial Narrow;}{\\f40\\fbidi \\froman\\fcharset0\\fprq2{\\*\\panose 00000000000000000000}CG Times;}{\\flomajor\\f31500\\fbidi \\froman\\fcharset0\\fprq2{\\*\\panose 02020603050405020304}Times New Roman;}{\\fdbmajor\\f31501\\fbidi \\froman\\fcharset0\\fprq2{\\*\\panose 02020603050405020304}Times New Roman;}{\\fhimajor\\f31502\\fbidi \\froman\\fcharset0\\fprq2{\\*\\panose 02040503050406030204}Cambria;}{\\fbimajor\\f31503\\fbidi \\froman\\fcharset0\\fprq2{\\*\\panose 02020603050405020304}Times New Roman;}{\\flominor\\f31504\\fbidi \\froman\\fcharset0\\fprq2{\\*\\panose 02020603050405020304}Times New Roman;}{\\fdbminor\\f31505\\fbidi \\froman\\fcharset0\\fprq2{\\*\\panose 02020603050405020304}Times New Roman;}{\\fhiminor\\f31506\\fbidi \\fswiss\\fcharset0\\fprq2{\\*\\panose 020f0502020204030204}Calibri;}{\\fbiminor\\f31507\\fbidi \\froman\\fcharset0\\fprq2{\\*\\panose 02020603050405020304}Times New Roman;}{\\f41\\fbidi \\froman\\fcharset238\\fprq2 Times New Roman CE;}{\\f42\\fbidi \\froman\\fcharset204\\fprq2 Times New Roman Cyr;}{\\f44\\fbidi \\froman\\fcharset161\\fprq2 Times New Roman Greek;}{\\f45\\fbidi \\froman\\fcharset162\\fprq2 Times New Roman Tur;}{\\f46\\fbidi \\froman\\fcharset177\\fprq2 Times New Roman (Hebrew);}{\\f47\\fbidi \\froman\\fcharset178\\fprq2 Times New Roman (Arabic);}{\\f48\\fbidi \\froman\\fcharset186\\fprq2 Times New Roman Baltic;}{\\f49\\fbidi \\froman\\fcharset163\\fprq2 Times New Roman (Vietnamese);}{\\f51\\fbidi \\fswiss\\fcharset238\\fprq2 Arial CE;}{\\f52\\fbidi \\fswiss\\fcharset204\\fprq2 Arial Cyr;}{\\f54\\fbidi \\fswiss\\fcharset161\\fprq2 Arial Greek;}{\\f55\\fbidi \\fswiss\\fcharset162\\fprq2 Arial Tur;}{\\f56\\fbidi \\fswiss\\fcharset177\\fprq2 Arial (Hebrew);}{\\f57\\fbidi \\fswiss\\fcharset178\\fprq2 Arial (Arabic);}{\\f58\\fbidi \\fswiss\\fcharset186\\fprq2 Arial Baltic;}{\\f59\\fbidi \\fswiss\\fcharset163\\fprq2 Arial (Vietnamese);}{\\f61\\fbidi \\fmodern\\fcharset238\\fprq1 Courier New CE;}{\\f62\\fbidi \\fmodern\\fcharset204\\fprq1 Courier New Cyr;}{\\f64\\fbidi \\fmodern\\fcharset161\\fprq1 Courier New Greek;}{\\f65\\fbidi \\fmodern\\fcharset162\\fprq1 Courier New Tur;}{\\f66\\fbidi \\fmodern\\fcharset177\\fprq1 Courier New (Hebrew);}{\\f67\\fbidi \\fmodern\\fcharset178\\fprq1 Courier New (Arabic);}{\\f68\\fbidi \\fmodern\\fcharset186\\fprq1 Courier New Baltic;}{\\f69\\fbidi \\fmodern\\fcharset163\\fprq1 Courier New (Vietnamese);}{\\f381\\fbidi \\froman\\fcharset238\\fprq2 Cambria Math CE;}{\\f382\\fbidi \\froman\\fcharset204\\fprq2 Cambria Math Cyr;}{\\f384\\fbidi \\froman\\fcharset161\\fprq2 Cambria Math Greek;}{\\f385\\fbidi \\froman\\fcharset162\\fprq2 Cambria Math Tur;}{\\f388\\fbidi \\froman\\fcharset186\\fprq2 Cambria Math Baltic;}{\\f421\\fbidi \\fswiss\\fcharset238\\fprq2 Tahoma CE;}{\\f422\\fbidi \\fswiss\\fcharset204\\fprq2 Tahoma Cyr;}{\\f424\\fbidi \\fswiss\\fcharset161\\fprq2 Tahoma Greek;}{\\f425\\fbidi \\fswiss\\fcharset162\\fprq2 Tahoma Tur;}{\\f426\\fbidi \\fswiss\\fcharset177\\fprq2 Tahoma (Hebrew);}{\\f427\\fbidi \\fswiss\\fcharset178\\fprq2 Tahoma (Arabic);}{\\f428\\fbidi \\fswiss\\fcharset186\\fprq2 Tahoma Baltic;}{\\f429\\fbidi \\fswiss\\fcharset163\\fprq2 Tahoma (Vietnamese);}{\\f430\\fbidi \\fswiss\\fcharset222\\fprq2 Tahoma (Thai);}{\\f431\\fbidi \\fswiss\\fcharset238\\fprq2 Arial Narrow CE;}{\\f432\\fbidi \\fswiss\\fcharset204\\fprq2 Arial Narrow Cyr;}{\\f434\\fbidi \\fswiss\\fcharset161\\fprq2 Arial Narrow Greek;}{\\f435\\fbidi \\fswiss\\fcharset162\\fprq2 Arial Narrow Tur;}{\\f438\\fbidi \\fswiss\\fcharset186\\fprq2 Arial Narrow Baltic;}{\\flomajor\\f31508\\fbidi \\froman\\fcharset238\\fprq2 Times New Roman CE;}{\\flomajor\\f31509\\fbidi \\froman\\fcharset204\\fprq2 Times New Roman Cyr;}{\\flomajor\\f31511\\fbidi \\froman\\fcharset161\\fprq2 Times New Roman Greek;}{\\flomajor\\f31512\\fbidi \\froman\\fcharset162\\fprq2 Times New Roman Tur;}{\\flomajor\\f31513\\fbidi \\froman\\fcharset177\\fprq2 Times New Roman (Hebrew);}{\\flomajor\\f31514\\fbidi \\froman\\fcharset178\\fprq2 Times New Roman (Arabic);}{\\flomajor\\f31515\\fbidi \\froman\\fcharset186\\fprq2 Times New Roman Baltic;}{\\flomajor\\f31516\\fbidi \\froman\\fcharset163\\fprq2 Times New Roman (Vietnamese);}{\\fdbmajor\\f31518\\fbidi \\froman\\fcharset238\\fprq2 Times New Roman CE;}{\\fdbmajor\\f31519\\fbidi \\froman\\fcharset204\\fprq2 Times New Roman Cyr;}{\\fdbmajor\\f31521\\fbidi \\froman\\fcharset161\\fprq2 Times New Roman Greek;}{\\fdbmajor\\f31522\\fbidi \\froman\\fcharset162\\fprq2 Times New Roman Tur;}{\\fdbmajor\\f31523\\fbidi \\froman\\fcharset177\\fprq2 Times New Roman (Hebrew);}{\\fdbmajor\\f31524\\fbidi \\froman\\fcharset178\\fprq2 Times New Roman (Arabic);}{\\fdbmajor\\f31525\\fbidi \\froman\\fcharset186\\fprq2 Times New Roman Baltic;}{\\fdbmajor\\f31526\\fbidi \\froman\\fcharset163\\fprq2 Times New Roman (Vietnamese);}{\\fhimajor\\f31528\\fbidi \\froman\\fcharset238\\fprq2 Cambria CE;}{\\fhimajor\\f31529\\fbidi \\froman\\fcharset204\\fprq2 Cambria Cyr;}{\\fhimajor\\f31531\\fbidi \\froman\\fcharset161\\fprq2 Cambria Greek;}{\\fhimajor\\f31532\\fbidi \\froman\\fcharset162\\fprq2 Cambria Tur;}{\\fhimajor\\f31535\\fbidi \\froman\\fcharset186\\fprq2 Cambria Baltic;}{\\fbimajor\\f31538\\fbidi \\froman\\fcharset238\\fprq2 Times New Roman CE;}{\\fbimajor\\f31539\\fbidi \\froman\\fcharset204\\fprq2 Times New Roman Cyr;}{\\fbimajor\\f31541\\fbidi \\froman\\fcharset161\\fprq2 Times New Roman Greek;}{\\fbimajor\\f31542\\fbidi \\froman\\fcharset162\\fprq2 Times New Roman Tur;}{\\fbimajor\\f31543\\fbidi \\froman\\fcharset177\\fprq2 Times New Roman (Hebrew);}{\\fbimajor\\f31544\\fbidi \\froman\\fcharset178\\fprq2 Times New Roman (Arabic);}{\\fbimajor\\f31545\\fbidi \\froman\\fcharset186\\fprq2 Times New Roman Baltic;}{\\fbimajor\\f31546\\fbidi \\froman\\fcharset163\\fprq2 Times New Roman (Vietnamese);}{\\flominor\\f31548\\fbidi \\froman\\fcharset238\\fprq2 Times New Roman CE;}{\\flominor\\f31549\\fbidi \\froman\\fcharset204\\fprq2 Times New Roman Cyr;}{\\flominor\\f31551\\fbidi \\froman\\fcharset161\\fprq2 Times New Roman Greek;}{\\flominor\\f31552\\fbidi \\froman\\fcharset162\\fprq2 Times New Roman Tur;}{\\flominor\\f31553\\fbidi \\froman\\fcharset177\\fprq2 Times New Roman (Hebrew);}{\\flominor\\f31554\\fbidi \\froman\\fcharset178\\fprq2 Times New Roman (Arabic);}{\\flominor\\f31555\\fbidi \\froman\\fcharset186\\fprq2 Times New Roman Baltic;}{\\flominor\\f31556\\fbidi \\froman\\fcharset163\\fprq2 Times New Roman (Vietnamese);}{\\fdbminor\\f31558\\fbidi \\froman\\fcharset238\\fprq2 Times New Roman CE;}{\\fdbminor\\f31559\\fbidi \\froman\\fcharset204\\fprq2 Times New Roman Cyr;}{\\fdbminor\\f31561\\fbidi \\froman\\fcharset161\\fprq2 Times New Roman Greek;}{\\fdbminor\\f31562\\fbidi \\froman\\fcharset162\\fprq2 Times New Roman Tur;}{\\fdbminor\\f31563\\fbidi \\froman\\fcharset177\\fprq2 Times New Roman (Hebrew);}{\\fdbminor\\f31564\\fbidi \\froman\\fcharset178\\fprq2 Times New Roman (Arabic);}{\\fdbminor\\f31565\\fbidi \\froman\\fcharset186\\fprq2 Times New Roman Baltic;}{\\fdbminor\\f31566\\fbidi \\froman\\fcharset163\\fprq2 Times New Roman (Vietnamese);}{\\fhiminor\\f31568\\fbidi \\fswiss\\fcharset238\\fprq2 Calibri CE;}{\\fhiminor\\f31569\\fbidi \\fswiss\\fcharset204\\fprq2 Calibri Cyr;}{\\fhiminor\\f31571\\fbidi \\fswiss\\fcharset161\\fprq2 Calibri Greek;}{\\fhiminor\\f31572\\fbidi \\fswiss\\fcharset162\\fprq2 Calibri Tur;}{\\fhiminor\\f31575\\fbidi \\fswiss\\fcharset186\\fprq2 Calibri Baltic;}{\\fbiminor\\f31578\\fbidi \\froman\\fcharset238\\fprq2 Times New Roman CE;}{\\fbiminor\\f31579\\fbidi \\froman\\fcharset204\\fprq2 Times New Roman Cyr;}{\\fbiminor\\f31581\\fbidi \\froman\\fcharset161\\fprq2 Times New Roman Greek;}{\\fbiminor\\f31582\\fbidi \\froman\\fcharset162\\fprq2 Times New Roman Tur;}{\\fbiminor\\f31583\\fbidi \\froman\\fcharset177\\fprq2 Times New Roman (Hebrew);}{\\fbiminor\\f31584\\fbidi \\froman\\fcharset178\\fprq2 Times New Roman (Arabic);}{\\fbiminor\\f31585\\fbidi \\froman\\fcharset186\\fprq2 Times New Roman Baltic;}{\\fbiminor\\f31586\\fbidi \\froman\\fcharset163\\fprq2 Times New Roman (Vietnamese);}}{\\colortbl;\\red0\\green0\\blue0;\\red0\\green0\\blue255;\\red0\\green255\\blue255;\\red0\\green255\\blue0;\\red255\\green0\\blue255;\\red255\\green0\\blue0;\\red255\\green255\\blue0;\\red255\\green255\\blue255;\\red0\\green0\\blue128;\\red0\\green128\\blue128;\\red0\\green128\\blue0;\\red128\\green0\\blue128;\\red128\\green0\\blue0;\\red128\\green128\\blue0;\\red128\\green128\\blue128;\\red192\\green192\\blue192;\\red255\\green255\\blue255;\\red150\\green150\\blue150;\\red255\\green255\\blue153;\\red204\\green192\\blue218;\\red255\\green204\\blue153;\\red178\\green161\\blue199;}{\\*\\defchp }{\\*\\defpap \\ql \\li0\\ri0\\widctlpar\\wrapdefault\\aspalpha\\aspnum\\faauto\\adjustright\\rin0\\lin0\\itap0 }\\noqfpromote {\\stylesheet{\\ql \\li0\\ri0\\widctlpar\\wrapdefault\\aspalpha\\aspnum\\faauto\\adjustright\\rin0\\lin0\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\f2\\fs24\\lang1034\\langfe3082\\cgrid\\langnp1034\\langfenp3082 \\snext0 \\sqformat \\spriority0 \\styrsid9502928 Normal;}{\\s1\\qj \\li0\\ri0\\sl360\\slmult1\\keepn\\widctlpar\\tx-1724\\tx-1004\\tx-284\\tx0\\tqr\\tx10206\\tx10516\\tx11236\\tx11956\\tx12676\\tx13396\\tx14116\\tx14836\\tx15556\\tx16276\\tx16996\\tx17716\\tx18436\\wrapdefault\\hyphpar0\\aspalpha\\aspnum\\faauto\\outlinelevel0\\adjustright\\rin0\\lin0\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\b\\f39\\fs24\\lang1034\\langfe3082\\cgrid\\langnp1034\\langfenp3082 \\sbasedon0 \\snext0 \\sqformat \\spriority0 heading 1;}{\\s2\\qc \\li0\\ri0\\sb90\\sa54\\keepn\\widctlpar\\tx-1440\\tx-720\\tx0\\tx397\\tx624\\tx907\\tx1758\\tx3600\\wrapdefault\\hyphpar0\\aspalpha\\aspnum\\faauto\\outlinelevel1\\adjustright\\rin0\\lin0\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\b\\f40\\fs20\\expndtw-1\\lang1034\\langfe3082\\cgrid\\langnp1034\\langfenp3082 \\sbasedon0 \\snext0 \\sqformat \\spriority0 heading 2;}{\\s3\\qc \\li0\\ri0\\keepn\\widctlpar\\wrapdefault\\aspalpha\\aspnum\\faauto\\outlinelevel2\\adjustright\\rin0\\lin0\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\b\\f5\\fs18\\lang1034\\langfe3082\\cgrid\\langnp1034\\langfenp3082 \\sbasedon0 \\snext0 \\sqformat \\spriority0 heading 3;}{\\s4\\qc \\fi8\\li-8\\ri0\\keepn\\nowidctlpar\\wrapdefault\\aspalpha\\aspnum\\faauto\\outlinelevel3\\adjustright\\rin0\\lin-8\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\b\\f39\\fs20\\lang1034\\langfe3082\\cgrid\\langnp1034\\langfenp3082 \\sbasedon0 \\snext0 \\sqformat \\spriority0 heading 4;}{\\s5\\qc \\li-87\\ri0\\keepn\\nowidctlpar\\wrapdefault\\aspalpha\\aspnum\\faauto\\outlinelevel4\\adjustright\\rin0\\lin-87\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\b\\f39\\fs12\\lang1034\\langfe3082\\cgrid\\langnp1034\\langfenp3082 \\sbasedon0 \\snext0 \\sqformat \\spriority0 heading 5;}{\\s6\\qr \\li0\\ri0\\sl360\\slmult1\\keepn\\nowidctlpar\\wrapdefault\\hyphpar0\\nooverflow\\faroman\\outlinelevel5\\rin0\\lin0\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\b\\f39\\fs24\\lang3082\\langfe3082\\cgrid\\langnp3082\\langfenp3082 \\sbasedon0 \\snext0 \\sqformat \\spriority0 heading 6;}{\\s8\\qc \\fi-1020\\li1020\\ri0\\sl360\\slmult1\\keepn\\widctlpar\\tx-1440\\tx-720\\tx0\\tx398\\tx1020\\tx1815\\tx2880\\wrapdefault\\hyphpar0\\aspalpha\\aspnum\\faauto\\outlinelevel7\\adjustright\\rin0\\lin1020\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\b\\f39\\fs28\\expndtw-3\\lang1034\\langfe3082\\cgrid\\langnp1034\\langfenp3082 \\sbasedon0 \\snext0 \\sqformat \\spriority0 heading 8;}{\\s9\\qc \\li0\\ri0\\sb90\\sa54\\keepn\\widctlpar\\tx-1440\\tx-720\\tx0\\tx284\\tx567\\tx2160\\wrapdefault\\hyphpar0\\aspalpha\\aspnum\\faauto\\outlinelevel8\\adjustright\\rin0\\lin0\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\b\\f39\\fs18\\expndtw-2\\lang1034\\langfe3082\\cgrid\\langnp1034\\langfenp3082 \\sbasedon0 \\snext0 \\sqformat \\spriority0 heading 9;}{\\*\\cs10 \\additive \\ssemihidden \\spriority0 Default Paragraph Font;}{\\*\\ts11\\tsrowd\\trftsWidthB3\\trpaddl108\\trpaddr108\\trpaddfl3\\trpaddft3\\trpaddfb3\\trpaddfr3\\tblind0\\tblindtype3\\tscellwidthfts0\\tsvertalt\\tsbrdrt\\tsbrdrl\\tsbrdrb\\tsbrdrr\\tsbrdrdgl\\tsbrdrdgr\\tsbrdrh\\tsbrdrv \\ql \\li0\\ri0\\widctlpar\\wrapdefault\\aspalpha\\aspnum\\faauto\\adjustright\\rin0\\lin0\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\fs20\\lang3082\\langfe3082\\cgrid\\langnp3082\\langfenp3082 \\snext11 \\ssemihidden \\spriority0 Normal Table;}{\\*\\cs15 \\additive \\spriority0 Fuente de encabezado predeter.;}{\\*\\cs16 \\additive \\rtlch\\fcs1 \\af0 \\ltrch\\fcs0 \\b\\i\\fs24 \\sbasedon15 \\spriority0 Documento 4;}{\\*\\cs17 \\additive \\rtlch\\fcs1 \\af0 \\ltrch\\fcs0 \\sbasedon15 \\spriority0 Bibliogr.;}{\\*\\cs18 \\additive \\rtlch\\fcs1 \\af0 \\ltrch\\fcs0 \\sbasedon15 \\spriority0 Documento 5;}{\\*\\cs19 \\additive \\rtlch\\fcs1 \\af0 \\ltrch\\fcs0 \\f2\\fs24\\lang1033\\noproof0\\langnp1033 \\sbasedon15 \\spriority0 Documento 2;}{\\*\\cs20 \\additive \\rtlch\\fcs1 \\af0 \\ltrch\\fcs0 \\sbasedon15 \\spriority0 Documento 6;}{\\*\\cs21 \\additive \\rtlch\\fcs1 \\af0 \\ltrch\\fcs0 \\sbasedon15 \\spriority0 Documento 7;}{\\*\\cs22 \\additive \\rtlch\\fcs1 \\af0 \\ltrch\\fcs0 \\sbasedon15 \\spriority0 Documento 8;}{\\*\\cs23 \\additive \\rtlch\\fcs1 \\af0 \\ltrch\\fcs0 \\f2\\fs24\\lang1033\\noproof0\\langnp1033 \\sbasedon15 \\spriority0 Documento 3;}{\\s24\\ql \\fi-208\\li720\\ri0\\widctlpar\\tx-720\\tx0\\tqdec\\tx720\\wrapdefault\\hyphpar0\\aspalpha\\aspnum\\faauto\\adjustright\\rin0\\lin720\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\f2\\fs24\\lang1033\\langfe3082\\cgrid\\langnp1033\\langfenp3082 \\snext24 \\spriority0 P\\'c0\\'1b\\'01\\'c0r. der. 1;}{\\s25\\ql \\fi-294\\li1440\\ri0\\widctlpar\\tx-720\\tx0\\tx720\\tqdec\\tx1440\\wrapdefault\\hyphpar0\\aspalpha\\aspnum\\faauto\\adjustright\\rin0\\lin1440\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\f2\\fs24\\lang1033\\langfe3082\\cgrid\\langnp1033\\langfenp3082 \\snext25 \\spriority0 P\\'c0\\'1b\\'01\\'c0r. der. 2;}{\\s26\\ql \\fi-236\\li2160\\ri0\\widctlpar\\tx-720\\tx0\\tx720\\tx1440\\tqdec\\tx2160\\wrapdefault\\hyphpar0\\aspalpha\\aspnum\\faauto\\adjustright\\rin0\\lin2160\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\f2\\fs24\\lang1033\\langfe3082\\cgrid\\langnp1033\\langfenp3082 \\snext26 \\spriority0 P\\'c0\\'1b\\'01\\'c0r. der. 3;}{\\s27\\ql \\fi-236\\li2880\\ri0\\widctlpar\\tx-720\\tx0\\tx720\\tx1440\\tx2160\\tqdec\\tx2880\\wrapdefault\\hyphpar0\\aspalpha\\aspnum\\faauto\\adjustright\\rin0\\lin2880\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\f2\\fs24\\lang1033\\langfe3082\\cgrid\\langnp1033\\langfenp3082 \\snext27 \\spriority0 P\\'c0\\'1b\\'01\\'c0r. der. 4;}{\\s28\\ql \\li0\\ri0\\keep\\keepn\\widctlpar\\tx-720\\wrapdefault\\hyphpar0\\aspalpha\\aspnum\\faauto\\adjustright\\rin0\\lin0\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\f2\\fs24\\lang1033\\langfe3082\\cgrid\\langnp1033\\langfenp3082 \\snext28 \\spriority0 Documento 1;}{\\s29\\ql \\fi-356\\li3600\\ri0\\widctlpar\\tx-720\\tx0\\tx720\\tx1440\\tx2160\\tx2880\\tqdec\\tx3600\\wrapdefault\\hyphpar0\\aspalpha\\aspnum\\faauto\\adjustright\\rin0\\lin3600\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\f2\\fs24\\lang1033\\langfe3082\\cgrid\\langnp1033\\langfenp3082 \\snext29 \\spriority0 P\\'c0\\'1b\\'01\\'c0r. der. 5;}{\\s30\\ql \\fi-356\\li4320\\ri0\\widctlpar\\tx-720\\tx0\\tx720\\tx1440\\tx2160\\tx2880\\tx3600\\tqdec\\tx4320\\wrapdefault\\hyphpar0\\aspalpha\\aspnum\\faauto\\adjustright\\rin0\\lin4320\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\f2\\fs24\\lang1033\\langfe3082\\cgrid\\langnp1033\\langfenp3082 \\snext30 \\spriority0 P\\'c0\\'1b\\'01\\'c0r. der. 6;}{\\s31\\ql \\fi-222\\li5040\\ri0\\widctlpar\\tx-720\\tx0\\tx720\\tx1440\\tx2160\\tx2880\\tx3600\\tx4320\\tqdec\\tx5040\\wrapdefault\\hyphpar0\\aspalpha\\aspnum\\faauto\\adjustright\\rin0\\lin5040\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\f2\\fs24\\lang1033\\langfe3082\\cgrid\\langnp1033\\langfenp3082 \\snext31 \\spriority0 P\\'c0\\'1b\\'01\\'c0r. der. 7;}{\\s32\\ql \\fi-270\\li5760\\ri0\\widctlpar\\tx-720\\tx0\\tx720\\tx1440\\tx2160\\tx2880\\tx3600\\tx4320\\tx5040\\tqdec\\tx5760\\wrapdefault\\hyphpar0\\aspalpha\\aspnum\\faauto\\adjustright\\rin0\\lin5760\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\f2\\fs24\\lang1033\\langfe3082\\cgrid\\langnp1033\\langfenp3082 \\snext32 \\spriority0 P\\'c0\\'1b\\'01\\'c0r. der. 8;}{\\*\\cs33 \\additive \\rtlch\\fcs1 \\af0 \\ltrch\\fcs0 \\f2\\fs24\\lang1033\\noproof0\\langnp1033 \\sbasedon15 \\spriority0 T\\'c0)\\'01\\'c0cnico 2;}{\\*\\cs34 \\additive \\rtlch\\fcs1 \\af0 \\ltrch\\fcs0 \\f2\\fs24\\lang1033\\noproof0\\langnp1033 \\sbasedon15 \\spriority0 T\\'c0)\\'01\\'c0cnico 3;}{\\s35\\ql \\li0\\ri0\\widctlpar\\tx-720\\wrapdefault\\hyphpar0\\aspalpha\\aspnum\\faauto\\adjustright\\rin0\\lin0\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\b\\f2\\fs24\\lang1033\\langfe3082\\cgrid\\langnp1033\\langfenp3082 \\snext35 \\spriority0 T\\'c0)\\'01\\'c0cnico 4;}{\\*\\cs36 \\additive \\rtlch\\fcs1 \\af0 \\ltrch\\fcs0 \\f2\\fs24\\lang1033\\noproof0\\langnp1033 \\sbasedon15 \\spriority0 T\\'c0)\\'01\\'c0cnico 1;}{\\*\\cs37 \\additive \\rtlch\\fcs1 \\af0 \\ltrch\\fcs0 \\sbasedon15 \\spriority0 Inic. doc.;}{\\s38\\ql \\fi720\\li0\\ri0\\widctlpar\\tx-720\\wrapdefault\\hyphpar0\\aspalpha\\aspnum\\faauto\\adjustright\\rin0\\lin0\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\b\\f2\\fs24\\lang1033\\langfe3082\\cgrid\\langnp1033\\langfenp3082 \\snext38 \\spriority0 T\\'c0)\\'01\\'c0cnico 5;}{\\s39\\ql \\fi720\\li0\\ri0\\widctlpar\\tx-720\\wrapdefault\\hyphpar0\\aspalpha\\aspnum\\faauto\\adjustright\\rin0\\lin0\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\b\\f2\\fs24\\lang1033\\langfe3082\\cgrid\\langnp1033\\langfenp3082 \\snext39 \\spriority0 T\\'c0)\\'01\\'c0cnico 6;}{\\s40\\ql \\fi720\\li0\\ri0\\widctlpar\\tx-720\\wrapdefault\\hyphpar0\\aspalpha\\aspnum\\faauto\\adjustright\\rin0\\lin0\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\b\\f2\\fs24\\lang1033\\langfe3082\\cgrid\\langnp1033\\langfenp3082 \\snext40 \\spriority0 T\\'c0)\\'01\\'c0cnico 7;}{\\s41\\ql \\fi720\\li0\\ri0\\widctlpar\\tx-720\\wrapdefault\\hyphpar0\\aspalpha\\aspnum\\faauto\\adjustright\\rin0\\lin0\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\b\\f2\\fs24\\lang1033\\langfe3082\\cgrid\\langnp1033\\langfenp3082 \\snext41 \\spriority0 T\\'c0)\\'01\\'c0cnico 8;}{\\*\\cs42 \\additive \\rtlch\\fcs1 \\af0 \\ltrch\\fcs0 \\f2\\fs24\\lang1033\\noproof0\\langnp1033 \\sbasedon15 \\spriority0 Inic. est. t;}{\\s43\\ql \\li0\\ri0\\sl-240\\slmult0\\widctlpar\\tx-720\\wrapdefault\\hyphpar0\\aspalpha\\aspnum\\faauto\\adjustright\\rin0\\lin0\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\f2\\fs24\\lang1033\\langfe3082\\cgrid\\langnp1033\\langfenp3082 \\snext43 \\spriority0 Escr. legal;}{\\s44\\ql \\fi-720\\li720\\ri720\\sb480\\widctlpar\\tldot\\tx9000\\tqr\\tx9360\\wrapdefault\\hyphpar0\\aspalpha\\aspnum\\faauto\\adjustright\\rin720\\lin720\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\f2\\fs24\\lang1033\\langfe3082\\cgrid\\langnp1033\\langfenp3082 \\sbasedon0 \\snext0 \\sautoupd \\ssemihidden \\spriority0 toc 1;}{\\s45\\ql \\fi-720\\li1440\\ri720\\widctlpar\\tldot\\tx9000\\tqr\\tx9360\\wrapdefault\\hyphpar0\\aspalpha\\aspnum\\faauto\\adjustright\\rin720\\lin1440\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\f2\\fs24\\lang1033\\langfe3082\\cgrid\\langnp1033\\langfenp3082 \\sbasedon0 \\snext0 \\sautoupd \\ssemihidden \\spriority0 toc 2;}{\\s46\\ql \\fi-720\\li2160\\ri720\\widctlpar\\tldot\\tx9000\\tqr\\tx9360\\wrapdefault\\hyphpar0\\aspalpha\\aspnum\\faauto\\adjustright\\rin720\\lin2160\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\f2\\fs24\\lang1033\\langfe3082\\cgrid\\langnp1033\\langfenp3082 \\sbasedon0 \\snext0 \\sautoupd \\ssemihidden \\spriority0 toc 3;}{\\s47\\ql \\fi-720\\li2880\\ri720\\widctlpar\\tldot\\tx9000\\tqr\\tx9360\\wrapdefault\\hyphpar0\\aspalpha\\aspnum\\faauto\\adjustright\\rin720\\lin2880\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\f2\\fs24\\lang1033\\langfe3082\\cgrid\\langnp1033\\langfenp3082 \\sbasedon0 \\snext0 \\sautoupd \\ssemihidden \\spriority0 toc 4;}{\\s48\\ql \\fi-720\\li3600\\ri720\\widctlpar\\tldot\\tx9000\\tqr\\tx9360\\wrapdefault\\hyphpar0\\aspalpha\\aspnum\\faauto\\adjustright\\rin720\\lin3600\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\f2\\fs24\\lang1033\\langfe3082\\cgrid\\langnp1033\\langfenp3082 \\sbasedon0 \\snext0 \\sautoupd \\ssemihidden \\spriority0 toc 5;}{\\s49\\ql \\fi-720\\li720\\ri0\\widctlpar\\tx9000\\tqr\\tx9360\\wrapdefault\\hyphpar0\\aspalpha\\aspnum\\faauto\\adjustright\\rin0\\lin720\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\f2\\fs24\\lang1033\\langfe3082\\cgrid\\langnp1033\\langfenp3082 \\sbasedon0 \\snext0 \\sautoupd \\ssemihidden \\spriority0 toc 6;}{\\s50\\ql \\fi-720\\li720\\ri0\\widctlpar\\wrapdefault\\hyphpar0\\aspalpha\\aspnum\\faauto\\adjustright\\rin0\\lin720\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\f2\\fs24\\lang1033\\langfe3082\\cgrid\\langnp1033\\langfenp3082 \\sbasedon0 \\snext0 \\sautoupd \\ssemihidden \\spriority0 toc 7;}{\\s51\\ql \\fi-720\\li720\\ri0\\widctlpar\\tx9000\\tqr\\tx9360\\wrapdefault\\hyphpar0\\aspalpha\\aspnum\\faauto\\adjustright\\rin0\\lin720\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\f2\\fs24\\lang1033\\langfe3082\\cgrid\\langnp1033\\langfenp3082 \\sbasedon0 \\snext0 \\sautoupd \\ssemihidden \\spriority0 toc 8;}{\\s52\\ql \\fi-720\\li720\\ri0\\widctlpar\\tldot\\tx9000\\tqr\\tx9360\\wrapdefault\\hyphpar0\\aspalpha\\aspnum\\faauto\\adjustright\\rin0\\lin720\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\f2\\fs24\\lang1033\\langfe3082\\cgrid\\langnp1033\\langfenp3082 \\sbasedon0 \\snext0 \\sautoupd \\ssemihidden \\spriority0 toc 9;}{\\s53\\ql \\fi-1440\\li1440\\ri720\\widctlpar\\tldot\\tx9000\\tqr\\tx9360\\wrapdefault\\hyphpar0\\aspalpha\\aspnum\\faauto\\adjustright\\rin720\\lin1440\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\f2\\fs24\\lang1033\\langfe3082\\cgrid\\langnp1033\\langfenp3082 \\sbasedon0 \\snext53 \\spriority0 \\'edndice 1;}{\\s54\\ql \\fi-720\\li1440\\ri720\\widctlpar\\tldot\\tx9000\\tqr\\tx9360\\wrapdefault\\hyphpar0\\aspalpha\\aspnum\\faauto\\adjustright\\rin720\\lin1440\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\f2\\fs24\\lang1033\\langfe3082\\cgrid\\langnp1033\\langfenp3082 \\sbasedon0 \\snext54 \\spriority0 \\'edndice 2;}{\\s55\\ql \\li0\\ri0\\widctlpar\\tx9000\\tqr\\tx9360\\wrapdefault\\hyphpar0\\aspalpha\\aspnum\\faauto\\adjustright\\rin0\\lin0\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\f2\\fs24\\lang1033\\langfe3082\\cgrid\\langnp1033\\langfenp3082 \\sbasedon0 \\snext55 \\spriority0 toa;}{\\s56\\ql \\li0\\ri0\\widctlpar\\wrapdefault\\aspalpha\\aspnum\\faauto\\adjustright\\rin0\\lin0\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\f2\\fs24\\lang1034\\langfe3082\\cgrid\\langnp1034\\langfenp3082 \\sbasedon0 \\snext56 \\spriority0 ep\\'edgrafe;}{\\*\\cs57 \\additive \\spriority0 _Equation Caption;}{\\s58\\ql \\li0\\ri0\\widctlpar\\tqc\\tx4252\\tqr\\tx8504\\wrapdefault\\aspalpha\\aspnum\\faauto\\adjustright\\rin0\\lin0\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\f2\\fs24\\lang1034\\langfe3082\\cgrid\\langnp1034\\langfenp3082 \\sbasedon0 \\snext58 \\spriority0 header;}{\\s59\\ql \\li0\\ri0\\widctlpar\\tqc\\tx4252\\tqr\\tx8504\\wrapdefault\\aspalpha\\aspnum\\faauto\\adjustright\\rin0\\lin0\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\f2\\fs24\\lang1034\\langfe3082\\cgrid\\langnp1034\\langfenp3082 \\sbasedon0 \\snext59 \\spriority0 footer;}{\\*\\cs60 \\additive \\rtlch\\fcs1 \\af0 \\ltrch\\fcs0 \\sbasedon10 \\spriority0 page number;}{\\s61\\qc \\li0\\ri0\\sb1000\\sl360\\slmult1\\widctlpar\\wrapdefault\\aspalpha\\aspnum\\faauto\\adjustright\\rin0\\lin0\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\b\\f39\\fs24\\ul\\lang1034\\langfe3082\\cgrid\\langnp1034\\langfenp3082 \\sbasedon0 \\snext0 \\sqformat \\spriority0 caption;}{\\s62\\qj \\li0\\ri0\\sl360\\slmult1\\widctlpar\\tx-1440\\tx-720\\tx0\\tx397\\tx624\\tx907\\tx2268\\tx3600\\wrapdefault\\hyphpar0\\aspalpha\\aspnum\\faauto\\adjustright\\rin0\\lin0\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\f40\\fs24\\lang1034\\langfe3082\\cgrid\\langnp1034\\langfenp3082 \\sbasedon0 \\snext62 \\spriority0 Body Text;}{\\s63\\ql \\li0\\ri-689\\sb90\\sl360\\slmult1\\widctlpar\\tx-1440\\tx-720\\tx0\\tx397\\tx624\\tx2160\\wrapdefault\\hyphpar0\\aspalpha\\aspnum\\faauto\\adjustright\\rin-689\\lin0\\itap0 \\rtlch\\fcs1 \\af1\\afs20\\alang1025 \\ltrch\\fcs0 \\f1\\fs24\\expndtw-2\\lang1034\\langfe3082\\cgrid\\langnp1034\\langfenp3082 \\sbasedon0 \\snext63 \\spriority0 Body Text 3;}{\\s64\\qj \\li0\\ri0\\sa60\\sl360\\slmult1\\nowidctlpar\\tx426\\tx1701\\wrapdefault\\aspalpha\\aspnum\\faauto\\ilvl12\\adjustright\\rin0\\lin0\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\f39\\fs24\\lang1034\\langfe3082\\cgrid\\langnp1034\\langfenp3082 \\sbasedon0 \\snext64 \\spriority0 Body Text 2;}{\\s65\\qj \\li426\\ri0\\sl360\\slmult1\\widctlpar\\tx426\\tx1701\\wrapdefault\\aspalpha\\aspnum\\faauto\\adjustright\\rin0\\lin426\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\f39\\fs24\\lang1034\\langfe3082\\cgrid\\langnp1034\\langfenp3082 \\sbasedon0 \\snext65 \\spriority0 Body Text Indent 2;}{\\*\\ts66\\tsrowd\\trbrdrt\\brdrs\\brdrw10 \\trbrdrl\\brdrs\\brdrw10 \\trbrdrb\\brdrs\\brdrw10 \\trbrdrr\\brdrs\\brdrw10 \\trbrdrh\\brdrs\\brdrw10 \\trbrdrv\\brdrs\\brdrw10 \\trftsWidthB3\\trpaddl108\\trpaddr108\\trpaddfl3\\trpaddft3\\trpaddfb3\\trpaddfr3\\tblind0\\tblindtype3\\tscellwidthfts0\\tsvertalt\\tsbrdrt\\tsbrdrl\\tsbrdrb\\tsbrdrr\\tsbrdrdgl\\tsbrdrdgr\\tsbrdrh\\tsbrdrv \\ql \\li0\\ri0\\widctlpar\\wrapdefault\\aspalpha\\aspnum\\faauto\\adjustright\\rin0\\lin0\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\fs20\\lang3082\\langfe3082\\cgrid\\langnp3082\\langfenp3082 \\sbasedon11 \\snext66 \\spriority0 \\styrsid8079804 Table Grid;}{\\*\\cs67 \\additive \\rtlch\\fcs1 \\af0 \\ltrch\\fcs0 \\strike0\\ulnone\\cf2\\animtext0\\striked0 \\sbasedon10 \\spriority0 \\styrsid403775 Hyperlink;}{\\s68\\ql \\li0\\ri0\\sb100\\sa100\\sbauto1\\saauto1\\widctlpar\\wrapdefault\\aspalpha\\aspnum\\faauto\\adjustright\\rin0\\lin0\\itap0 \\rtlch\\fcs1 \\af0\\afs24\\alang1025 \\ltrch\\fcs0 \\fs24\\lang3082\\langfe3082\\cgrid\\langnp3082\\langfenp3082 \\sbasedon0 \\snext68 \\spriority0 \\styrsid403775 Normal (Web);}{\\s69\\ql \\li283\\ri0\\sa120\\widctlpar\\wrapdefault\\aspalpha\\aspnum\\faauto\\adjustright\\rin0\\lin283\\itap0 \\rtlch\\fcs1 \\af0\\afs20\\alang1025 \\ltrch\\fcs0 \\f2\\fs24\\lang1034\\langfe3082\\cgrid\\langnp1034\\langfenp3082 \\sbasedon0 \\snext69 \\spriority0 \\styrsid13524734 Body Text Indent;}{\\s70\\ql \\li0\\ri0\\widctlpar\\wrapdefault\\aspalpha\\aspnum\\faauto\\adjustright\\rin0\\lin0\\itap0 \\rtlch\\fcs1 \\af38\\afs16\\alang1025 \\ltrch\\fcs0 \\f38\\fs16\\lang1034\\langfe3082\\cgrid\\langnp1034\\langfenp3082 \\sbasedon0 \\snext70 \\ssemihidden \\spriority0 \\styrsid15994121 Balloon Text;}}";
	
	public String getManagerName()
	{
		return this.getClass().getName();
	}

	

	public static synchronized String[] getParameterValues(HttpServletRequest request, String param)
    {
  		try{

  			if(request.getCharacterEncoding()==null)
  				request.setCharacterEncoding(Constants.isoEnc);

  	  		String []params = request.getParameterValues(param);
  	  		String []parseParams = new String[params.length];
  	  		for(int i=0; i<params.length; i++){
  	  			String p = new String(params[i].getBytes(request.getCharacterEncoding()), Constants.encoding);
  	  			//p = parseParam(p);
  	  			parseParams[i] = p;
  	  		}
  	  		return parseParams;

  		}catch (Exception e) {
  			return null;
  		}
    }



//	/**
//	 * Método que busca un parametro de la petición por el nombre, si no lo encuentra devuelve un valor por defecto.
//     * @param req  Representa la petición que se efectua al servlet.
//     * @param name Nombre del parámetro
//     * @param defaultValue Nombre por defecto que se le dará al parámetro si no lo encuentra por el nombre
//	 */
//  	public static synchronized String getParameter( HttpServletRequest req, String name, String defaultValue){
//		 String _valor=Utiles.getParameter(req, name);
//		 if (_valor==null || _valor.equals("") || _valor.equals("null")) _valor=defaultValue;
//		 return _valor;
//	 	}
//
//	/**
//	 * Método que lista todos los parámetros que llegan al servlet
//	 * @return void
//	 * @param req Representa la petición que se efectua al servlet.
//	 */
//  	public static void getListParameter(HttpServletRequest req){
//	  	 String _valor=null;
//	  	 String _nombre=null;
//  		 Enumeration _listaNombres=req.getParameterNames();
//  		 Utiles.log.infoLog("************PARAMETROS DE LLEGADA DEL SERVLET : ");
//		 while(_listaNombres.hasMoreElements()){
//		 	_nombre=(String)_listaNombres.nextElement();
//			_valor=Utiles.getParameter(req, _nombre);
//			Utiles.log.infoLog("* Param -> "+_nombre+"="+_valor+"<-");
//		 }
//		 Utiles.log.infoLog("************ FIN PARAMETROS DE LLEGADA DEL SERVLET : ");
//	 	}


	/**
	 * Método que envía un mensaje informativo de utilidad al fichero de logs
	 * @return void
	 * @param cadena Cadena con el mensaje.
	 *
	 */
	public void auditInfoLog(String cadena) {
		Utiles.log.auditLog(""+ getManagerName() +"-->"+cadena);
	}

	
	/**
	 * Método que envía un mensaje de error al fichero de logs
	 * @return void
	 * @param cadena Cadena con el mensaje.
	 */
	public void auditErrorLog(String cadena) {
		Utiles.log.auditLog(""+ getManagerName()+" " +cadena);
	}
	
	public void errorLog(String cadena, Exception e ) {
	    Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
	}
	
	public void infoLog(String cadena) {
	    Utiles.log.infoLog(""+ getManagerName() +" "+cadena);
	}
	
	public void infoErrorLog(String cadena) {
	    Utiles.log.infoErrorLog(""+ getManagerName() +" "+cadena);
	}
	
	public void debugLog(String cadena) {
	    Utiles.log.debugLog(""+ getManagerName() +" "+cadena);
	}

	public static synchronized Vector<FiltroRDHI> cargarFiltrosRDHI(HttpServletRequest req, String tabla){
		Vector <FiltroRDHI>filtros = new Vector<FiltroRDHI>();
		String filterName;
		String filterValue;
		String filterComparison;
		JSONArray arrayFilters;
		int i=0;
		//Obtenemos los filtros de req, cambio para adaptarnos al filtrado en HttpServletRequest en ExtJS5
		String filtrosReq = Utiles.getParameter(req,"filter");
		
		if (filtrosReq != null && !filtrosReq.isEmpty())
		{
			//Guardamos los filtros en un JSONArray
			arrayFilters = (JSONArray) JSONSerializer.toJSON(filtrosReq);
		
			while(i < arrayFilters.size()){
				 FiltroRDHI filter = new FiltroRDHI();
				 
				 JSONObject objFilter = arrayFilters.getJSONObject(i); 
				 filterComparison = ((String)objFilter.get("operator"));
				 filterName = ((String)objFilter.get("property"));
				 filterValue = String.valueOf(objFilter.get("value"));
				 
				 //aNadimos el filtro
				 filter.setNombre(filterName);
				 filter.setValor(filterValue);
				 filter.setComparacion(filterComparison);
				 filtros.add(filter);
				 
				 //aNadimos un filtro por cada tabla de input field complejo
				 if (InputFieldsConstants.RDHI_ALIAS_FIELD_GENERIC.equals(filterName))
				 {
					 filter = new FiltroRDHI();
					 filter.setNombre(InputFieldsConstants.RDHI_ALIAS_FIELD_ADDRESS);
					 filter.setValor(filterValue);
					 filter.setComparacion(filterComparison);
					 filtros.add(filter);
					 
					 filter = new FiltroRDHI();
					 filter.setNombre(InputFieldsConstants.RDHI_ALIAS_FIELD_COORDINATES);
					 filter.setValor(filterValue);
					 filter.setComparacion(filterComparison);
					 filtros.add(filter);
					 
					 filter = new FiltroRDHI();
					 filter.setNombre(InputFieldsConstants.RDHI_ALIAS_FIELD_DEVICETYPE);
					 filter.setValor(filterValue);
					 filter.setComparacion(filterComparison);
					 filtros.add(filter);
					 
					 filter = new FiltroRDHI();
					 filter.setNombre(InputFieldsConstants.RDHI_ALIAS_FIELD_IPV4);
					 filter.setValor(filterValue);
					 filter.setComparacion(filterComparison);
					 filtros.add(filter);
					 
					 filter = new FiltroRDHI();
					 filter.setNombre(InputFieldsConstants.RDHI_ALIAS_FIELD_IPV6);
					 filter.setValor(filterValue);
					 filter.setComparacion(filterComparison);
					 filtros.add(filter);
					 
					 filter = new FiltroRDHI();
					 filter.setNombre(InputFieldsConstants.RDHI_ALIAS_FIELD_IPTEXT);
					 filter.setValor(filterValue);
					 filter.setComparacion(filterComparison);
					 filtros.add(filter);
					 
					 filter = new FiltroRDHI();
					 filter.setNombre(InputFieldsConstants.RDHI_ALIAS_FIELD_NAME);
					 filter.setValor(filterValue);
					 filter.setComparacion(filterComparison);
					 filtros.add(filter);
					 
					 filter = new FiltroRDHI();
					 filter.setNombre(InputFieldsConstants.RDHI_ALIAS_FIELD_AUTH);
					 filter.setValor(filterValue);
					 filter.setComparacion(filterComparison);
					 filtros.add(filter);
					 
					 filter = new FiltroRDHI();
					 filter.setNombre(InputFieldsConstants.RDHI_ALIAS_FIELD_PAYMENTS);
					 filter.setValor(filterValue);
					 filter.setComparacion(filterComparison);
					 filtros.add(filter);
					 
					 filter = new FiltroRDHI();
					 filter.setNombre(InputFieldsConstants.RHDI_ALIAS_FIELD_TELEPHONY);
					 filter.setValor(filterValue);
					 filter.setComparacion(filterComparison);
					 filtros.add(filter);
				 }

				 i++;
			 }
		}

		 //Si llamamos al servlet para cargar combos, el filtro es "query"
		//el valor de la query es el valor por el que filtramos el combo.
		 String query = Utiles.getParameter(req, "query", null);

		 if (query != null){
			 String[] strArray = query.split(",");
			 int n = strArray.length;

			 if (n > 1)
				 query = strArray[(n - 1)];
		 }
		 
		 String campo_query = Utiles.getParameter(req, "campo_query", Utiles.getParameter(req,"campo_query", null));

		 if(query!=null){
			FiltroRDHI f = new FiltroRDHI(campo_query, query, FiltroRDHI.STRING, FiltroRDHI.LIKE, tabla);
			filtros.add(f);
		 }
	
		 return filtros;
	}
	
	/**
	 * Método que carga los filtros para el modulo HI1
	 * @return Vector<FiltroHI1>
	 * @param cadena Cadena con el mensaje.
	 */
	
	public static synchronized Vector<FiltroHI1> cargarFiltrosHI1(HttpServletRequest req, String tabla){
		Vector <FiltroHI1>filtros = new Vector<FiltroHI1>();
		String filterName;
		String filterValue;
		String filterComparison;
		JSONArray arrayFilters;
		int i=0;
		//Obtenemos los filtros de req, cambio para adaptarnos al filtrado en HttpServletRequest en ExtJS5
		String filtrosReq = Utiles.getParameter(req,"filter");
		
		if (filtrosReq != null && !filtrosReq.isEmpty())
		{
			//Guardamos los filtros en un JSONArray
			arrayFilters = (JSONArray) JSONSerializer.toJSON(filtrosReq);
		
			while(i < arrayFilters.size()){
				
				 FiltroHI1 filter = new FiltroHI1();
				 
				 JSONObject objFilter = arrayFilters.getJSONObject(i); 
				 filterComparison = ((String)objFilter.get("operator"));
				 filterName = ((String)objFilter.get("property"));
				 filterValue = String.valueOf(objFilter.get("value"));

				/*Añadimos un filtro por cada tabla de input field complejo*/
				 if (InputFieldsConstants.RDHI_ALIAS_FIELD_GENERIC.equals(filterName))
				 {
					 filter = new FiltroHI1();
					 filter.setNombre(Hi1Constants.IN_FIELD_VALUE);
					 filter.setValor(filterValue);
					 filter.setComparacion(filterComparison);
					 filtros.add(filter);
					 
					 filter = new FiltroHI1();
					 filter.setNombre(Hi1Constants.IN_FIELD_TELEPHONY_VALUE);
					 filter.setValor(filterValue);
					 filter.setComparacion(filterComparison);
					 filtros.add(filter);
					 
				 } else {
					 
					 filter.setNombre(filterName);
					 filter.setValor(filterValue);
					 filter.setComparacion(filterComparison);
					 filtros.add(filter);
					 
				 }
				 
				 i++;
			 }
		}

		 //Si llamamos al servlet para cargar combos, el filtro es "query"
		//el valor de la query es el valor por el que filtramos el combo.
		 String query = Utiles.getParameter(req, "query", null);

		 if (query != null){
			 String[] strArray = query.split(",");
			 int n = strArray.length;

			 if (n > 1)
				 query = strArray[(n - 1)];
		 }
		 
		 String campo_query = Utiles.getParameter(req, "campo_query", Utiles.getParameter(req,"campo_query", null));

		 if(query!=null){
			FiltroHI1 f = new FiltroHI1(campo_query, query, FiltroHI1.STRING, FiltroHI1.LIKE, tabla);
			filtros.add(f);
		 }
	
		 return filtros;
	}
	
	

    public void imprimirPDF(HttpServletResponse res, byte []bytes)  throws IOException{
		res.setContentType("application/pdf");
		res.setContentLength(bytes.length);
		ServletOutputStream outputStream = null;
		try {
			outputStream = res.getOutputStream();
			outputStream.write(bytes, 0, bytes.length);
			outputStream.flush();
		}catch(IOException e) {
			throw e;
		}finally {
			if(outputStream != null) {
				outputStream.close();
			}
		}
    }

    public void imprimirRTF(HttpServletResponse res, Vector<String> vFiles)  throws IOException
    {
    	ServletOutputStream outputStream = null;
    	try {
	    	/*En este punto ya esta Creado el RTF*/
	
	    	/*forzamos al navegador a que nos descargue el fichero.*/
	        res.setContentType ("application/rtf"); //Tipo de fichero.
	        res.setHeader ("Content-Disposition", "inline;filename=RTFFile.rtf"); //Configurar cabecera http
	
	        outputStream = res.getOutputStream();
	
			/** Le ponemos la cabecera por defecto al fichero resultante **/
			outputStream.println(DEFAULT_RTF_HEADER);
	
			/** Concatenamos los RTF **/
			concatenateRtf(outputStream, vFiles);
	
			/** Cerramos el RTF **/
			outputStream.println("}");
	
			outputStream.flush ();
    	}catch(IOException e) {
    		throw e;
    	}finally {
    		if(outputStream != null) {
    			outputStream.close();
    		}
    	}
    }

    /** Método que devuelve el índice de la última llave "}" de la cabecera **/
	private static int getIndCabeceraRtf(String str)
	{
		String[] headTags = {"\\rtf","\\deff","\\fonttbl","\\filetbl","\\colortbl","\\stylesheet","\\listtables","\\revtbl"};
		int[] idx = new int[headTags.length];

		try{

			for (int i = 0; i<headTags.length; i++){

				idx[i] = str.indexOf(headTags[i]);
			}

			int indMax = 0;
			int tagMax = -1;

			for (int i = 0; i<headTags.length; i++){

				if (idx[i] > indMax){
					indMax = idx[i];
					tagMax = i;
				}
			}

			int nivelAnid = 1;
			int ind = indMax;

			if (tagMax != 0){

				while(nivelAnid > 0){

					char c = str.charAt(ind);

					if(c=='{')
						nivelAnid++;
					else if(c=='}')
						nivelAnid--;

					ind++;
				}
			}

			return ind;

		}catch(Exception e){
			return -1;
		}
	}

	/**
	 * Devuelve la cabecera en un string
	 * @param rtfString, fichero RTF en String
	 * @return
	 */
	private static String getCabeceraRtf(String rtfString){

			int ind = getIndCabeceraRtf(rtfString);

			if(ind != -1)
				return rtfString.substring(0, ind);
			else
				return "";
	}

	/**
	 * Devuelve el índice de la fila donde termina el documento
	 * @param lines, RTF en forma de vector de lineas
	 * @return
	 */
	private static int filaFinDoc(Vector<String> lines) {
		String linea = null;
		int lastRow = 0;
		boolean encontrado = false;
		for (int i = lines.size() - 1; i > 0 && !encontrado; i--) {
			linea = lines.elementAt(i);
			int ultInd = linea.lastIndexOf("}");
			if (ultInd != -1)
			{
				encontrado = true;
				lastRow = i;
				/** Eliminamos la "}" de la última fila,
        		 *  y se mantiene el contenido de la fila si lo tuviere. **/
				linea = linea.substring(0,ultInd);
				lines.set(i, linea);
			}

		}

		return lastRow;
	}


	/**
	 * Método que concatena varios ficheros RTF
	 * @param oos
	 * @param vFiles
	 */
	public static void concatenateRtf(ServletOutputStream outputStream, Vector<String> vFiles) {
		String fileName = null;
		BufferedReader file = null;
		BufferedReader file2 = null;
		String newPageLine = "\\page";

		try
		{
			for(int i=0; i<vFiles.size(); i++)
			{
				file = new BufferedReader(new FileReader(vFiles.get(i)));
				file2 = new BufferedReader(new FileReader(vFiles.get(i)));

				String str = rtfToString(file);
				int cabeceraInd = getIndCabeceraRtf(str);
				boolean finCabecera = false;

				String cadena = "";
				int charTotal = 0; //Caracteres del fichero leidos hasta el momento
				Vector<String> lines = new Vector<String>();

				while ((cadena = file2.readLine()) != null)
				{
					int charsAtLineEnd = cadena.length() + charTotal;

					if ((!finCabecera) && (cabeceraInd <= charsAtLineEnd))
					{
						/** El fin de cabecera se encuentra en esta linea **/
						int beginIndex = (cabeceraInd - charTotal);
						cadena = cadena.substring(beginIndex);

						finCabecera = true;
						lines.add(cadena);
					}
					else if ((!finCabecera) && (cabeceraInd > charsAtLineEnd))
					{
						/** Si la línea entera pertenece a la cabecera **/
						charTotal = charsAtLineEnd + 1;

						cabeceraInd++;
						/** sumamos 1 al final, por el salto de linea, que se cuenta como carácter **/
					}
					else if (finCabecera)
					{
						/** Estamos fuera de la cabecera, por lo que todo sería contenido **/
						lines.add(cadena);
					}
				}

				int indUltimaLlave = filaFinDoc(lines);

				/** Añadimos un salto de página **/
	  	        if(i>0)
	  	        {
	  	        	outputStream.println(newPageLine);
	  	        }
				for (int j=0;j<=indUltimaLlave; j++)
				{
					outputStream.println(lines.get(j));
				}
			}

		}
		catch (FileNotFoundException fnf)
		{
			Utiles.logError.errorLog(AbstractMgr.class, "-- File: " + fileName + " not found. "+fnf,fnf);
		}
		catch (Exception e)
		{
			Utiles.logError.errorLog(AbstractMgr.class, e.getMessage(), e);
		}
		finally
		{
			if (file != null)
			{
				try
				{
					file.close();
		        }
				catch (IOException e)
				{
					Utiles.logError.errorLog(AbstractMgr.class, e.getMessage(), e);
		        }
			}
		}
	}


	/**
	 * Método que transforma un fichero RTF en String
	 * @param rtfFile
	 * @return
	 */
	private static String rtfToString(BufferedReader rtfFile){

		StringBuilder str1 = new StringBuilder("");
		String readLine = "";

		try{
			//Pasamos el contenido del fichero a un unico String
			while ((readLine = rtfFile.readLine()) != null){
				str1.append(readLine);
			}

			return str1.toString();

		}catch(Exception e){
			return "";
		}
	}
}
