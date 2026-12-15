package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import org.telegram.messenger.ApexGramPrefs;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.HeaderCell;
import org.telegram.ui.Cells.TextCheckCell;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.RecyclerListView;

public class ApexGramSettingsActivity extends BaseFragment {

    private RecyclerListView listView;
    private int rowCount;
    private int headerRow;
    private int ghostModeRow;
    private int editHistoryRow;
    private int visualPremiumRow;

    @Override
    public boolean onFragmentCreate() {
        super.onFragmentCreate();
        rowCount = 0;
        headerRow = rowCount++;
        ghostModeRow = rowCount++;
        editHistoryRow = rowCount++;
        visualPremiumRow = rowCount++;
        return true;
    }

    @Override
    public View createView(Context context) {
        actionBar.setBackButtonImage(org.telegram.messenger.R.drawable.ic_ab_back);
        actionBar.setAllowOverlayTitle(true);
        actionBar.setTitle("ApexGram Settings");
        actionBar.setActionBarMenuOnItemClick(new ActionBar.ActionBarMenuOnItemClick() {
            @Override
            public void onItemClick(int id) {
                if (id == -1) {
                    finishFragment();
                }
            }
        });

        fragmentView = new FrameLayout(context);
        FrameLayout frameLayout = (FrameLayout) fragmentView;
        frameLayout.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundGray));

        listView = new RecyclerListView(context);
        listView.setLayoutManager(new LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false));
        listView.setVerticalScrollBarEnabled(false);
        frameLayout.addView(listView, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.MATCH_PARENT));

        listView.setAdapter(new RecyclerListView.SelectionAdapter() {
            @Override
            public boolean isEnabled(RecyclerView.ViewHolder holder) {
                int pos = holder.getAdapterPosition();
                return pos == ghostModeRow || pos == editHistoryRow || pos == visualPremiumRow;
            }

            @Override
            public int getItemCount() {
                return rowCount;
            }

            @Override
            public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
                View view;
                if (viewType == 0) {
                    view = new HeaderCell(context);
                    view.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundWhite));
                } else {
                    view = new TextCheckCell(context);
                    view.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundWhite));
                }
                return new RecyclerListView.Holder(view);
            }

            @Override
            public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
                if (position == headerRow) {
                    ((HeaderCell) holder.itemView).setText("Asosiy funksiyalar");
                } else if (position == ghostModeRow) {
                    ((TextCheckCell) holder.itemView).setTextAndCheck("Ghost Mode (O'qildi va online yashirish)", ApexGramPrefs.isGhostMode(), false);
                } else if (position == editHistoryRow) {
                    ((TextCheckCell) holder.itemView).setTextAndCheck("Tahrirlangan xabar tarixi", ApexGramPrefs.isEditHistoryEnabled(), false);
                } else if (position == visualPremiumRow) {
                    ((TextCheckCell) holder.itemView).setTextAndCheck("Visual Premium (Vizual imkoniyatlar)", ApexGramPrefs.isVisualPremiumEnabled(), false);
                }
            }

            @Override
            public int getItemViewType(int position) {
                return position == headerRow ? 0 : 1;
            }
        });

        listView.setOnItemClickListener((view, position) -> {
            if (position == ghostModeRow && view instanceof TextCheckCell) {
                boolean nextState = !ApexGramPrefs.isGhostMode();
                ApexGramPrefs.setGhostMode(nextState);
                ((TextCheckCell) view).setChecked(nextState);
            } else if (position == editHistoryRow && view instanceof TextCheckCell) {
                boolean nextState = !ApexGramPrefs.isEditHistoryEnabled();
                ApexGramPrefs.setEditHistoryEnabled(nextState);
                ((TextCheckCell) view).setChecked(nextState);
            } else if (position == visualPremiumRow && view instanceof TextCheckCell) {
                boolean nextState = !ApexGramPrefs.isVisualPremiumEnabled();
                ApexGramPrefs.setVisualPremiumEnabled(nextState);
                ((TextCheckCell) view).setChecked(nextState);
            }
        });

        return fragmentView;
    }
}
