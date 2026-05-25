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

import static org.w3c.dom.Node.CDATA_SECTION_NODE;
import static org.w3c.dom.Node.TEXT_NODE;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringWriter;
import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.URI;
import java.net.URL;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Pattern;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Result;
import javax.xml.transform.dom.DOMResult;
import org.w3c.dom.Document;
import org.w3c.dom.DocumentFragment;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import jakarta.xml.bind.DataBindingException;
import jakarta.xml.bind.JAXB;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;

/**
 * @author Lukas Eder
 */
public final class JOOX {

    // ---------------------------------------------------------------------
    // $ wrapper methods
    // ---------------------------------------------------------------------
    /**
     * Wrap a new empty document
     */
    public static Match $() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Wrap a JAXB-marshallable element in a jOOX {@link Match} element set
     *
     * @see #content(Object)
     * @see Match#content(Object)
     */
    public static Match $(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a new DOM element in an independent document
     */
    public static Match $(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a new DOM element in an independent document
     */
    public static Match $(String name, String content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a new DOM element in an independent document
     * <p>
     * The added content is cloned into the new document
     */
    public static Match $(String name, Element... content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a new DOM element in an independent document
     * <p>
     * The added content is cloned into the new document
     */
    public static Match $(String name, Match... content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Wrap a DOM document in a jOOX {@link Match} element set
     */
    public static Match $(Document document) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Wrap a DOM element in a jOOX {@link Match} element set
     */
    public static Match $(Element element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Wrap a DOM {@link Node} in a jOOX {@link Match} element set
     * <p>
     * Supported node types are
     * <ul>
     * <li> {@link Document} : see {@link #$(Document)}</li>
     * <li> {@link Element} : see {@link #$(Element)}</li>
     * </ul>
     * If the supplied Node is of any other type, then an empty Match is created
     */
    public static Match $(Node node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Wrap a DOM {@link NodeList} in a jOOX {@link Match} element set
     * <p>
     * If the supplied NodeList is empty or null, then an empty Match is created
     */
    public static Match $(NodeList list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Convenience method for calling <code>$(context.element())</code>
     */
    public static Match $(Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Convenience method for calling <code>$(match)</code>
     */
    public static Match $(Match match) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Convenience method for calling <code>$(url.openStream())</code>
     */
    public static Match $(URL url) throws SAXException, IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Convenience method for calling <code>$(new File(uri))</code>
     */
    public static Match $(URI uri) throws SAXException, IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Read a DOM document from a file into a {@link Match} element set
     *
     * @throws IOException
     * @throws SAXException
     */
    public static Match $(File file) throws SAXException, IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Read a DOM document from a file into a {@link Match} element set
     *
     * @throws IOException
     * @throws SAXException
     */
    public static Match $(Path path) throws SAXException, IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Read a DOM document from a stream into a {@link Match} element set
     *
     * @throws IOException
     * @throws SAXException
     */
    public static Match $(InputStream stream) throws SAXException, IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Read a DOM document from a reader into a {@link Match} element set
     *
     * @throws IOException
     * @throws SAXException
     */
    public static Match $(Reader reader) throws SAXException, IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Read a DOM document from a file into a {@link Match} element set
     *
     * @throws IOException
     * @throws SAXException
     */
    public static Match $(InputSource source) throws SAXException, IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ---------------------------------------------------------------------
    // Filter factories
    // ---------------------------------------------------------------------
    /**
     * A filter that always returns false
     */
    public static FastFilter none() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A filter that always returns true
     */
    public static FastFilter all() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A filter that returns true on all even iteration indexes (starting with
     * 0!)
     */
    public static FastFilter even() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A filter that returns true on all odd iteration indexes (starting with
     * 0!)
     */
    public static FastFilter odd() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A filter that returns true on leaf elements
     */
    public static FastFilter leaf() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A filter that returns true on elements at given iteration indexes
     */
    public static FastFilter at(final int... indexes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A filter that returns all elements matched by a given selector.
     * <p>
     * In most cases, this is the same as calling {@link #tag(String)}. In
     * {@link Match#find(String)}, the following CSS-style selector syntax
     * elements are also supported:
     * <table border="1">
     * <tr>
     * <th>Selector pattern</th>
     * <th>meaning</th>
     * </tr>
     * <tr>
     * <td>*</td>
     * <td>any element</td>
     * </tr>
     * <tr>
     * <td>E</td>
     * <td>an element of type E</td>
     * </tr>
     * <tr>
     * <td>E[foo]</td>
     * <td>an E element with a "foo" attribute</td>
     * </tr>
     * <tr>
     * <td>E[foo="bar"]</td>
     * <td>an E element whose "foo" attribute value is exactly equal to "bar"</td>
     * </tr>
     * <tr>
     * <td>E[foo~="bar"]</td>
     * <td>an E element whose "foo" attribute value is a list of
     * whitespace-separated values, one of which is exactly equal to "bar"</td>
     * </tr>
     * <tr>
     * <td>E[foo^="bar"]</td>
     * <td>an E element whose "foo" attribute value begins exactly with the
     * string "bar"</td>
     * </tr>
     * <tr>
     * <td>E[foo$="bar"]</td>
     * <td>an E element whose "foo" attribute value ends exactly with the string
     * "bar"</td>
     * </tr>
     * <tr>
     * <td>E[foo*="bar"]</td>
     * <td>an E element whose "foo" attribute value contains the substring "bar"
     * </td>
     * </tr>
     * <tr>
     * <td>E[foo|="en"]</td>
     * <td>an E element whose "foo" attribute has a hyphen-separated list of
     * values beginning (from the left) with "en"</td>
     * </tr>
     * <tr>
     * <td>E:root</td>
     * <td>an E element, root of the document</td>
     * </tr>
     * <tr>
     * <td>E:first-child</td>
     * <td>an E element, first child of its parent</td>
     * </tr>
     * <tr>
     * <td>E:last-child</td>
     * <td>an E element, last child of its parent</td>
     * </tr>
     * <tr>
     * <td>E:only-child</td>
     * <td>an E element, only child of its parent</td>
     * </tr>
     * <tr>
     * <td>E:empty</td>
     * <td>an E element that has no children (including text nodes)</td>
     * </tr>
     * <tr>
     * <td>E#myid</td>
     * <td>an E element with ID equal to "myid".</td>
     * </tr>
     * <tr>
     * <td>E F</td>
     * <td>an F element descendant of an E element</td>
     * </tr>
     * <tr>
     * <td>E > F</td>
     * <td>an F element child of an E element</td>
     * </tr>
     * <tr>
     * <td>E + F</td>
     * <td>an F element immediately preceded by an E element</td>
     * </tr>
     * <tr>
     * <td>E ~ F</td>
     * <td>an F element preceded by an E element</td>
     * </tr>
     * </table>
     * <p>
     * Note that due to the presence of pseudo selectors, such as
     * <code>:root</code>, <code>:empty</code>, etc, namespaces are not
     * supported in selectors. Use jOOX's XPath functionality provided in
     * {@link Match#xpath(String)} along with
     * {@link Match#namespaces(java.util.Map)} if your XML document contains
     * namespaces
     *
     * @see <a
     *      href="http://www.w3.org/TR/selectors/#selectors">http://www.w3.org/TR/selectors/#selectors</a>
     */
    public static Filter selector(final String selector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A filter that returns all elements with a given tag name
     * <p>
     * This is the same as calling <code>tag(tagName, true)</code>
     *
     * @see #tag(String, boolean)
     */
    public static FastFilter tag(final String tagName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A filter that returns all elements with a given tag name
     * <p>
     * This method allows for specifying whether namespace prefixes should be
     * ignored. This is particularly useful in DOM Level 1 documents, which are
     * namespace-unaware. In those methods
     * {@link Document#getElementsByTagNameNS(String, String)} will not work, as
     * elements do not contain any <code>localName</code>.
     *
     * @param tagName The tag name to match. Use <strong>*</strong> as a special
     *            tag name to match all tag names
     * @param ignoreNamespace Whether namespace prefixes can be ignored. When
     *            set to <code>true</code>, then the namespace prefix is
     *            ignored. When set to <code>false</code>, then
     *            <code>tagName</code> must include the actual namespace prefix.
     */
    public static FastFilter tag(final String tagName, final boolean ignoreNamespace) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A filter that returns all elements with a given namespace prefix
     * <p>
     * <code>null</code> and the empty string are treated equally to indicate
     * that no namespace prefix should be present.
     */
    public static FastFilter namespacePrefix(final String namespacePrefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A filter that returns all elements with a given namespace URI
     * <p>
     * <code>null</code> and the empty string are treated equally to indicate
     * that no namespace URI should be present.
     * <p>
     * This only works if the underlying document is namespace-aware
     */
    public static FastFilter namespaceURI(final String namespaceURI) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A filter that returns all elements whose text content matches a given
     * regex
     *
     * @see Pattern#matches(String, CharSequence)
     */
    public static FastFilter matchText(final String regex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A filter that returns all elements whose text content matches a given
     * regex
     *
     * @see Pattern#matches(String, CharSequence)
     */
    public static FastFilter matchAttr(final String name, final String valueRegex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A filter that returns all elements whose tag name matches a given regex
     * <p>
     * This is the same as calling <code>matchTag(regex, true)</code>
     *
     * @see Pattern#matches(String, CharSequence)
     */
    public static FastFilter matchTag(final String regex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A filter that returns all elements whose tag name matches a given regex
     * <p>
     * This method allows for specifying whether namespace prefixes should be
     * ignored. This is particularly useful in DOM Level 1 documents, which are
     * namespace-unaware. In those methods
     * {@link Document#getElementsByTagNameNS(String, String)} will not work, as
     * elements do not contain any <code>localName</code>.
     *
     * @param regex The regular expression to use for matching tag names.
     * @param ignoreNamespace Whether namespace prefixes can be ignored. When
     *            set to <code>true</code>, then the namespace prefix is
     *            ignored. When set to <code>false</code>, then
     *            <code>regex</code> must also match potential namespace
     *            prefixes.
     * @see Pattern#matches(String, CharSequence)
     */
    public static FastFilter matchTag(final String regex, final boolean ignoreNamespace) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A filter that returns all elements with a given attribute
     */
    public static FastFilter attr(final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A filter that returns all elements with a given attribute being set to a
     * given value
     */
    public static FastFilter attr(final String name, final String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A filter that returns all elements with a given attribute being set to a
     * given value
     */
    public static FastFilter attr(final String name, final String... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Combine filters
     */
    public static Filter and(final Filter... filters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Combine filters
     */
    public static Filter or(final Filter... filters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Inverse a filter
     */
    public static Filter not(final Filter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a filter matching id attributes
     */
    public static FastFilter ids(String... ids) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ---------------------------------------------------------------------
    // Content factories
    // ---------------------------------------------------------------------
    /**
     * Get a constant content that returns the same <code>value</code> for all
     * elements.
     */
    public static Content content(final String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get a constant content that returns a marshalled, JAXB-annotated
     * <code>value</code> for all elements.
     *
     * @see #$(Object)
     * @see Match#content(Object)
     */
    public static Content content(final Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ---------------------------------------------------------------------
    // Mapper factories
    // ---------------------------------------------------------------------
    /**
     * Create a mapper that returns all <code>id</code> attributes
     */
    public static Mapper<String> ids() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a mapper that returns all attributes with a given name
     */
    public static Mapper<String> attrs(final String attributeName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a mapper that returns all paths to given elements
     */
    public static Mapper<String> paths() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ---------------------------------------------------------------------
    // API utilities
    // ---------------------------------------------------------------------
    /**
     * Chain several instances of {@link Each} into a single one.
     * <p>
     * The resulting chained <code>Each</code> produces a new <code>Each</code>
     * that can be used in the {@link Match#each(Each)} method. I.e. every node
     * in a set of matched nodes will be passed to every chained
     * <code>Each</code>, sequentially.
     */
    public static Each chain(final Each... each) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Chain several instances of {@link Each} into a single one.
     * <p>
     * The resulting chained <code>Each</code> produces a new <code>Each</code>
     * that can be used in the {@link Match#each(Each)} method. I.e. every node
     * in a set of matched nodes will be passed to every chained
     * <code>Each</code>, sequentially.
     */
    public static Each chain(final Iterable<? extends Each> each) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ---------------------------------------------------------------------
    // DOM utilities
    // ---------------------------------------------------------------------
    /**
     * Wrap a {@link NodeList} into an {@link Iterable}
     */
    public static Iterable<Element> iterable(NodeList elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Wrap a {@link NodeList} into an {@link Iterator}
     */
    public static Iterator<Element> iterator(NodeList elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Wrap a {@link NodeList} into an {@link List}
     */
    public static List<Element> list(NodeList elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get a namespace-aware document builder
     */
    public static DocumentBuilder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ---------------------------------------------------------------------
    // Other utilities
    // ---------------------------------------------------------------------
    private static final Set<String> TRUE_VALUES;

    private static final Set<String> FALSE_VALUES;

    static {
        TRUE_VALUES = new HashSet<>();
        FALSE_VALUES = new HashSet<>();
        TRUE_VALUES.add("1");
        TRUE_VALUES.add("y");
        TRUE_VALUES.add("yes");
        TRUE_VALUES.add("true");
        TRUE_VALUES.add("on");
        TRUE_VALUES.add("enabled");
        FALSE_VALUES.add("0");
        FALSE_VALUES.add("n");
        FALSE_VALUES.add("no");
        FALSE_VALUES.add("false");
        FALSE_VALUES.add("off");
        FALSE_VALUES.add("disabled");
    }

    /**
     * Convert a string value to any of these types:
     * <ul>
     * <li> {@link String}: The conversion has no effect</li>
     * <li> {@link Byte}: Numeric conversion. NaN will return null</li>
     * <li> {@link Short}: Numeric conversion. NaN will return null</li>
     * <li> {@link Integer}: Numeric conversion. NaN will return null</li>
     * <li> {@link Long}: Numeric conversion. NaN will return null</li>
     * <li> {@link Float}: Numeric conversion. NaN will return null</li>
     * <li> {@link Double}: Numeric conversion. NaN will return null</li>
     * <li> {@link BigDecimal}: Numeric conversion. NaN will return null</li>
     * <li> {@link BigInteger}: Numeric conversion. NaN will return null</li>
     * <li> {@link Boolean}: Boolean conversion. Boolean values for
     * <code>true</code> are any of these case-insensitive strings:
     * <ul>
     * <li><code>1</code></li>
     * <li><code>y</code></li>
     * <li><code>yes</code></li>
     * <li><code>true</code></li>
     * <li><code>on</code></li>
     * <li><code>enabled</code></li>
     * </ul>
     * Boolean values for <code>false</code> are any of these case-insensitive
     * strings:
     * <ul>
     * <li><code>0</code></li>
     * <li><code>n</code></li>
     * <li><code>no</code></li>
     * <li><code>false</code></li>
     * <li><code>off</code></li>
     * <li><code>disabled</code></li>
     * </ul>
     * </li>
     * <li>Primitive types: Numeric or boolean conversion, except that
     * <code>null</code> and illegal values will result in <code>0</code> or
     * <code>false</code></li>
     * <li> {@link java.util.Date}: Datetime conversion.</li>
     * <li> {@link java.util.Calendar}: Datetime conversion.</li>
     * <li> {@link java.util.GregorianCalendar}: Datetime conversion.</li>
     * <li> {@link java.sql.Timestamp}: Datetime conversion. Possible patterns
     * for datetime conversion are
     * <ul>
     * <li><code>yyyy</code>: Only the year is parsed</li>
     * <li><code>yyyy[-/]MM</code>: Year and month are parsed. Separator
     * characters are optional</li>
     * <li><code>yyyy[-/]MM[-/]dd</code>: Date is parsed. Separator characters
     * are optional</li>
     * <li><code>dd[-/.]MM[-/.]yyyy</code>: Date is parsed. Separator characters
     * are mandatory</li>
     * <li><code>yyyy[-/]MM[-/]dd[T ]HH</code>: Date and hour are parsed.
     * Separator characters are optional</li>
     * <li><code>yyyy[-/]MM[-/]dd[T ]HH[:]mm</code>: Date and time are parsed.
     * Separator characters are optional</li>
     * <li><code>yyyy[-/]MM[-/]dd[T ]HH[:]mm[:]ss</code>: Date and time are
     * parsed. Separator characters are optional</li>
     * <li><code>yyyy[-/]MM[-/]dd[T ]HH[:]mm[:]ss.SSS</code>: Date and time are
     * parsed. Separator characters are optional</li>
     * </ul>
     * </li>
     * <li> {@link java.sql.Date}: Date conversion. Possible patterns for date
     * conversion are
     * <ul>
     * <li><code>yyyy</code>: Only the year is parsed</li>
     * <li><code>yyyy[-/]MM</code>: Year and month are parsed. Separator
     * characters are optional</li>
     * <li><code>yyyy[-/]MM[-/]dd</code>: Date is parsed. Separator characters
     * are optional</li>
     * <li><code>dd[-/.]MM[-/.]yyyy</code>: Date is parsed. Separator characters
     * are mandatory</li>
     * </ul>
     * </li>
     * <li> {@link java.sql.Time}: Time conversion. Possible patterns for time
     * conversion are
     * <ul>
     * <li><code>HH</code>: Hour is parsed. Separator characters are optional</li>
     * <li><code>HH[:]mm</code>: Hour and minute are parsed. Separator
     * characters are optional</li>
     * <li><code>HH[:]mm[:]ss</code>: Time is parsed. Separator characters are
     * optional</li>
     * </ul>
     * </li>
     * <li>Any of the above as array. Arrays of any type are split by any
     * whitespace character, comma or semi-colon. String literals may be
     * delimited by quotes as well.</li>
     * </ul>
     * <p>
     * All other values evaluate to <code>null</code>
     */
    @SuppressWarnings("unchecked")
    public static <T> T convert(String value, Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Convert several values
     *
     * @see #convert(String, Class)
     */
    public static <T> List<T> convert(List<String> values, Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ---------------------------------------------------------------------
    // Static utilities
    // ---------------------------------------------------------------------
    private static final FastFilter NONE = context -> false;

    private static final FastFilter ALL = context -> true;

    private static final FastFilter EVEN = context -> context.elementIndex() % 2 == 0;

    private static final FastFilter ODD = context -> context.elementIndex() % 2 != 0;

    private static final FastFilter LEAF = context -> {
        NodeList children = context.element().getChildNodes();
        for (int i = 0; ; i++) {
            Node item = children.item(i);
            if (item == null)
                return true;
            else if (item.getNodeType() == Node.ELEMENT_NODE)
                return false;
        }
    };
}
