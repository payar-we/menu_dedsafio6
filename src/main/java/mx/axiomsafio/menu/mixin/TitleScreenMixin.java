package mx.axiomsafio.menu.mixin;

import mx.axiomsafio.menu.ImageButton;
import mx.axiomsafio.menu.MenuLayout;
import mx.axiomsafio.menu.MenuTextures;
import mx.axiomsafio.menu.CreditsScreen;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Drawable;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TitleScreen.class)
public abstract class TitleScreenMixin extends Screen {
    protected TitleScreenMixin() {
        super(Text.empty());
    }

    @Inject(method = "init", at = @At("TAIL"))
    private void axiomsafio$init(CallbackInfo ci) {
        this.clearChildren();
        MinecraftClient client = MinecraftClient.getInstance();
        Screen self = this;

        this.addDrawableChild(button(MenuLayout.JUGAR, MenuTextures.BTN_JUGAR, MenuLayout.JUGAR[2], MenuLayout.JUGAR[3],
                () -> client.setScreen(new SelectWorldScreen(self))));
        this.addDrawableChild(button(MenuLayout.OPCIONES, MenuTextures.BTN_OPCIONES, MenuLayout.OPCIONES[2], MenuLayout.OPCIONES[3],
                () -> client.setScreen(new OptionsScreen(self, client.options))));
        this.addDrawableChild(button(MenuLayout.SALIR, MenuTextures.BTN_SALIR, MenuLayout.SALIR[2], MenuLayout.SALIR[3],
                client::scheduleStop));
        this.addDrawableChild(button(MenuLayout.CREDITOS, MenuTextures.BTN_CREDITOS, MenuLayout.CREDITOS[2], MenuLayout.CREDITOS[3],
                () -> client.setScreen(new CreditsScreen(self))));
    }

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void axiomsafio$render(DrawContext ctx, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        ctx.drawTexture(MenuTextures.TITLE_BG, 0, 0, this.width, this.height, 0, 0, 1152, 648, 1152, 648);
        drawAt(ctx, MenuTextures.AXIOM, MenuLayout.AXIOM);
        drawAt(ctx, MenuTextures.GIFT, MenuLayout.GIFT);
        drawAt(ctx, MenuTextures.TITLE, MenuLayout.TITLE);
        drawAt(ctx, MenuTextures.CAT, MenuLayout.CAT);
        drawAt(ctx, MenuTextures.WING, MenuLayout.WING);

        for (Element e : this.children()) {
            if (e instanceof Drawable d) d.render(ctx, mouseX, mouseY, delta);
        }
        ci.cancel();
    }

    private float sx() { return this.width / (float) MenuLayout.BASE_W; }
    private float sy() { return this.height / (float) MenuLayout.BASE_H; }

    private void drawAt(DrawContext ctx, Identifier tex, int[] l) {
        int x = Math.round(l[0] * sx());
        int y = Math.round(l[1] * sy());
        int w = Math.round(l[2] * sx());
        int h = Math.round(l[3] * sy());
        ctx.drawTexture(tex, x, y, w, h, 0, 0, l[2], l[3], l[2], l[3]);
    }

    private ImageButton button(int[] l, Identifier tex, int texW, int texH, Runnable action) {
        return new ImageButton(
                Math.round(l[0] * sx()), Math.round(l[1] * sy()),
                Math.round(l[2] * sx()), Math.round(l[3] * sy()),
                tex, texW, texH, action);
    }
}
