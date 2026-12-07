package com.cratusgod.cloudstorageserverfix;

import com.github.alexthe668.cloudstorage.inventory.CloudChestMenu;
import com.github.alexthe668.cloudstorage.inventory.ItemSorting;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

/**
 * Per-menu virtual Container view over a shared CloudChestContainer.
 * Reorders only this menu's index mapping during search so the underlying shared
 * container is never mutated or scrambled for other players.
 */
public class VirtualCloudContainer implements Container {
    private final Container real;
    private int[] viewToReal;

    public VirtualCloudContainer(Container real) {
        this.real = real;
        resetOrder();
    }

    public void resetOrder() {
        int size = this.real.m_6643_();
        int[] identity = new int[size];
        for (int i = 0; i < size; i++) {
            identity[i] = i;
        }
        this.viewToReal = identity;
    }

    public void applySearch(Player player, String query) {
        int size = this.real.m_6643_();
        List<Integer> matches = new ArrayList<>();
        List<Integer> nonMatches = new ArrayList<>();
        List<Integer> empties = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            ItemStack stack = this.real.m_8020_(i);
            if (stack.m_41619_()) {
                empties.add(i);
            } else if (safeMatchesSearch(player, query, stack)) {
                matches.add(i);
            } else {
                nonMatches.add(i);
            }
        }

        Comparator<Integer> byItem = (a, b) -> ItemSorting.defaultCompare(this.real.m_8020_(a), this.real.m_8020_(b));
        matches.sort(byItem);
        nonMatches.sort(byItem);

        int[] mapped = new int[size];
        int out = 0;
        for (int idx : matches) {
            mapped[out++] = idx;
        }
        for (int idx : nonMatches) {
            mapped[out++] = idx;
        }
        for (int idx : empties) {
            mapped[out++] = idx;
        }
        this.viewToReal = mapped;
    }

    private static boolean safeMatchesSearch(Player player, String query, ItemStack stack) {
        try {
            return CloudChestMenu.matchesSearch(player, query, stack);
        } catch (Throwable ignored) {
            return stack.m_41786_().getString().toLowerCase(Locale.ROOT).contains(query);
        }
    }

    private int mapIndex(int viewIndex) {
        int realSize = this.real.m_6643_();
        if (this.viewToReal.length != realSize) {
            if (realSize > this.viewToReal.length) {
                int[] expanded = new int[realSize];
                System.arraycopy(this.viewToReal, 0, expanded, 0, this.viewToReal.length);
                for (int i = this.viewToReal.length; i < realSize; i++) {
                    expanded[i] = i;
                }
                this.viewToReal = expanded;
            } else {
                resetOrder();
            }
        }
        if (viewIndex < 0 || viewIndex >= this.viewToReal.length) {
            return viewIndex;
        }
        return this.viewToReal[viewIndex];
    }

    @Override
    public int m_6643_() {
        return this.real.m_6643_();
    }

    @Override
    public boolean m_7983_() {
        return this.real.m_7983_();
    }

    @Override
    public ItemStack m_8020_(int index) {
        return this.real.m_8020_(mapIndex(index));
    }

    @Override
    public ItemStack m_7407_(int index, int count) {
        return this.real.m_7407_(mapIndex(index), count);
    }

    @Override
    public ItemStack m_8016_(int index) {
        return this.real.m_8016_(mapIndex(index));
    }

    @Override
    public void m_6836_(int index, ItemStack stack) {
        this.real.m_6836_(mapIndex(index), stack);
    }

    @Override
    public int m_6893_() {
        return this.real.m_6893_();
    }

    @Override
    public void m_6596_() {
        this.real.m_6596_();
    }

    @Override
    public boolean m_6542_(Player player) {
        return this.real.m_6542_(player);
    }

    @Override
    public void m_5856_(Player player) {
        this.real.m_5856_(player);
    }

    @Override
    public void m_5785_(Player player) {
        this.real.m_5785_(player);
    }

    @Override
    public boolean m_7013_(int index, ItemStack stack) {
        return this.real.m_7013_(mapIndex(index), stack);
    }

    @Override
    public int m_18947_(Item item) {
        return this.real.m_18947_(item);
    }

    @Override
    public boolean m_18949_(Set<Item> items) {
        return this.real.m_18949_(items);
    }

    @Override
    public void m_6211_() {
        this.real.m_6211_();
    }
}
