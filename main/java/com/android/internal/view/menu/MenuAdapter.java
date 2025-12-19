package com.android.internal.view.menu;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.android.internal.view.menu.MenuView;
import java.util.ArrayList;

/* loaded from: classes5.dex */
public class MenuAdapter extends BaseAdapter {
    MenuBuilder mAdapterMenu;
    private boolean mForceShowIcon;
    private boolean mHeaderTitleShow;
    private final LayoutInflater mInflater;
    private final int mItemLayoutRes;
    private final boolean mOverflowOnly;
    private boolean mVigourStyle;
    private int mExpandedIndex = -1;
    private final int TYPE_TOP_ITEM = 0;
    private final int TYPE_MIDDLE_ITEM = 1;
    private final int TYPE_BOTTOM_ITEM = 2;
    private final int TYPE_ONE_ITEM = 3;

    public MenuAdapter(MenuBuilder menu, LayoutInflater inflater, boolean overflowOnly, int itemLayoutRes) {
        this.mOverflowOnly = overflowOnly;
        this.mInflater = inflater;
        this.mAdapterMenu = menu;
        this.mItemLayoutRes = itemLayoutRes;
        findExpandedIndex();
    }

    public boolean getForceShowIcon() {
        return this.mForceShowIcon;
    }

    public void setForceShowIcon(boolean forceShow) {
        this.mForceShowIcon = forceShow;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<MenuItemImpl> items = this.mOverflowOnly ? this.mAdapterMenu.getNonActionItems() : this.mAdapterMenu.getVisibleItems();
        if (this.mExpandedIndex < 0) {
            return items.size();
        }
        return items.size() - 1;
    }

    public MenuBuilder getAdapterMenu() {
        return this.mAdapterMenu;
    }

    @Override // android.widget.Adapter
    public MenuItemImpl getItem(int position) {
        ArrayList<MenuItemImpl> items = this.mOverflowOnly ? this.mAdapterMenu.getNonActionItems() : this.mAdapterMenu.getVisibleItems();
        if (this.mExpandedIndex >= 0 && position >= this.mExpandedIndex) {
            position++;
        }
        return items.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) throws Resources.NotFoundException {
        TextView title;
        if (convertView == null) {
            if (this.mVigourStyle) {
                switch (getItemViewType(position)) {
                    case 0:
                        convertView = this.mInflater.inflate(50528437, parent, false);
                        break;
                    case 1:
                        convertView = this.mInflater.inflate(this.mItemLayoutRes, parent, false);
                        break;
                    case 2:
                        convertView = this.mInflater.inflate(50528435, parent, false);
                        break;
                    case 3:
                        convertView = this.mInflater.inflate(50528436, parent, false);
                        break;
                }
                if (!getItem(position).isEnabled() && (title = (TextView) convertView.findViewById(16908310)) != null) {
                    title.setAlpha(0.3f);
                }
            } else {
                convertView = this.mInflater.inflate(this.mItemLayoutRes, parent, false);
            }
        }
        int currGroupId = getItem(position).getGroupId();
        int prevGroupId = position + (-1) >= 0 ? getItem(position - 1).getGroupId() : currGroupId;
        ((ListMenuItemView) convertView).setGroupDividerEnabled(this.mAdapterMenu.isGroupDividerEnabled() && currGroupId != prevGroupId);
        MenuView.ItemView itemView = (MenuView.ItemView) convertView;
        if (this.mForceShowIcon) {
            ((ListMenuItemView) convertView).setForceShowIcon(true);
        }
        itemView.initialize(getItem(position), 0);
        return convertView;
    }

    void findExpandedIndex() {
        MenuItemImpl expandedItem = this.mAdapterMenu.getExpandedItem();
        if (expandedItem != null) {
            ArrayList<MenuItemImpl> items = this.mAdapterMenu.getNonActionItems();
            int count = items.size();
            for (int i = 0; i < count; i++) {
                MenuItemImpl item = items.get(i);
                if (item == expandedItem) {
                    this.mExpandedIndex = i;
                    return;
                }
            }
        }
        this.mExpandedIndex = -1;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        findExpandedIndex();
        super.notifyDataSetChanged();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 4;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        if (position != 0 || this.mHeaderTitleShow) {
            if (position != getCount() - 1) {
                return 1;
            }
            return 2;
        }
        if (getCount() == 1) {
            return 3;
        }
        return 0;
    }

    public void setHeaderTitleShow(boolean mHeaderTitleShow) {
        this.mHeaderTitleShow = mHeaderTitleShow;
    }

    public void setVigourStyle(boolean mVigourStyle) {
        this.mVigourStyle = mVigourStyle;
    }
}
