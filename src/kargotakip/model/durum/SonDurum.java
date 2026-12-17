package kargotakip.model.durum;

import java.util.Collections;
import java.util.List;

/**
 * Kargo sürecini sonlandıran durumların (Teslim Edildi, İade Edildi) soyut atası.
 * KALITIM: KargoDurumu -> SonDurum -> TeslimEdildi / IadeEdildi
 * Son durumlardan başka hiçbir duruma geçiş yapılamaz.
 */
public abstract class SonDurum extends KargoDurumu {

    @Override
    protected final List<Class<? extends KargoDurumu>> izinVerilenGecisler() {
        return Collections.emptyList();
    }

    @Override
    public final boolean isSonDurum() {
        return true;
    }
}
