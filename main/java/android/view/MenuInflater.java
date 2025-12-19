package android.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.BlendMode;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.MenuItem;
import com.android.internal.R;
import com.android.internal.view.menu.MenuItemImpl;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes4.dex */
public class MenuInflater {
    private static final String LOG_TAG = "MenuInflater";
    private static final int NO_ID = 0;
    private static final String XML_GROUP = "group";
    private static final String XML_ITEM = "item";
    private static final String XML_MENU = "menu";
    private final Object[] mActionProviderConstructorArguments;
    private final Object[] mActionViewConstructorArguments;
    private Context mContext;
    private Object mRealOwner;
    private static final Class<?>[] ACTION_VIEW_CONSTRUCTOR_SIGNATURE = {Context.class};
    private static final Class<?>[] ACTION_PROVIDER_CONSTRUCTOR_SIGNATURE = ACTION_VIEW_CONSTRUCTOR_SIGNATURE;

    public MenuInflater(Context context) {
        this.mContext = context;
        this.mActionViewConstructorArguments = new Object[]{context};
        this.mActionProviderConstructorArguments = this.mActionViewConstructorArguments;
    }

    public MenuInflater(Context context, Object realOwner) {
        this.mContext = context;
        this.mRealOwner = realOwner;
        this.mActionViewConstructorArguments = new Object[]{context};
        this.mActionProviderConstructorArguments = this.mActionViewConstructorArguments;
    }

