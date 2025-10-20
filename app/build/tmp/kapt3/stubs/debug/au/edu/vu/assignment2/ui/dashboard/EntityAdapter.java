package au.edu.vu.assignment2.ui.dashboard;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import au.edu.vu.assignment2.data.model.Entity;
import au.edu.vu.assignment2.databinding.ItemEntityBinding;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0016B\u0019\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u00a2\u0006\u0002\u0010\u0007J\b\u0010\n\u001a\u00020\u000bH\u0016J\u001c\u0010\f\u001a\u00020\u00062\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000bH\u0016J\u001c\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000bH\u0016J\u0014\u0010\u0013\u001a\u00020\u00062\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2 = {"Lau/edu/vu/assignment2/ui/dashboard/EntityAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lau/edu/vu/assignment2/ui/dashboard/EntityAdapter$VH;", "onClick", "Lkotlin/Function1;", "Lau/edu/vu/assignment2/data/model/Entity;", "", "(Lkotlin/jvm/functions/Function1;)V", "items", "", "getItemCount", "", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "submit", "list", "", "VH", "app_debug"})
public final class EntityAdapter extends androidx.recyclerview.widget.RecyclerView.Adapter<au.edu.vu.assignment2.ui.dashboard.EntityAdapter.VH> {
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function1<au.edu.vu.assignment2.data.model.Entity, kotlin.Unit> onClick = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<au.edu.vu.assignment2.data.model.Entity> items = null;
    
    public EntityAdapter(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super au.edu.vu.assignment2.data.model.Entity, kotlin.Unit> onClick) {
        super();
    }
    
    public final void submit(@org.jetbrains.annotations.NotNull()
    java.util.List<au.edu.vu.assignment2.data.model.Entity> list) {
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public au.edu.vu.assignment2.ui.dashboard.EntityAdapter.VH onCreateViewHolder(@org.jetbrains.annotations.NotNull()
    android.view.ViewGroup parent, int viewType) {
        return null;
    }
    
    @java.lang.Override()
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull()
    au.edu.vu.assignment2.ui.dashboard.EntityAdapter.VH holder, int position) {
    }
    
    @java.lang.Override()
    public int getItemCount() {
        return 0;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u000b"}, d2 = {"Lau/edu/vu/assignment2/ui/dashboard/EntityAdapter$VH;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lau/edu/vu/assignment2/databinding/ItemEntityBinding;", "(Lau/edu/vu/assignment2/ui/dashboard/EntityAdapter;Lau/edu/vu/assignment2/databinding/ItemEntityBinding;)V", "getBinding", "()Lau/edu/vu/assignment2/databinding/ItemEntityBinding;", "bind", "", "item", "Lau/edu/vu/assignment2/data/model/Entity;", "app_debug"})
    public final class VH extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        @org.jetbrains.annotations.NotNull()
        private final au.edu.vu.assignment2.databinding.ItemEntityBinding binding = null;
        
        public VH(@org.jetbrains.annotations.NotNull()
        au.edu.vu.assignment2.databinding.ItemEntityBinding binding) {
            super(null);
        }
        
        @org.jetbrains.annotations.NotNull()
        public final au.edu.vu.assignment2.databinding.ItemEntityBinding getBinding() {
            return null;
        }
        
        public final void bind(@org.jetbrains.annotations.NotNull()
        au.edu.vu.assignment2.data.model.Entity item) {
        }
    }
}