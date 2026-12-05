package mx.axiomsafio.menu;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Drawable;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

/** Menú de créditos: panel de madera con nieve, luces y los créditos. */
public class CreditsScreen extends Screen {
    private final Screen parent;

    public CreditsScreen(Screen parent) {
        super(Text.literal("Créditos"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Volver"),
                        b -> MinecraftClient.getInstance().setScreen(parent))
                .dimensions(this.width / 2 - 100, this.height - 40, 200, 20)
                .build());
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        ctx.drawTexture(MenuTextures.TITLE_BG, 0, 0, this.width, this.height, 0, 0, 1152, 648, 1152, 648);

        int ph = Math.min((int) (this.height * 0.9f), 520);
        int pw = ph * 580 / 544;
        int px = (this.width - pw) / 2;
        int py = (this.height - ph) / 2;
        ctx.drawTexture(MenuTextures.CREDITS_PANEL, px, py, pw, ph, 0, 0, 580, 544, 580, 544);

        for (Element e : this.children()) {
            if (e instanceof Drawable d) d.render(ctx, mouseX, mouseY, delta);
        }
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
