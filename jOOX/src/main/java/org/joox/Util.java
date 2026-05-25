/*
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.joox;

import static java.util.Arrays.asList;
import static org.joox.JOOX.$;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import javax.xml.namespace.NamespaceContext;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathFunctionResolver;
import org.w3c.dom.Document;
import org.w3c.dom.DocumentFragment;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

/**
 * DOM utilities
 *
 * @author Lukas Eder
 */
class Util {

    /**
     * A flag indicating whether xalan extensions have been loaded
     */
    private static volatile boolean xalanExtensionLoaded = false;

    /**
     * The xalan extensions {@link NamespaceContext} if available
     */
    private static NamespaceContext xalanNamespaceContext;

    /**
     * The xalan extensions {@link XPathFunctionResolver} if available
     */
    private static XPathFunctionResolver xalanFunctionResolver;

    /**
     * A pattern for the dd.mm.yyyy format
     */
    private static final Pattern PATTERN_DD_MM_YYYY = Pattern.compile("^(\\d{2})[-\\./](\\d{2})[-\\./](\\d{4})(?:\\s(\\d{2})(?:[-\\./:](\\d{2})(?:[-\\./:](\\d{2})(?:\\.(\\d+))?)?)?)?$");

    /**
     * A pattern for various yyyy-mm-dd formats
     */
    private static final Pattern PATTERN_YYYY_MM_DD = Pattern.compile("^(\\d{4})(?:[-\\./](\\d{2})(?:[-\\./](\\d{2})(?:(?:[\\sT]|'T')(\\d{2})(?:[-\\./:](\\d{2})(?:[-\\./:](\\d{2})(?:\\.(\\d+))?)?)?)?)?)?$");

    /**
     * Create some content in the context of a given document.
     *
     * @return <ul>
     *         <li>A {@link DocumentFragment} if <code>text</code> is
     *         well-formed.</li>
     *         <li><code>null</code>, if <code>text</code> is plain text or not
     *         well formed</li>
     *         </ul>
     */
    static final DocumentFragment createContent(Document doc, String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create some content in the context of a given document for use as root node.
     *
     * @return <ul>
     *         <li>A {@link DocumentFragment} if <code>text</code> is
     *         well-formed.</li>
     *         <li><code>null</code>, if <code>text</code> is plain text or not
     *         well formed</li>
     *         </ul>
     */
    static final DocumentFragment createContent(Document doc, String text, boolean rootNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get an attribute value if it exists, or <code>null</code>
     */
    static final String attr(Element element, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get an attribute value if it exists, or <code>null</code>
     */
    static final String attr(Element element, String name, boolean ignoreNamespace) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Make a list of elements available in a document.
     * <ul>
     * <li>Any element that is already in the document will be detached from its
     * parent</li>
     * <li>Any element that is not already in the document will be deep-imported
     * </li>
     * </ul>
     *
     * @param document The document to import elements into
     * @param elements The elements that are made available to a document.
     * @return Elements that are all in the supplied document, but detached.
     */
    static final List<Element> importOrDetach(Document document, Element... elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Transform an {@link Match}[] into an {@link Element}[], removing duplicates.
     */
    static final Element[] elements(Match... content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Transform an {@link Element} into a <code>String</code>.
     */
    static final String toString(Element element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check whether there are any element nodes in a {@link NodeList}
     */
    static final boolean textNodesOnly(NodeList list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return an XPath expression describing an element
     */
    static final String xpath(Element element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return an path expression describing an element
     */
    static final String path(Element element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Find the index among siblings of the same tag name
     */
    private static final int siblingIndex(Element element) {
        // The document element has index 0
        if (element.getParentNode() == element.getOwnerDocument())
            return 0;
        else
            // All other elements are compared with siblings with the same name
            // TODO: How to deal with namespaces here? Omit or keep?
            return $(element).parent().children(JOOX.tag(element.getTagName(), false)).get().indexOf(element);
    }

    /**
     * Create a context object
     */
    static final Context context(Element match, int matchIndex, int matchSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a context object
     */
    static final Context context(Element match, int matchIndex, int matchSize, Element element, int elementIndex, int elementSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return <code>string</code> or <code>""</code> if <code>string</code> is
     * <code>null</code>
     */
    static final String nonNull(String string) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Split a string into values
     */
    static final List<String> split(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The states in the state machine for splitting strings into lists
     */
    static enum SplitState {

        /**
         * This is the initial state before a new word
         */
        NEW,
        /**
         * Like {@link #NEW}, but there will be at least one word. This is
         * useful for trailing empty strings when content ends with
         * <code>','</code> or <code>';'</code>
         */
        NEW_WITH_AT_LEAST_ONE_WORD,
        /**
         * The state within a word delimited by <code>'"'</code>
         */
        DELIMITED,
        /**
         * The state not within a word delimited by <code>'"'</code>
         */
        NON_DELIMITED
    }

    /**
     * Make a given {@link XPath} object "xalan-extension aware", if Xalan is on
     * the classpath.
     */
    @SuppressWarnings("deprecation")
    static final void xalanExtensionAware(XPath xpath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parse any date format
     */
    static final java.util.Date parseDate(String formatted) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final Date getDate(int year, int month, int day, int hour, int minute, int second, int millisecond) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(0);
        calendar.set(year, month - 1, day, hour, minute, second);
        calendar.set(Calendar.MILLISECOND, millisecond);
        return calendar.getTime();
    }

    static final String defaultIfEmpty(String string, String defaultString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final String getNamespace(String tagName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final String stripNamespace(String tagName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
