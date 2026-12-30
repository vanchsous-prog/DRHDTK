package emberfx;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class MenuScreen extends Screen {
    private static final String[] TABS = {"Render", "Player", "Display", "Color Themes", "World", "ViewModel"};
    private static final String[] DANCES = {"Стоп", "Волна", "Диско", "Робот", "Билли Баунс"};
    private static final String[] THEMES = {"Магма", "Лёд", "Яд"};
    private static int tab = 0;
    private int row;

    public MenuScreen() { super(Text.literal("EmberFX")); }

    @Override
    protected void init() {
        for (int i = 0; i < TABS.length; i++) {
            final int id = i;
            String name = (i == tab ? "> " : "") + TABS[i];
            addDrawableChild(ButtonWidget.builder(Text.literal(name), b -> { tab = id; clearAndInit(); })
                .dimensions(width / 2 - 160, height / 4 + i * 24, 100, 20).build());
        }
        row = 0;
        if (tab == 0) {
            add("Атмосфера: " + onOff(EmberFX.enabled), () -> EmberFX.enabled = !EmberFX.enabled);
            add("Искры при убийстве: " + onOff(EmberFX.sparks), () -> EmberFX.sparks = !EmberFX.sparks);
            add("Густота дождя: " + EmberFX.density,
                () -> EmberFX.density = EmberFX.density >= 50 ? 10 : EmberFX.density + 5);
            add("След: " + onOff(EmberFX.trail), () -> EmberFX.trail = !EmberFX.trail);
            add("Круг при прыжке: " + onOff(EmberFX.jumpCircle), () -> EmberFX.jumpCircle = !EmberFX.jumpCircle);
            add("Эффект удара: " + onOff(EmberFX.hitFx), () -> EmberFX.hitFx = !EmberFX.hitFx);
        } else if (tab == 1) {
            for (int i = 0; i < DANCES.length; i++) {
                final int id = i;
                add((EmberFX.dance == i ? "* " : "") + DANCES[i], () -> EmberFX.dance = id);
            }
        } else if (tab == 2) {
            add("FPS и координаты: " + onOff(EmberFX.hud), () -> EmberFX.hud = !EmberFX.hud);
            add("Клавиши: " + onOff(EmberFX.keys), () -> EmberFX.keys = !EmberFX.keys);
            add("Эффекты зелий: " + onOff(EmberFX.effects), () -> EmberFX.effects = !EmberFX.effects);
        } else if (tab == 4) {
            add("FullBright: " + onOff(EmberFX.fullBright), () -> EmberFX.fullBright = !EmberFX.fullBright);
            add("Убрать огонь на экране: " + onOff(EmberFX.noFire), () -> EmberFX.noFire = !EmberFX.noFire);
            add("Убрать тряску от урона: " + onOff(EmberFX.noHurtCam), () -> EmberFX.noHurtCam = !EmberFX.noHurtCam);
        } else if (tab == 5) {
            add("Удар: " + new String[]{"обычный", "вращение", "рубящий"}[EmberFX.swing],
                () -> EmberFX.swing = (EmberFX.swing + 1) % 3);
            add("Рука: " + new String[]{"обычная", "дальше", "ниже"}[EmberFX.hand],
                () -> EmberFX.hand = (EmberFX.hand + 1) % 3);
        } else {
            for (int i = 0; i < THEMES.length; i++) {
                final int id = i;
                add((EmberFX.theme == i ? "* " : "") + THEMES[i], () -> EmberFX.theme = id);
            }
        }
    }

    private static String onOff(boolean b) { return b ? "вкл" : "выкл"; }

    private void add(String label, Runnable action) {
        addDrawableChild(ButtonWidget.builder(Text.literal(label), b -> {
            action.run();
            clearAndInit();
        }).dimensions(width / 2 - 45, height / 4 + row++ * 24, 200, 20).build());
    }

    @Override
    public void renderBackground(DrawContext ctx, int mouseX, int mouseY, float delta) {
        int x = width / 2 - 170, y = height / 4 - 28;
        ctx.fill(x, y, x + 340, y + 180, 0xE0100C0C);
        ctx.drawTextWithShadow(textRenderer, "EmberFX", x + 10, y + 10, EmberFX.accent());
    }

    @Override
    public boolean shouldPause() { return false; }
}