    public void inflate(int menuRes, Menu menu) {
        XmlResourceParser parser = null;
        try {
            try {
                parser = this.mContext.getResources().getLayout(menuRes);
                AttributeSet attrs = Xml.asAttributeSet(parser);
                parseMenu(parser, attrs, menu);
            } catch (IOException e) {
                throw new InflateException("Error inflating menu XML", e);
            } catch (XmlPullParserException e2) {
                throw new InflateException("Error inflating menu XML", e2);
            }
        } finally {
            if (parser != null) {
                parser.close();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0070, code lost:
    
        if (r0.hasAddedItem() != false) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0076, code lost:
    
        if (r0.itemActionProvider == null) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0080, code lost:
    
        if (r0.itemActionProvider.hasSubMenu() == false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0082, code lost:
    
        registerMenu(r0.addSubMenuItem(), r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x008a, code lost:
    
        registerMenu(r0.addItem(), r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0096, code lost:
    
        if (r8.equals(android.view.MenuInflater.XML_MENU) == false) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0098, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x009a, code lost:
    
        if (r2 == false) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x009d, code lost:
    
        r8 = r11.getName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x00a5, code lost:
    
        if (r8.equals(android.view.MenuInflater.XML_GROUP) == false) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x00a7, code lost:
    
        r0.readGroup(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x00af, code lost:
    
        if (r8.equals("item") == false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x00b1, code lost:
    
        r0.readItem(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x00b9, code lost:
    
        if (r8.equals(android.view.MenuInflater.XML_MENU) == false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x00bb, code lost:
    
        r6 = r0.addSubMenuItem();
        registerMenu(r6, r12);
        parseMenu(r11, r12, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x00c6, code lost:
    
        r2 = true;
        r3 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x00d0, code lost:
    
        throw new java.lang.RuntimeException("Unexpected end of document");
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x00d1, code lost:
    
        r1 = r11.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x00d7, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x003f, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0040, code lost:
    
        if (r4 != false) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0046, code lost:
    
        switch(r1) {
            case 1: goto L130;
            case 2: goto L110;
            case 3: goto L89;
            default: goto L142;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x004b, code lost:
    
        r8 = r11.getName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x004f, code lost:
    
        if (r2 == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0055, code lost:
    
        if (r8.equals(r3) == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0057, code lost:
    
        r2 = false;
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x005f, code lost:
    
        if (r8.equals(android.view.MenuInflater.XML_GROUP) == false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0061, code lost:
    
        r0.resetGroup();
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x006a, code lost:
    
        if (r8.equals("item") == false) goto L107;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void parseMenu(org.xmlpull.v1.XmlPullParser r11, android.util.AttributeSet r12, android.view.Menu r13) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            r10 = this;
            android.view.MenuInflater$MenuState r0 = new android.view.MenuInflater$MenuState
            r0.<init>(r13)
            int r1 = r11.getEventType()
            r2 = 0
            r3 = 0
        Lb:
            r4 = 2
            java.lang.String r5 = "menu"
            if (r1 != r4) goto L38
            java.lang.String r4 = r11.getName()
            boolean r6 = r4.equals(r5)
            if (r6 == 0) goto L1f
            int r1 = r11.next()
            goto L3f
        L1f:
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "Expecting menu, got "
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r6 = r6.append(r4)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L38:
            int r1 = r11.next()
            r4 = 1
            if (r1 != r4) goto Lb
        L3f:
            r4 = 0
        L40:
            if (r4 != 0) goto Ld7
            java.lang.String r6 = "item"
            java.lang.String r7 = "group"
            switch(r1) {
                case 1: goto Lc9;
                case 2: goto L9a;
                case 3: goto L4b;
                default: goto L49;
            }
        L49:
            goto Ld1
        L4b:
            java.lang.String r8 = r11.getName()
            if (r2 == 0) goto L5b
            boolean r9 = r8.equals(r3)
            if (r9 == 0) goto L5b
            r2 = 0
            r3 = 0
            goto Ld1
        L5b:
            boolean r7 = r8.equals(r7)
            if (r7 == 0) goto L66
            r0.resetGroup()
            goto Ld1
        L66:
            boolean r6 = r8.equals(r6)
            if (r6 == 0) goto L92
            boolean r6 = r0.hasAddedItem()
            if (r6 != 0) goto Ld1
            android.view.ActionProvider r6 = android.view.MenuInflater.MenuState.m5300$$Nest$fgetitemActionProvider(r0)
            if (r6 == 0) goto L8a
            android.view.ActionProvider r6 = android.view.MenuInflater.MenuState.m5300$$Nest$fgetitemActionProvider(r0)
            boolean r6 = r6.hasSubMenu()
            if (r6 == 0) goto L8a
            android.view.SubMenu r6 = r0.addSubMenuItem()
            r10.registerMenu(r6, r12)
            goto Ld1
        L8a:
            android.view.MenuItem r6 = r0.addItem()
            r10.registerMenu(r6, r12)
            goto Ld1
        L92:
            boolean r6 = r8.equals(r5)
            if (r6 == 0) goto Ld1
            r4 = 1
            goto Ld1
        L9a:
            if (r2 == 0) goto L9d
            goto Ld1
        L9d:
            java.lang.String r8 = r11.getName()
            boolean r7 = r8.equals(r7)
            if (r7 == 0) goto Lab
            r0.readGroup(r12)
            goto Ld1
        Lab:
            boolean r6 = r8.equals(r6)
            if (r6 == 0) goto Lb5
            r0.readItem(r12)
            goto Ld1
        Lb5:
            boolean r6 = r8.equals(r5)
            if (r6 == 0) goto Lc6
            android.view.SubMenu r6 = r0.addSubMenuItem()
            r10.registerMenu(r6, r12)
            r10.parseMenu(r11, r12, r6)
            goto Ld1
        Lc6:
            r2 = 1
            r3 = r8
            goto Ld1
        Lc9:
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            java.lang.String r6 = "Unexpected end of document"
            r5.<init>(r6)
            throw r5
        Ld1:
            int r1 = r11.next()
            goto L40
        Ld7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.MenuInflater.parseMenu(org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.view.Menu):void");
    }

    private void registerMenu(MenuItem item, AttributeSet set) {
    }

    private void registerMenu(SubMenu subMenu, AttributeSet set) {
    }

    Context getContext() {
        return this.mContext;
    }

    private static class InflatedOnMenuItemClickListener implements MenuItem.OnMenuItemClickListener {
        private static final Class<?>[] PARAM_TYPES = {MenuItem.class};
        private Method mMethod;
        private Object mRealOwner;

        public InflatedOnMenuItemClickListener(Object realOwner, String methodName) {
            this.mRealOwner = realOwner;
            Class<?> c = realOwner.getClass();
            try {
                this.mMethod = c.getMethod(methodName, PARAM_TYPES);
            } catch (Exception e) {
                InflateException ex = new InflateException("Couldn't resolve menu item onClick handler " + methodName + " in class " + c.getName());
                ex.initCause(e);
                throw ex;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem item) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                if (this.mMethod.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.mMethod.invoke(this.mRealOwner, item)).booleanValue();
                }
                this.mMethod.invoke(this.mRealOwner, item);
                return true;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    public Object getRealOwner() {
        if (this.mRealOwner == null) {
            this.mRealOwner = findRealOwner(this.mContext);
        }
        return this.mRealOwner;
    }

    private Object findRealOwner(Object owner) {
        if (!(owner instanceof Activity) && (owner instanceof ContextWrapper)) {
            return findRealOwner(((ContextWrapper) owner).getBaseContext());
        }
        return owner;
    }

    private class MenuState {
        private static final int defaultGroupId = 0;
        private static final int defaultItemCategory = 0;
        private static final int defaultItemCheckable = 0;
        private static final boolean defaultItemChecked = false;
        private static final boolean defaultItemEnabled = true;
        private static final int defaultItemId = 0;
        private static final int defaultItemOrder = 0;
        private static final boolean defaultItemVisible = true;
        private int groupCategory;
        private int groupCheckable;
        private boolean groupEnabled;
        private int groupId;
        private int groupOrder;
        private boolean groupVisible;
        private ActionProvider itemActionProvider;
        private String itemActionProviderClassName;
        private String itemActionViewClassName;
        private int itemActionViewLayout;
        private boolean itemAdded;
        private int itemAlphabeticModifiers;
        private char itemAlphabeticShortcut;
        private int itemCategoryOrder;
        private int itemCheckable;
        private boolean itemChecked;
        private CharSequence itemContentDescription;
        private boolean itemEnabled;
        private int itemIconResId;
        private int itemId;
        private String itemListenerMethodName;
        private int itemNumericModifiers;
        private char itemNumericShortcut;
        private int itemShowAsAction;
        private CharSequence itemTitle;
        private CharSequence itemTitleCondensed;
        private CharSequence itemTooltipText;
        private boolean itemVisible;
        private Menu menu;
        private ColorStateList itemIconTintList = null;
        private BlendMode mItemIconBlendMode = null;

        public MenuState(Menu menu) {
            this.menu = menu;
            resetGroup();
        }

        public void resetGroup() {
            this.groupId = 0;
            this.groupCategory = 0;
            this.groupOrder = 0;
            this.groupCheckable = 0;
            this.groupVisible = true;
            this.groupEnabled = true;
        }

        public void readGroup(AttributeSet attrs) {
            TypedArray a = MenuInflater.this.mContext.obtainStyledAttributes(attrs, R.styleable.MenuGroup);
            this.groupId = a.getResourceId(1, 0);
            this.groupCategory = a.getInt(3, 0);
            this.groupOrder = a.getInt(4, 0);
            this.groupCheckable = a.getInt(5, 0);
            this.groupVisible = a.getBoolean(2, true);
            this.groupEnabled = a.getBoolean(0, true);
            a.recycle();
        }

        public void readItem(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = MenuInflater.this.mContext.obtainStyledAttributes(attributeSet, R.styleable.MenuItem);
            this.itemId = typedArrayObtainStyledAttributes.getResourceId(2, 0);
            this.itemCategoryOrder = ((-65536) & typedArrayObtainStyledAttributes.getInt(5, this.groupCategory)) | (65535 & typedArrayObtainStyledAttributes.getInt(6, this.groupOrder));
            this.itemTitle = typedArrayObtainStyledAttributes.getText(7);
            this.itemTitleCondensed = typedArrayObtainStyledAttributes.getText(8);
            this.itemIconResId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            if (typedArrayObtainStyledAttributes.hasValue(22)) {
                this.mItemIconBlendMode = Drawable.parseBlendMode(typedArrayObtainStyledAttributes.getInt(22, -1), this.mItemIconBlendMode);
            } else {
                this.mItemIconBlendMode = null;
            }
            if (typedArrayObtainStyledAttributes.hasValue(21)) {
                this.itemIconTintList = typedArrayObtainStyledAttributes.getColorStateList(21);
            } else {
                this.itemIconTintList = null;
            }
            this.itemAlphabeticShortcut = getShortcut(typedArrayObtainStyledAttributes.getString(9));
            this.itemAlphabeticModifiers = typedArrayObtainStyledAttributes.getInt(19, 4096);
            this.itemNumericShortcut = getShortcut(typedArrayObtainStyledAttributes.getString(10));
            this.itemNumericModifiers = typedArrayObtainStyledAttributes.getInt(20, 4096);
            if (typedArrayObtainStyledAttributes.hasValue(11)) {
                this.itemCheckable = typedArrayObtainStyledAttributes.getBoolean(11, false) ? 1 : 0;
            } else {
                this.itemCheckable = this.groupCheckable;
            }
            this.itemChecked = typedArrayObtainStyledAttributes.getBoolean(3, false);
            this.itemVisible = typedArrayObtainStyledAttributes.getBoolean(4, this.groupVisible);
            this.itemEnabled = typedArrayObtainStyledAttributes.getBoolean(1, this.groupEnabled);
            this.itemShowAsAction = typedArrayObtainStyledAttributes.getInt(14, -1);
            this.itemListenerMethodName = typedArrayObtainStyledAttributes.getString(12);
            this.itemActionViewLayout = typedArrayObtainStyledAttributes.getResourceId(15, 0);
            this.itemActionViewClassName = typedArrayObtainStyledAttributes.getString(16);
            this.itemActionProviderClassName = typedArrayObtainStyledAttributes.getString(17);
            boolean z = this.itemActionProviderClassName != null;
            if (z && this.itemActionViewLayout == 0 && this.itemActionViewClassName == null) {
                this.itemActionProvider = (ActionProvider) newInstance(this.itemActionProviderClassName, MenuInflater.ACTION_PROVIDER_CONSTRUCTOR_SIGNATURE, MenuInflater.this.mActionProviderConstructorArguments);
            } else {
                if (z) {
                    Log.w(MenuInflater.LOG_TAG, "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.itemActionProvider = null;
            }
            this.itemContentDescription = typedArrayObtainStyledAttributes.getText(13);
            this.itemTooltipText = typedArrayObtainStyledAttributes.getText(18);
            typedArrayObtainStyledAttributes.recycle();
            this.itemAdded = false;
        }

        private char getShortcut(String shortcutString) {
            if (shortcutString == null) {
                return (char) 0;
            }
            return shortcutString.charAt(0);
        }

        private void setItem(MenuItem item) {
            item.setChecked(this.itemChecked).setVisible(this.itemVisible).setEnabled(this.itemEnabled).setCheckable(this.itemCheckable >= 1).setTitleCondensed(this.itemTitleCondensed).setIcon(this.itemIconResId).setAlphabeticShortcut(this.itemAlphabeticShortcut, this.itemAlphabeticModifiers).setNumericShortcut(this.itemNumericShortcut, this.itemNumericModifiers);
            if (this.itemShowAsAction >= 0) {
                item.setShowAsAction(this.itemShowAsAction);
            }
            if (this.mItemIconBlendMode != null) {
                item.setIconTintBlendMode(this.mItemIconBlendMode);
            }
            if (this.itemIconTintList != null) {
                item.setIconTintList(this.itemIconTintList);
            }
            if (this.itemListenerMethodName != null) {
                if (MenuInflater.this.mContext.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                item.setOnMenuItemClickListener(new InflatedOnMenuItemClickListener(MenuInflater.this.getRealOwner(), this.itemListenerMethodName));
            }
            if (item instanceof MenuItemImpl) {
                MenuItemImpl impl = (MenuItemImpl) item;
                if (this.itemCheckable >= 2) {
                    impl.setExclusiveCheckable(true);
                }
            }
            boolean actionViewSpecified = false;
            if (this.itemActionViewClassName != null) {
                View actionView = (View) newInstance(this.itemActionViewClassName, MenuInflater.ACTION_VIEW_CONSTRUCTOR_SIGNATURE, MenuInflater.this.mActionViewConstructorArguments);
                item.setActionView(actionView);
                actionViewSpecified = true;
            }
            if (this.itemActionViewLayout > 0) {
                if (!actionViewSpecified) {
                    item.setActionView(this.itemActionViewLayout);
                } else {
                    Log.w(MenuInflater.LOG_TAG, "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                }
            }
            if (this.itemActionProvider != null) {
                item.setActionProvider(this.itemActionProvider);
            }
            item.setContentDescription(this.itemContentDescription);
            item.setTooltipText(this.itemTooltipText);
        }

        public MenuItem addItem() {
            this.itemAdded = true;
            MenuItem item = this.menu.add(this.groupId, this.itemId, this.itemCategoryOrder, this.itemTitle);
            setItem(item);
            return item;
        }

        public SubMenu addSubMenuItem() {
            this.itemAdded = true;
            SubMenu subMenu = this.menu.addSubMenu(this.groupId, this.itemId, this.itemCategoryOrder, this.itemTitle);
            setItem(subMenu.getItem());
            return subMenu;
        }

        public boolean hasAddedItem() {
            return this.itemAdded;
        }

        private <T> T newInstance(String str, Class<?>[] clsArr, Object[] objArr) throws NoSuchMethodException, SecurityException {
            try {
                Constructor<?> constructor = MenuInflater.this.mContext.getClassLoader().loadClass(str).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e) {
                Log.w(MenuInflater.LOG_TAG, "Cannot instantiate class: " + str, e);
                return null;
            }
        }
    }
}
