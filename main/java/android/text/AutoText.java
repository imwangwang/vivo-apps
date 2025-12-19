package android.text;

import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.provider.UserDictionary;
import android.view.View;
import com.android.internal.R;
import com.android.internal.util.XmlUtils;
import java.io.IOException;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes4.dex */
public class AutoText {
    private static final int DEFAULT = 14337;
    private static final int INCREMENT = 1024;
    private static final int RIGHT = 9300;
    private static final int TRIE_C = 0;
    private static final int TRIE_CHILD = 2;
    private static final int TRIE_NEXT = 3;
    private static final char TRIE_NULL = 65535;
    private static final int TRIE_OFF = 1;
    private static final int TRIE_ROOT = 0;
    private static final int TRIE_SIZEOF = 4;
    private static AutoText sInstance = new AutoText(Resources.getSystem());
    private static Object sLock = new Object();
    private Locale mLocale;
    private int mSize;
    private String mText;
    private char[] mTrie;
    private char mTrieUsed;

    private AutoText(Resources resources) throws Resources.NotFoundException {
        this.mLocale = resources.getConfiguration().locale;
        init(resources);
    }

    private static AutoText getInstance(View view) {
        AutoText instance;
        Resources res = view.getContext().getResources();
        Locale locale = res.getConfiguration().locale;
        synchronized (sLock) {
            instance = sInstance;
            if (!locale.equals(instance.mLocale)) {
                instance = new AutoText(res);
                sInstance = instance;
            }
        }
        return instance;
    }

    public static String get(CharSequence src, int start, int end, View view) {
        return getInstance(view).lookup(src, start, end);
    }

    public static int getSize(View view) {
        return getInstance(view).getSize();
    }

    private int getSize() {
        return this.mSize;
    }

    private String lookup(CharSequence src, int start, int end) {
        char c = this.mTrie[0];
        for (int i = start; i < end; i++) {
            char c2 = src.charAt(i);
            while (true) {
                if (c == 65535) {
                    break;
                }
                if (c2 != this.mTrie[c + 0]) {
                    c = this.mTrie[c + 3];
                } else {
                    if (i == end - 1 && this.mTrie[c + 1] != 65535) {
                        char c3 = this.mTrie[c + 1];
                        int len = this.mText.charAt(c3);
                        return this.mText.substring(c3 + 1, c3 + 1 + len);
                    }
                    c = this.mTrie[c + 2];
                }
            }
            if (c == 65535) {
                return null;
            }
        }
        return null;
    }

    private void init(Resources r) throws Resources.NotFoundException {
        char off;
        XmlResourceParser parser = r.getXml(R.xml.autotext);
        StringBuilder right = new StringBuilder(RIGHT);
        this.mTrie = new char[14337];
        this.mTrie[0] = TRIE_NULL;
        this.mTrieUsed = (char) 1;
        try {
            try {
                XmlUtils.beginDocument(parser, "words");
                while (true) {
                    XmlUtils.nextElement(parser);
                    String element = parser.getName();
                    if (element == null || !element.equals(UserDictionary.Words.WORD)) {
                        break;
                    }
                    String src = parser.getAttributeValue(null, "src");
                    if (parser.next() == 4) {
                        String dest = parser.getText();
                        if (dest.equals("")) {
                            off = 0;
                        } else {
                            off = (char) right.length();
                            right.append((char) dest.length());
                            right.append(dest);
                        }
                        add(src, off);
                    }
                }
                r.flushLayoutCache();
                parser.close();
                this.mText = right.toString();
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (XmlPullParserException e2) {
                throw new RuntimeException(e2);
            }
        } catch (Throwable th) {
            parser.close();
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0046, code lost:
    
        if (r4 != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0048, code lost:
    
        r5 = newTrieNode();
        r9.mTrie[r1] = r5;
        r9.mTrie[r9.mTrie[r1] + 0] = r3;
        r9.mTrie[r9.mTrie[r1] + 1] = android.text.AutoText.TRIE_NULL;
        r9.mTrie[r9.mTrie[r1] + 3] = android.text.AutoText.TRIE_NULL;
        r9.mTrie[r9.mTrie[r1] + 2] = android.text.AutoText.TRIE_NULL;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x007a, code lost:
    
        if (r2 != (r0 - 1)) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x007c, code lost:
    
        r9.mTrie[r9.mTrie[r1] + 1] = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0086, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0087, code lost:
    
        r1 = r9.mTrie[r1] + 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x008e, code lost:
    
        r2 = r2 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void add(java.lang.String r10, char r11) {
        /*
            r9 = this;
            int r0 = r10.length()
            r1 = 0
            int r2 = r9.mSize
            int r2 = r2 + 1
            r9.mSize = r2
            r2 = 0
        Lc:
            if (r2 >= r0) goto L92
            char r3 = r10.charAt(r2)
            r4 = 0
        L13:
            char[] r5 = r9.mTrie
            char r5 = r5[r1]
            r6 = 65535(0xffff, float:9.1834E-41)
            if (r5 == r6) goto L46
            char[] r5 = r9.mTrie
            char[] r7 = r9.mTrie
            char r7 = r7[r1]
            int r7 = r7 + 0
            char r5 = r5[r7]
            if (r3 != r5) goto L3f
            int r5 = r0 + (-1)
            if (r2 != r5) goto L37
            char[] r5 = r9.mTrie
            char[] r6 = r9.mTrie
            char r6 = r6[r1]
            int r6 = r6 + 1
            r5[r6] = r11
            return
        L37:
            char[] r5 = r9.mTrie
            char r5 = r5[r1]
            int r1 = r5 + 2
            r4 = 1
            goto L46
        L3f:
            char[] r5 = r9.mTrie
            char r5 = r5[r1]
            int r1 = r5 + 3
            goto L13
        L46:
            if (r4 != 0) goto L8e
            char r5 = r9.newTrieNode()
            char[] r7 = r9.mTrie
            r7[r1] = r5
            char[] r7 = r9.mTrie
            char[] r8 = r9.mTrie
            char r8 = r8[r1]
            int r8 = r8 + 0
            r7[r8] = r3
            char[] r7 = r9.mTrie
            char[] r8 = r9.mTrie
            char r8 = r8[r1]
            int r8 = r8 + 1
            r7[r8] = r6
            char[] r7 = r9.mTrie
            char[] r8 = r9.mTrie
            char r8 = r8[r1]
            int r8 = r8 + 3
            r7[r8] = r6
            char[] r7 = r9.mTrie
            char[] r8 = r9.mTrie
            char r8 = r8[r1]
            int r8 = r8 + 2
            r7[r8] = r6
            int r6 = r0 + (-1)
            if (r2 != r6) goto L87
            char[] r6 = r9.mTrie
            char[] r7 = r9.mTrie
            char r7 = r7[r1]
            int r7 = r7 + 1
            r6[r7] = r11
            return
        L87:
            char[] r6 = r9.mTrie
            char r6 = r6[r1]
            int r6 = r6 + 2
            r1 = r6
        L8e:
            int r2 = r2 + 1
            goto Lc
        L92:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.text.AutoText.add(java.lang.String, char):void");
    }

    private char newTrieNode() {
        if (this.mTrieUsed + 4 > this.mTrie.length) {
            char[] copy = new char[this.mTrie.length + 1024];
            System.arraycopy(this.mTrie, 0, copy, 0, this.mTrie.length);
            this.mTrie = copy;
        }
        char ret = this.mTrieUsed;
        this.mTrieUsed = (char) (this.mTrieUsed + 4);
        return ret;
    }
}
